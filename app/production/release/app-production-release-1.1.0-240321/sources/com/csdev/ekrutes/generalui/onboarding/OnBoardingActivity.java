package com.csdev.ekrutes.generalui.onboarding;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.iid.FirebaseInstanceId;
import com.karumi.dexter.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import me.relex.circleindicator.CircleIndicator;
import o0.a.a.c.b.d;
import o0.a.a.c.b.o;
import o0.a.a.e.h.f;
import o0.h.a.b.h.e;
import o0.h.a.b.h.e0;
import p0.g;
import p0.h;
import p0.z.c.i;
import p0.z.c.j;
import p0.z.c.u;
import u0.o.y;

public final class OnBoardingActivity extends f {
    public static final /* synthetic */ int A = 0;
    public final g u = o0.k.a.a.X1(h.NONE, new a(this, null, null));
    public BottomSheetBehavior<?> v;
    public final g w = o0.k.a.a.Y1(b.g);
    public String x;
    public boolean y;
    public HashMap z;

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
            return p0.a.a.a.u0.m.o1.c.J(this.g, u.a(OnBoardingViewModel.class), null, null);
        }
    }

    public static final class b extends j implements p0.z.b.a<x0.a.j.a> {
        public static final b g = new b();

        public b() {
            super(0);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public x0.a.j.a invoke() {
            return new x0.a.j.a();
        }
    }

    public static final class c<TResult> implements e<o0.h.b.m.a> {
        public final /* synthetic */ OnBoardingActivity a;

        public c(OnBoardingActivity onBoardingActivity) {
            this.a = onBoardingActivity;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // o0.h.a.b.h.e
        public void c(o0.h.b.m.a aVar) {
            o0.h.b.m.a aVar2 = aVar;
            OnBoardingActivity onBoardingActivity = this.a;
            i.b(aVar2, "instanceIdResult");
            onBoardingActivity.x = aVar2.a();
        }
    }

    public static final x0.a.j.a z(OnBoardingActivity onBoardingActivity) {
        return (x0.a.j.a) onBoardingActivity.w.getValue();
    }

    public final void A() {
        BottomSheetBehavior<?> bottomSheetBehavior = this.v;
        if (bottomSheetBehavior != null) {
            o0.a.a.e.i.f.b(bottomSheetBehavior);
            LinearLayout linearLayout = (LinearLayout) y(R.id.ll_transparant);
            i.b(linearLayout, "ll_transparant");
            linearLayout.setVisibility(8);
            return;
        }
        i.g("bottomSheetBehavior");
        throw null;
    }

    public final BottomSheetBehavior<?> B() {
        BottomSheetBehavior<?> bottomSheetBehavior = this.v;
        if (bottomSheetBehavior != null) {
            return bottomSheetBehavior;
        }
        i.g("bottomSheetBehavior");
        throw null;
    }

    public final OnBoardingViewModel C() {
        return (OnBoardingViewModel) this.u.getValue();
    }

    @Override // androidx.activity.ComponentActivity
    public void onBackPressed() {
        LinearLayout linearLayout = (LinearLayout) y(R.id.ll_transparant);
        i.b(linearLayout, "ll_transparant");
        if (linearLayout.getVisibility() == 0) {
            A();
        } else {
            this.j.b();
        }
    }

    @Override // androidx.activity.ComponentActivity, u0.l.b.e, u0.h.b.f, u0.b.c.h
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.onboarding_activity);
    }

    @Override // o0.a.a.e.h.f
    public void x() {
        FirebaseInstanceId b2 = FirebaseInstanceId.b();
        i.b(b2, "FirebaseInstanceId.getInstance()");
        o0.h.a.b.h.h<o0.h.b.m.a> c2 = b2.c();
        c cVar = new c(this);
        e0 e0Var = (e0) c2;
        Objects.requireNonNull(e0Var);
        e0Var.d(o0.h.a.b.h.j.a, cVar);
        C().f.d(this, new o0.a.a.c.b.c(this));
        C().d.d(this, new d(this));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o(R.drawable.img_onboard_talent, "Ekrutes For Talent", "Portal lowongan pekerjaan yang menghubungkan para kandidat dengan perusahaan sesuai bakat, minat, dan kebutuhan."));
        o0.a.a.c.b.f fVar = new o0.a.a.c.b.f(arrayList);
        CircleIndicator circleIndicator = (CircleIndicator) y(R.id.indicator);
        i.b(circleIndicator, "indicator");
        circleIndicator.setVisibility(8);
        ViewPager viewPager = (ViewPager) y(R.id.boardingPager);
        i.b(viewPager, "boardingPager");
        viewPager.setAdapter(fVar);
        ((CircleIndicator) y(R.id.indicator)).setViewPager((ViewPager) y(R.id.boardingPager));
        ((ViewPager) y(R.id.boardingPager)).b(new o0.a.a.c.b.e(this));
        BottomSheetBehavior<?> H = BottomSheetBehavior.H((ConstraintLayout) y(R.id.cl_bottomsheet));
        i.b(H, "BottomSheetBehavior.from(cl_bottomsheet)");
        this.v = H;
        o0.a.a.c.b.a aVar = new o0.a.a.c.b.a(this);
        if (!H.F.contains(aVar)) {
            H.F.add(aVar);
        }
        BottomSheetBehavior<?> bottomSheetBehavior = this.v;
        if (bottomSheetBehavior != null) {
            o0.a.a.e.i.f.b(bottomSheetBehavior);
            ((MaterialButton) y(R.id.btn_login_talent)).setOnClickListener(new m0(0, this));
            ((MaterialButton) y(R.id.btn_login_employee)).setOnClickListener(new m0(1, this));
            ((MaterialButton) y(R.id.btn_login)).setOnClickListener(new m0(2, this));
            ((MaterialButton) y(R.id.btn_buatakun_talent)).setOnClickListener(new m0(3, this));
            ((MaterialButton) y(R.id.btn_masuk)).setOnClickListener(new m0(4, this));
            ((LinearLayout) y(R.id.ll_transparant)).setOnClickListener(new m0(5, this));
            ((TextView) y(R.id.tv_lupapass)).setOnClickListener(new m0(6, this));
            ((EditText) y(R.id.et_password)).setOnTouchListener(new o0.a.a.c.b.b(this));
            return;
        }
        i.g("bottomSheetBehavior");
        throw null;
    }

    public View y(int i) {
        if (this.z == null) {
            this.z = new HashMap();
        }
        View view = (View) this.z.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.z.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }
}
