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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import m0.a.a.c.b.d;
import m0.a.a.c.b.o;
import m0.a.a.e.h.f;
import m0.h.a.b.h.e;
import m0.h.a.b.h.e0;
import me.relex.circleindicator.CircleIndicator;
import n0.g;
import n0.h;
import n0.z.c.i;
import n0.z.c.j;
import n0.z.c.u;
import s0.o.y;

public final class OnBoardingActivity extends f {
    public static final /* synthetic */ int A = 0;
    public final g u = m0.k.a.a.X1(h.NONE, new a(this, null, null));
    public BottomSheetBehavior<?> v;
    public final g w = m0.k.a.a.Y1(b.g);
    public String x;
    public boolean y;
    public HashMap z;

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
            return n0.a.a.a.u0.m.o1.c.J(this.g, u.a(OnBoardingViewModel.class), null, null);
        }
    }

    public static final class b extends j implements n0.z.b.a<v0.a.j.a> {
        public static final b g = new b();

        public b() {
            super(0);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public v0.a.j.a invoke() {
            return new v0.a.j.a();
        }
    }

    public static final class c<TResult> implements e<m0.h.b.m.a> {
        public final /* synthetic */ OnBoardingActivity a;

        public c(OnBoardingActivity onBoardingActivity) {
            this.a = onBoardingActivity;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // m0.h.a.b.h.e
        public void c(m0.h.b.m.a aVar) {
            m0.h.b.m.a aVar2 = aVar;
            OnBoardingActivity onBoardingActivity = this.a;
            i.b(aVar2, "instanceIdResult");
            onBoardingActivity.x = aVar2.a();
        }
    }

    public static final v0.a.j.a z(OnBoardingActivity onBoardingActivity) {
        return (v0.a.j.a) onBoardingActivity.w.getValue();
    }

    public final void A() {
        BottomSheetBehavior<?> bottomSheetBehavior = this.v;
        if (bottomSheetBehavior != null) {
            m0.a.a.e.i.f.b(bottomSheetBehavior);
            LinearLayout linearLayout = (LinearLayout) y(2131362247);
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
        LinearLayout linearLayout = (LinearLayout) y(2131362247);
        i.b(linearLayout, "ll_transparant");
        if (linearLayout.getVisibility() == 0) {
            A();
        } else {
            this.j.b();
        }
    }

    @Override // androidx.activity.ComponentActivity, s0.b.c.h, s0.l.b.e, s0.h.b.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131558544);
    }

    @Override // m0.a.a.e.h.f
    public void x() {
        FirebaseInstanceId b2 = FirebaseInstanceId.b();
        i.b(b2, "FirebaseInstanceId.getInstance()");
        m0.h.a.b.h.h<m0.h.b.m.a> c2 = b2.c();
        c cVar = new c(this);
        e0 e0Var = (e0) c2;
        Objects.requireNonNull(e0Var);
        e0Var.d(m0.h.a.b.h.j.a, cVar);
        C().f.d(this, new m0.a.a.c.b.c(this));
        C().d.d(this, new d(this));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o(2131230984, "Ekrutes For Talent", "Portal lowongan pekerjaan yang menghubungkan para kandidat dengan perusahaan sesuai bakat, minat, dan kebutuhan."));
        m0.a.a.c.b.f fVar = new m0.a.a.c.b.f(arrayList);
        CircleIndicator circleIndicator = (CircleIndicator) y(2131362183);
        i.b(circleIndicator, "indicator");
        circleIndicator.setVisibility(8);
        ViewPager viewPager = (ViewPager) y(2131361888);
        i.b(viewPager, "boardingPager");
        viewPager.setAdapter(fVar);
        ((CircleIndicator) y(2131362183)).setViewPager((ViewPager) y(2131361888));
        ((ViewPager) y(2131361888)).b(new m0.a.a.c.b.e(this));
        BottomSheetBehavior<?> H = BottomSheetBehavior.H((ConstraintLayout) y(2131361955));
        i.b(H, "BottomSheetBehavior.from(cl_bottomsheet)");
        this.v = H;
        m0.a.a.c.b.a aVar = new m0.a.a.c.b.a(this);
        if (!H.F.contains(aVar)) {
            H.F.add(aVar);
        }
        BottomSheetBehavior<?> bottomSheetBehavior = this.v;
        if (bottomSheetBehavior != null) {
            m0.a.a.e.i.f.b(bottomSheetBehavior);
            ((MaterialButton) y(2131361910)).setOnClickListener(new k0(0, this));
            ((MaterialButton) y(2131361909)).setOnClickListener(new k0(1, this));
            ((MaterialButton) y(2131361908)).setOnClickListener(new k0(2, this));
            ((MaterialButton) y(2131361896)).setOnClickListener(new k0(3, this));
            ((MaterialButton) y(2131361911)).setOnClickListener(new k0(4, this));
            ((LinearLayout) y(2131362247)).setOnClickListener(new k0(5, this));
            ((TextView) y(2131362551)).setOnClickListener(new k0(6, this));
            ((EditText) y(2131362099)).setOnTouchListener(new m0.a.a.c.b.b(this));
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
