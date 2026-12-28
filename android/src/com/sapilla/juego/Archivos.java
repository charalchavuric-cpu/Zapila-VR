package com.sapilla.juego;

/** Rutas del juego y su tipo. Solo se entregan los archivos empaquetados. */
final class Archivos {
    /** El juego solo puede usar lo que viene en la app: nada de otros sitios. */
    static final String CSP = "default-src 'self' 'unsafe-inline' data: blob:; object-src 'none'; base-uri 'none'; form-action 'none'; frame-ancestors 'none'";

    /** Convierte "/ruta?x" en el nombre del archivo, o null si no es válida. */
    static String nombre(String ruta) {
        if (ruta == null) return null;
        int q = ruta.indexOf('?');
        if (q >= 0) ruta = ruta.substring(0, q);
        if (ruta.isEmpty() || ruta.equals("/")) return "index.html";
        if (!ruta.startsWith("/") || ruta.contains("..") || !ruta.matches("[A-Za-z0-9/._-]+")) return null;
        return ruta.substring(1);
    }

    static String tipo(String n) {
        if (n.endsWith(".html")) return "text/html";
        if (n.endsWith(".css")) return "text/css";
        if (n.endsWith(".woff2")) return "font/woff2";
        return "application/octet-stream";
    }
}
