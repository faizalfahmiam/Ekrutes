package com.csdev.ekrutes.industriui.webviewtes;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.hardware.Camera;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.Toast;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import java.io.File;
import java.util.HashMap;
import o0.a.a.e.f;
import o0.c.d;
import o0.c.e;
import p0.a.a.a.u0.m.o1.c;
import p0.g;
import p0.h;
import p0.q;
import p0.z.c.i;
import p0.z.c.j;
import p0.z.c.u;
import u0.o.y;

public final class WebviewTesActivity extends e {
    public HashMap A;
    public final g w = o0.k.a.a.X1(h.NONE, new a(this, null, null));
    public String x = BuildConfig.FLAVOR;
    public String y;
    public o0.c.b z;

    public static final class a extends j implements p0.z.b.a<WebviewViewModel> {
        public final /* synthetic */ y g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(y yVar, c1.a.c.n.a aVar, p0.z.b.a aVar2) {
            super(0);
            this.g = yVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public WebviewViewModel invoke() {
            return c.J(this.g, u.a(WebviewViewModel.class), null, null);
        }
    }

    public static final class b {
        public Context a;

        public b(Context context) {
            this.a = context;
        }

        @JavascriptInterface
        public final void exitWebview() {
            Context context = this.a;
            if (context != null) {
                ((Activity) context).finish();
                return;
            }
            throw new q("null cannot be cast to non-null type android.app.Activity");
        }

        @JavascriptInterface
        public final void screenCapture() {
            Context context = this.a;
            if (context != null) {
                WebviewTesActivity webviewTesActivity = (WebviewTesActivity) context;
                d dVar = webviewTesActivity.u;
                if (dVar == null) {
                    throw new RuntimeException("Background camera not initialized. Call startCamera() to initialize the camera.");
                } else if (dVar.j) {
                    d dVar2 = webviewTesActivity.u;
                    dVar2.j = false;
                    Camera camera = dVar2.h;
                    if (camera != null) {
                        camera.takePicture(null, null, new o0.c.c(dVar2));
                        return;
                    }
                    ((WebviewTesActivity) dVar2.f).A(1122);
                    dVar2.j = true;
                }
            } else {
                throw new q("null cannot be cast to non-null type com.csdev.ekrutes.industriui.webviewtes.WebviewTesActivity");
            }
        }
    }

    public void A(int i) {
        String str;
        if (i == 1122) {
            f.d("onCameraError: Butuh izin camera");
        } else if (i != 3136) {
            if (i == 5472) {
                str = "Camera tidak dapat dibuka, silahkan cek izin penggunaan camera dalam pengaturan aplikasi";
            } else if (i == 8722) {
                str = "Your device does not have front camera.";
            } else if (i == 9854) {
                str = "File tidak tersimpan, silahkan cek izin penyimpanan file dalam pengaturan aplikasi.";
            } else {
                return;
            }
            Toast.makeText(this, str, 1).show();
        } else if (Build.VERSION.SDK_INT >= 23) {
            Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
            intent.addFlags(268435456);
            startActivity(intent);
        }
    }

    @Override // androidx.activity.ComponentActivity, u0.l.b.e, u0.h.b.f, o0.c.e, u0.b.c.h
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.webview_tes_activity);
        getWindow().setFlags(8192, 8192);
        String stringExtra = getIntent().getStringExtra("url");
        if (stringExtra != null) {
            this.x = stringExtra;
            String stringExtra2 = getIntent().getStringExtra("idSesi");
            if (stringExtra2 != null) {
                this.y = stringExtra2;
                z().e.d(this, o0.a.a.d.u.a.a);
                z().d.d(this, o0.a.a.d.u.b.a);
                o0.c.b bVar = new o0.c.b();
                bVar.a = this;
                bVar.c = 1;
                bVar.b = 2006;
                bVar.d = 849;
                bVar.e = 270;
                if (bVar.f == null) {
                    StringBuilder sb = new StringBuilder();
                    Context context = bVar.a;
                    sb.append((context.getExternalCacheDir() == null ? context.getCacheDir() : context.getExternalCacheDir()).getAbsolutePath());
                    sb.append(File.pathSeparator);
                    sb.append("IMG_");
                    sb.append(System.currentTimeMillis());
                    sb.append(bVar.d == 849 ? ".jpeg" : ".png");
                    bVar.f = new File(sb.toString());
                }
                i.b(bVar, "CameraConfig()\n         …270)\n            .build()");
                this.z = bVar;
                if (u0.h.c.a.a(this, "android.permission.CAMERA") != 0) {
                    u0.h.b.a.c(this, new String[]{"android.permission.CAMERA"}, 1000);
                    return;
                }
                o0.c.b bVar2 = this.z;
                if (bVar2 != null) {
                    x(bVar2);
                    WebView webView = (WebView) y(R.id.wv_tes);
                    i.b(webView, "wv_tes");
                    WebSettings settings = webView.getSettings();
                    i.b(settings, "wv_tes.settings");
                    settings.setLoadsImagesAutomatically(true);
                    WebView webView2 = (WebView) y(R.id.wv_tes);
                    i.b(webView2, "wv_tes");
                    WebSettings settings2 = webView2.getSettings();
                    i.b(settings2, "wv_tes.settings");
                    settings2.setDomStorageEnabled(true);
                    WebView webView3 = (WebView) y(R.id.wv_tes);
                    i.b(webView3, "wv_tes");
                    webView3.getSettings().setSupportZoom(true);
                    ((WebView) y(R.id.wv_tes)).setInitialScale(1);
                    WebView webView4 = (WebView) y(R.id.wv_tes);
                    i.b(webView4, "wv_tes");
                    WebSettings settings3 = webView4.getSettings();
                    i.b(settings3, "wv_tes.settings");
                    settings3.setLoadWithOverviewMode(true);
                    WebView webView5 = (WebView) y(R.id.wv_tes);
                    i.b(webView5, "wv_tes");
                    WebSettings settings4 = webView5.getSettings();
                    i.b(settings4, "wv_tes.settings");
                    settings4.setUseWideViewPort(true);
                    WebView webView6 = (WebView) y(R.id.wv_tes);
                    i.b(webView6, "wv_tes");
                    WebSettings settings5 = webView6.getSettings();
                    i.b(settings5, "wv_tes.settings");
                    settings5.setBuiltInZoomControls(true);
                    WebView webView7 = (WebView) y(R.id.wv_tes);
                    i.b(webView7, "wv_tes");
                    WebSettings settings6 = webView7.getSettings();
                    i.b(settings6, "wv_tes.settings");
                    settings6.setDisplayZoomControls(false);
                    WebView webView8 = (WebView) y(R.id.wv_tes);
                    i.b(webView8, "wv_tes");
                    webView8.setScrollBarStyle(0);
                    WebView webView9 = (WebView) y(R.id.wv_tes);
                    i.b(webView9, "wv_tes");
                    WebSettings settings7 = webView9.getSettings();
                    i.b(settings7, "wv_tes.settings");
                    settings7.setJavaScriptEnabled(true);
                    WebView webView10 = (WebView) y(R.id.wv_tes);
                    i.b(webView10, "wv_tes");
                    WebSettings settings8 = webView10.getSettings();
                    i.b(settings8, "wv_tes.settings");
                    settings8.setJavaScriptCanOpenWindowsAutomatically(true);
                    ((WebView) y(R.id.wv_tes)).loadUrl(this.x + "&mobile=true");
                    ((WebView) y(R.id.wv_tes)).addJavascriptInterface(new b(this), "WebviewInterface");
                    return;
                }
                i.g("cameraConfig");
                throw null;
            }
            throw new q("null cannot be cast to non-null type kotlin.String");
        }
        throw new q("null cannot be cast to non-null type kotlin.String");
    }

    @Override // u0.l.b.e, o0.c.e, u0.b.c.h
    public void onDestroy() {
        super.onDestroy();
        this.v = null;
        d dVar = this.u;
        if (dVar != null) {
            dVar.a();
        }
    }

    public View y(int i) {
        if (this.A == null) {
            this.A = new HashMap();
        }
        View view = (View) this.A.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.A.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final WebviewViewModel z() {
        return (WebviewViewModel) this.w.getValue();
    }
}
