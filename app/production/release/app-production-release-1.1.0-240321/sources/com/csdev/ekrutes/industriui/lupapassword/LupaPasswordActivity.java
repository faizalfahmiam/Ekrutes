package com.csdev.ekrutes.industriui.lupapassword;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.csdev.ekrutes.generalui.onboarding.OnBoardingViewModel;
import com.google.android.material.button.MaterialButton;
import com.karumi.dexter.R;
import java.util.HashMap;
import o0.a.a.d.m.b;
import o0.a.a.e.h.f;
import p0.a.a.a.u0.m.o1.c;
import p0.g;
import p0.h;
import p0.z.c.j;
import p0.z.c.u;
import u0.o.y;

public final class LupaPasswordActivity extends f {
    public final g u = o0.k.a.a.X1(h.NONE, new a(this, null, null));
    public HashMap v;

    public static final class a extends j implements p0.z.b.a<OnBoardingViewModel> {
        public final /* synthetic */ y g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(y yVar, c1.a.c.n.a aVar, p0.z.b.a aVar2) {
            super(0);
            this.g = yVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public OnBoardingViewModel invoke() {
            return c.J(this.g, u.a(OnBoardingViewModel.class), null, null);
        }
    }

    @Override // androidx.activity.ComponentActivity, u0.l.b.e, u0.h.b.f, u0.b.c.h
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.lupa_password_activity);
    }

    @Override // o0.a.a.e.h.f
    public void x() {
        z().f.d(this, new o0.a.a.d.m.a(this));
        z().d.d(this, new b(this));
        ((MaterialButton) y(R.id.btn_kirim_permintaan)).setOnClickListener(new x(0, this));
        ((Toolbar) y(R.id.toolbar)).setNavigationOnClickListener(new x(1, this));
    }

    public View y(int i) {
        if (this.v == null) {
            this.v = new HashMap();
        }
        View view = (View) this.v.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.v.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final OnBoardingViewModel z() {
        return (OnBoardingViewModel) this.u.getValue();
    }
}
