package com.csdev.ekrutes.industriui.mainindustri;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.csdev.ekrutes.App;
import com.csdev.ekrutes.generalui.onboarding.OnBoardingViewModel;
import com.karumi.dexter.BuildConfig;
import java.util.HashMap;
import java.util.Objects;
import m0.a.a.c.b.i;
import m0.a.a.d.k.b;
import m0.a.a.e.h.f;
import n0.a.a.a.u0.m.o1.c;
import n0.g;
import n0.h;
import n0.z.c.j;
import n0.z.c.u;
import s0.o.y;

public final class MainIndustriActivity extends f {
    public static final /* synthetic */ int x = 0;
    public final g u = m0.k.a.a.X1(h.NONE, new a(this, null, null));
    public String v = BuildConfig.FLAVOR;
    public HashMap w;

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
        setContentView(2131558496);
    }

    @Override // s0.l.b.e
    public void onResume() {
        super.onResume();
        OnBoardingViewModel z = z();
        Objects.requireNonNull(z);
        StringBuilder sb = new StringBuilder();
        sb.append("Bearer ");
        String J = m0.b.a.a.a.J(z.j, sb);
        z.e.i(m0.a.a.b.c.a.f);
        v0.a.j.a i = z.i();
        m0.a.a.b.d.a aVar = z.j;
        if (J != null) {
            m0.a.a.e.f.e(i, aVar.a.a.H(J, "1.1.0"), new i(z), null, new m0.a.a.c.b.j(z), 4);
            OnBoardingViewModel z2 = z();
            m0.a.a.e.g<String> gVar = z2.h;
            Objects.requireNonNull(z2.j.b);
            gVar.i(App.a().getString("Pref.keyName", BuildConfig.FLAVOR));
            OnBoardingViewModel z3 = z();
            m0.a.a.e.g<String> gVar2 = z3.i;
            Objects.requireNonNull(z3.j.b);
            gVar2.i(App.a().getString("Pref.keyImg", BuildConfig.FLAVOR));
            return;
        }
        n0.z.c.i.f("token");
        throw null;
    }

    @Override // m0.a.a.e.h.f
    public void x() {
        z().h.d(this, new h(0, this));
        z().i.d(this, new h(1, this));
        z().g.d(this, new h(2, this));
        z().e.d(this, new m0.a.a.d.k.c(this));
        this.j.a(this, new m0.a.a.d.k.a(this, true));
        TextView textView = (TextView) y(2131362607);
        n0.z.c.i.b(textView, "tv_versi");
        textView.setText("1.1.0");
        ((LinearLayout) y(2131362247)).setOnClickListener(new f0(0, this));
        ((TextView) y(2131362495)).setOnClickListener(new f0(1, this));
        ((ConstraintLayout) y(2131361987)).setOnClickListener(new f0(2, this));
        ((ConstraintLayout) y(2131361991)).setOnClickListener(new f0(3, this));
        ((ConstraintLayout) y(2131361990)).setOnClickListener(new f0(4, this));
        ((ConstraintLayout) y(2131361998)).setOnClickListener(new f0(5, this));
        ((ConstraintLayout) y(2131361952)).setOnClickListener(new f0(6, this));
        ((ConstraintLayout) y(2131361968)).setOnClickListener(b.f);
        ((ConstraintLayout) y(2131361976)).setOnClickListener(new f0(7, this));
    }

    public View y(int i) {
        if (this.w == null) {
            this.w = new HashMap();
        }
        View view = (View) this.w.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.w.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final OnBoardingViewModel z() {
        return (OnBoardingViewModel) this.u.getValue();
    }
}
