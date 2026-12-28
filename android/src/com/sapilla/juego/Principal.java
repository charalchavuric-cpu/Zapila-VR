package com.sapilla.juego;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/** Celular: el juego dentro de la app. Meta Quest: lo abre en el navegador del visor, que sí tiene WebXR. */
public class Principal extends Activity {
    private static final String ANFITRION = "appassets.androidplatform.net";
    private static Servidor servidor;
    private WebView web;
    private TextView aviso;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        String f = Build.MANUFACTURER.toLowerCase();
        if (f.contains("oculus") || f.equals("meta")) pantallaQuest(); else pantallaCelular();
    }

    private InputStream abrir(String n) throws IOException { return getApplicationContext().getAssets().open("web/" + n); }

    private void pantallaCelular() {
        web = new WebView(this);
        web.setBackgroundColor(Color.rgb(11, 10, 16));
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setMediaPlaybackRequiresUserGesture(false);
        s.setAllowFileAccess(false);
        s.setAllowContentAccess(false);
        s.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        s.setTextZoom(100);
        web.setWebViewClient(new WebViewClient() {
            /* no se sale del juego a otras páginas */
            @Override public boolean shouldOverrideUrlLoading(WebView v, String u) { return !ANFITRION.equals(Uri.parse(u).getHost()); }
            @Override public WebResourceResponse shouldInterceptRequest(WebView v, WebResourceRequest r) {
                String n = ANFITRION.equals(r.getUrl().getHost()) ? Archivos.nombre(r.getUrl().getPath()) : null;
                try {
                    if (n != null) {
                        Map<String, String> h = new HashMap<String, String>();
                        h.put("Content-Security-Policy", Archivos.CSP);
                        return new WebResourceResponse(Archivos.tipo(n), n.endsWith(".woff2") ? null : "utf-8", 200, "OK", h, abrir(n));
                    }
                } catch (IOException e) { /* no existe */ }
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, new ByteArrayInputStream(new byte[0]));
            }
        });
        setContentView(web);
        web.loadUrl("https://" + ANFITRION + "/index.html");
    }

    private void pantallaQuest() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setGravity(Gravity.CENTER);
        l.setPadding(48, 48, 48, 48);
        l.setBackgroundColor(Color.rgb(44, 90, 46));
        TextView t = new TextView(this);
        t.setText("SAPILLA");
        t.setTextSize(56);
        t.setTextColor(Color.rgb(243, 230, 196));
        t.setGravity(Gravity.CENTER);
        l.addView(t);
        aviso = new TextView(this);
        aviso.setText("Se abrirá en el navegador del visor. Ahí toca el botón amarillo para entrar en VR.");
        aviso.setTextSize(20);
        aviso.setTextColor(Color.WHITE);
        aviso.setGravity(Gravity.CENTER);
        aviso.setPadding(0, 24, 0, 32);
        l.addView(aviso);
        Button j = new Button(this);
        j.setText("Jugar en VR");
        j.setTextSize(26);
        j.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { abrirVR(); } });
        l.addView(j, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        setContentView(l);
    }

    private void abrirVR() {
        try {
            if (servidor == null) {
                Servidor s = new Servidor(new Servidor.Fuente() { public InputStream abrir(String n) throws IOException { return Principal.this.abrir(n); } });
                s.iniciar();
                servidor = s;
            }
        } catch (IOException e) { aviso.setText("No se pudo preparar el juego: " + e.getMessage()); return; }
        Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse("http://localhost:" + Servidor.PUERTO + "/"));
        try { startActivity(new Intent(i).setPackage("com.oculus.browser")); }
        catch (ActivityNotFoundException e) {
            try { startActivity(i); } catch (ActivityNotFoundException x) { aviso.setText("No encontré el navegador del visor."); }
        }
    }

    @Override public void onWindowFocusChanged(boolean f) {
        super.onWindowFocusChanged(f);
        if (f && web != null) web.setSystemUiVisibility(View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY | View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
            | View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION);
    }
    @Override protected void onPause() { super.onPause(); if (web != null) web.onPause(); }
    @Override protected void onResume() { super.onResume(); if (web != null) web.onResume(); }
    @Override protected void onDestroy() { if (web != null) web.destroy(); super.onDestroy(); }
}
