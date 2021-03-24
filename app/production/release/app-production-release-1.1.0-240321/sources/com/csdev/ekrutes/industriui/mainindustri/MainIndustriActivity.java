package com.csdev.ekrutes.industriui.mainindustri;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.csdev.ekrutes.App;
import com.csdev.ekrutes.generalui.onboarding.OnBoardingViewModel;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import java.util.HashMap;
import java.util.Objects;
import o0.a.a.c.b.i;
import o0.a.a.d.n.b;
import o0.a.a.e.h.f;
import p0.a.a.a.u0.m.o1.c;
import p0.g;
import p0.h;
import p0.z.c.j;
import p0.z.c.u;
import u0.o.y;

public final class MainIndustriActivity extends f {
    public static final /* synthetic */ int x = 0;
    public final g u = o0.k.a.a.X1(h.NONE, new a(this, null, null));
    public String v = BuildConfig.FLAVOR;
    public HashMap w;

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
        setContentView(R.layout.main_industri_activity);
    }

    @Override // u0.l.b.e
    public void onResume() {
        super.onResume();
        OnBoardingViewModel z = z();
        Objects.requireNonNull(z);
        StringBuilder sb = new StringBuilder();
        sb.append("Bearer ");
        String J = o0.b.a.a.a.J(z.j, sb);
        z.e.i(o0.a.a.b.c.a.f);
        x0.a.j.a i = z.i();
        o0.a.a.b.d.a aVar = z.j;
        if (J != null) {
            o0.a.a.e.f.e(i, aVar.a.a.J(J, "1.1.0"), new i(z), null, new o0.a.a.c.b.j(z), 4);
            OnBoardingViewModel z2 = z();
            o0.a.a.e.g<String> gVar = z2.h;
            Objects.requireNonNull(z2.j.b);
            gVar.i(App.a().getString("Pref.keyName", BuildConfig.FLAVOR));
            OnBoardingViewModel z3 = z();
            o0.a.a.e.g<String> gVar2 = z3.i;
            Objects.requireNonNull(z3.j.b);
            gVar2.i(App.a().getString("Pref.keyImg", BuildConfig.FLAVOR));
            return;
        }
        p0.z.c.i.f("token");
        throw null;
    }

    @Override // o0.a.a.e.h.f
    public void x() {
        z().h.d(this, new h(0, this));
        z().i.d(this, new h(1, this));
        z().g.d(this, new h(2, this));
        z().e.d(this, new o0.a.a.d.n.c(this));
        this.j.a(this, new o0.a.a.d.n.a(this, true));
        TextView textView = (TextView) y(R.id.tv_versi);
        p0.z.c.i.b(textView, "tv_versi");
        textView.setText("1.1.0");
        ((LinearLayout) y(R.id.ll_transparant)).setOnClickListener(new f0(0, this));
        ((TextView) y(R.id.tv_editprofile)).setOnClickListener(new f0(1, this));
        ((ConstraintLayout) y(R.id.cl_notifikasi)).setOnClickListener(new f0(2, this));
        ((ConstraintLayout) y(R.id.cl_pointsaya)).setOnClickListener(new f0(3, this));
        ((ConstraintLayout) y(R.id.cl_pengaturan)).setOnClickListener(new f0(4, this));
        ((ConstraintLayout) y(R.id.cl_undang)).setOnClickListener(new f0(5, this));
        ((ConstraintLayout) y(R.id.cl_bantuan)).setOnClickListener(new f0(6, this));
        ((ConstraintLayout) y(R.id.cl_infoapp)).setOnClickListener(b.f);
        ((ConstraintLayout) y(R.id.cl_keluar)).setOnClickListener(new f0(7, this));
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
