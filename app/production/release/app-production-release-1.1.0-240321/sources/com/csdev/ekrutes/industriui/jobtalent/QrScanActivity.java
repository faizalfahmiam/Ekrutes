package com.csdev.ekrutes.industriui.jobtalent;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.Toast;
import com.csdev.ekrutes.industriui.detaillowongan.DetaiLowonganActivity;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import java.util.HashMap;
import java.util.List;
import o0.a.a.d.h.u;
import o0.a.a.e.h.f;
import o0.h.d.n;
import p0.d0.g;
import p0.q;
import p0.z.c.i;
import z0.a.a.a.c;
import z0.a.a.a.d;
import z0.a.a.b.a;

public final class QrScanActivity extends f implements a.b {
    public a u;
    public String v = BuildConfig.FLAVOR;
    public HashMap w;

    @Override // z0.a.a.b.a.b
    public void g(n nVar) {
        String str = nVar != null ? nVar.a : null;
        if (str != null) {
            this.v = str;
            if (str.length() > 0) {
                List z = g.z(this.v, new String[]{"/detail/"}, false, 0, 6);
                if (!z.isEmpty()) {
                    Intent intent = new Intent(this, DetaiLowonganActivity.class);
                    intent.putExtra("id_lowongan", Integer.parseInt((String) z.get(1)));
                    intent.putExtra("is_hide", false);
                    startActivity(intent);
                    return;
                }
                Toast.makeText(this, "QR tidak dikenali", 0).show();
                return;
            }
            new Handler().postDelayed(new u(this), 2000);
            return;
        }
        throw new q("null cannot be cast to non-null type kotlin.String");
    }

    @Override // androidx.activity.ComponentActivity, u0.l.b.e, u0.h.b.f, u0.b.c.h
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_qr_scan);
    }

    @Override // u0.l.b.e
    public void onPause() {
        a aVar = this.u;
        if (aVar != null) {
            if (aVar.f != null) {
                aVar.g.f();
                d dVar = aVar.g;
                dVar.f = null;
                dVar.l = null;
                aVar.f.a.release();
                aVar.f = null;
            }
            c cVar = aVar.j;
            if (cVar != null) {
                cVar.quit();
                aVar.j = null;
            }
            super.onPause();
            return;
        }
        i.g("mScannerView");
        throw null;
    }

    @Override // u0.l.b.e, u0.h.b.a.b
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (strArr == null) {
            i.f("permissions");
            throw null;
        } else if (iArr == null) {
            i.f("grantResults");
            throw null;
        } else if (i == 100) {
            y();
        }
    }

    @Override // u0.l.b.e
    public void onResume() {
        super.onResume();
        a aVar = this.u;
        if (aVar != null) {
            aVar.setResultHandler(this);
            a aVar2 = this.u;
            if (aVar2 != null) {
                aVar2.a();
            } else {
                i.g("mScannerView");
                throw null;
            }
        } else {
            i.g("mScannerView");
            throw null;
        }
    }

    @Override // u0.l.b.e, u0.b.c.h
    public void onStart() {
        a aVar = this.u;
        if (aVar != null) {
            aVar.a();
            if (Build.VERSION.SDK_INT >= 23 && checkSelfPermission("android.permission.CAMERA") != 0) {
                requestPermissions(new String[]{"android.permission.CAMERA"}, 100);
            }
            super.onStart();
            return;
        }
        i.g("mScannerView");
        throw null;
    }

    @Override // o0.a.a.e.h.f
    public void x() {
        y();
    }

    public final void y() {
        a aVar = new a(this);
        this.u = aVar;
        if (aVar != null) {
            aVar.setAutoFocus(true);
            a aVar2 = this.u;
            if (aVar2 != null) {
                aVar2.setResultHandler(this);
                if (this.w == null) {
                    this.w = new HashMap();
                }
                View view = (View) this.w.get(Integer.valueOf((int) R.id.frame_layout_camera));
                if (view == null) {
                    view = findViewById(R.id.frame_layout_camera);
                    this.w.put(Integer.valueOf((int) R.id.frame_layout_camera), view);
                }
                FrameLayout frameLayout = (FrameLayout) view;
                a aVar3 = this.u;
                if (aVar3 != null) {
                    frameLayout.addView(aVar3);
                } else {
                    i.g("mScannerView");
                    throw null;
                }
            } else {
                i.g("mScannerView");
                throw null;
            }
        } else {
            i.g("mScannerView");
            throw null;
        }
    }
}
