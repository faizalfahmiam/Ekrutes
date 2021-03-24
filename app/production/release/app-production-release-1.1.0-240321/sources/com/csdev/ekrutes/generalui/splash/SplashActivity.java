package com.csdev.ekrutes.generalui.splash;

import android.os.Bundle;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.R;
import o0.a.a.c.c.b;
import o0.a.a.e.h.f;
import p0.a.a.a.u0.m.o1.c;
import p0.g;
import p0.h;
import p0.z.c.j;
import p0.z.c.u;
import u0.o.y;

public final class SplashActivity extends f {
    public static final /* synthetic */ int w = 0;
    public final g u = o0.k.a.a.X1(h.NONE, new a(this, null, null));
    public final x0.a.j.a v = new x0.a.j.a();

    public static final class a extends j implements p0.z.b.a<SplashViewModel> {
        public final /* synthetic */ y g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(y yVar, c1.a.c.n.a aVar, p0.z.b.a aVar2) {
            super(0);
            this.g = yVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public SplashViewModel invoke() {
            return c.J(this.g, u.a(SplashViewModel.class), null, null);
        }
    }

    @Override // androidx.activity.ComponentActivity, u0.l.b.e, u0.h.b.f, u0.b.c.h
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.splash_activity);
    }

    @Override // o0.a.a.e.h.f
    public void x() {
        SplashViewModel splashViewModel = (SplashViewModel) this.u.getValue();
        splashViewModel.d.i(splashViewModel.e.c());
        Dexter.withActivity(this).withPermissions("android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA").withListener(new b(this)).onSameThread().check();
    }
}
