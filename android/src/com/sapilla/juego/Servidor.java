package com.sapilla.juego;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Servidor mínimo que solo escucha dentro del aparato (127.0.0.1).
 * WebXR exige un origen seguro, y http://localhost lo es para el navegador.
 */
final class Servidor {
    interface Fuente { InputStream abrir(String nombre) throws IOException; }

    /** Fijo: el progreso guardado depende de la dirección, puerto incluido. */
    static final int PUERTO = 8642;
    private final Fuente fuente;

    Servidor(Fuente f) { fuente = f; }

    void iniciar() throws IOException {
        final ServerSocket s = new ServerSocket(PUERTO, 16, InetAddress.getByName("127.0.0.1"));
        Thread t = new Thread(new Runnable() { public void run() {
            while (true) {
                try {
                    final Socket c = s.accept();
                    new Thread(new Runnable() { public void run() { atender(c); } }).start();
                } catch (IOException e) { return; }
            }
        } });
        t.setDaemon(true);
        t.start();
    }

    private void atender(Socket c) {
        try {
            c.setSoTimeout(5000);
            InputStream in = c.getInputStream();
            StringBuilder h = new StringBuilder();
            int b;
            while (h.length() < 16384 && (b = in.read()) >= 0) {
                h.append((char) b);
                if (h.length() > 3 && h.substring(h.length() - 4).equals("\r\n\r\n")) break;
            }
            String[] p = h.toString().split("\r\n", 2)[0].split(" ");
            String n = p.length > 1 && p[0].equals("GET") ? Archivos.nombre(p[1]) : null;
            byte[] datos = null;
            if (n != null) try { datos = leer(fuente.abrir(n)); } catch (IOException e) { /* no existe */ }
            OutputStream o = c.getOutputStream();
            String cab = datos == null ? "HTTP/1.1 404 Not Found\r\nContent-Length: 0\r\n"
                : "HTTP/1.1 200 OK\r\nContent-Type: " + Archivos.tipo(n) + "\r\nContent-Length: " + datos.length + "\r\nCache-Control: no-cache\r\nX-Content-Type-Options: nosniff\r\nContent-Security-Policy: " + Archivos.CSP + "\r\n";
            o.write((cab + "Connection: close\r\n\r\n").getBytes("US-ASCII"));
            if (datos != null) o.write(datos);
            o.flush();
        } catch (IOException e) { /* el navegador cortó */ }
        finally { try { c.close(); } catch (IOException e) { /* nada */ } }
    }

    private static byte[] leer(InputStream i) throws IOException {
        try {
            ByteArrayOutputStream o = new ByteArrayOutputStream();
            byte[] b = new byte[65536];
            int n;
            while ((n = i.read(b)) > 0) o.write(b, 0, n);
            return o.toByteArray();
        } finally { i.close(); }
    }
}
