package com.csdev.ekrutes.industriui.jobtalent;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import com.csdev.ekrutes.industriui.detaillowongan.DetaiLowonganActivity;
import com.karumi.dexter.BuildConfig;
import java.util.HashMap;
import java.util.List;
import m0.a.a.d.g.r;
import m0.a.a.e.h.f;
import m0.h.d.n;
import n0.d0.g;
import n0.q;
import n0.z.c.i;
import x0.a.a.a.c;
import x0.a.a.a.d;
import x0.a.a.b.a;

public final class QrScanActivity extends f implements a.b {
    public a u;
    public String v = BuildConfig.FLAVOR;
    public HashMap w;

    @Override // x0.a.a.b.a.b
    public void g(n nVar) {
        String str = nVar != null ? nVar.a : null;
        if (str != null) {
            this.v = str;
            if (str.length() > 0) {
                List z = g.z(this.v, new String[]{"/detail/"}, false, 0, 6);
                Intent intent = new Intent(this, DetaiLowonganActivity.class);
                intent.putExtra("id_lowongan", Integer.parseInt((String) z.get(1)));
                intent.putExtra("is_hide", false);
                startActivity(intent);
                return;
            }
            new Handler().postDelayed(new r(this), 2000);
            return;
        }
        throw new q("null cannot be cast to non-null type kotlin.String");
    }

    @Override // androidx.activity.ComponentActivity, s0.b.c.h, s0.l.b.e, s0.h.b.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131558429);
    }

    @Override // s0.l.b.e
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

    @Override // s0.l.b.e, s0.h.b.a.b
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

    @Override // s0.l.b.e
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

    @Override // s0.b.c.h, s0.l.b.e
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

    @Override // m0.a.a.e.h.f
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
                View view = (View) this.w.get(2131362126);
                if (view == null) {
                    view = findViewById(2131362126);
                    this.w.put(2131362126, view);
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
