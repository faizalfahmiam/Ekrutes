package com.csdev.ekrutes.industriui.lupapassword;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.csdev.ekrutes.generalui.onboarding.OnBoardingViewModel;
import com.google.android.material.button.MaterialButton;
import java.util.HashMap;
import m0.a.a.d.j.b;
import m0.a.a.e.h.f;
import n0.a.a.a.u0.m.o1.c;
import n0.g;
import n0.h;
import n0.z.c.j;
import n0.z.c.u;
import s0.o.y;

public final class LupaPasswordActivity extends f {
    public final g u = m0.k.a.a.X1(h.NONE, new a(this, null, null));
    public HashMap v;

    public static final class a extends j implements n0.z.b.a<OnBoardingViewModel> {
        public final /* synthetic */ y g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(y yVar, a1.a.c.n.a aVar, n0.z.b.a aVar2) {
            super(0);
            this.g = yVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public OnBoardingViewModel invoke() {
            return c.J(this.g, u.a(OnBoardingViewModel.class), null, null);
        }
    }

    @Override // androidx.activity.ComponentActivity, s0.b.c.h, s0.l.b.e, s0.h.b.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131558495);
    }

    @Override // m0.a.a.e.h.f
    public void x() {
        z().f.d(this, new m0.a.a.d.j.a(this));
        z().d.d(this, new b(this));
        ((MaterialButton) y(2131361903)).setOnClickListener(new x(0, this));
        ((Toolbar) y(2131362466)).setNavigationOnClickListener(new x(1, this));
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
