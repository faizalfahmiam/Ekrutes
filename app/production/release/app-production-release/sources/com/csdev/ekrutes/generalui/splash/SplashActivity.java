package com.csdev.ekrutes.generalui.splash;

import android.os.Bundle;
import com.karumi.dexter.Dexter;
import m0.a.a.c.c.b;
import m0.a.a.e.h.f;
import n0.a.a.a.u0.m.o1.c;
import n0.g;
import n0.h;
import n0.z.c.j;
import n0.z.c.u;
import s0.o.y;

public final class SplashActivity extends f {
    public static final /* synthetic */ int w = 0;
    public final g u = m0.k.a.a.X1(h.NONE, new a(this, null, null));
    public final v0.a.j.a v = new v0.a.j.a();

    public static final class a extends j implements n0.z.b.a<SplashViewModel> {
        public final /* synthetic */ y g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(y yVar, a1.a.c.n.a aVar, n0.z.b.a aVar2) {
            super(0);
            this.g = yVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public SplashViewModel invoke() {
            return c.J(this.g, u.a(SplashViewModel.class), null, null);
        }
    }

    @Override // androidx.activity.ComponentActivity, s0.b.c.h, s0.l.b.e, s0.h.b.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131558561);
    }

    @Override // m0.a.a.e.h.f
    public void x() {
        SplashViewModel splashViewModel = (SplashViewModel) this.u.getValue();
        splashViewModel.d.i(splashViewModel.e.c());
        Dexter.withActivity(this).withPermissions("android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA").withListener(new b(this)).onSameThread().check();
    }
}
