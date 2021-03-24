package o0.a.a.d.r;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.csdev.ekrutes.industriui.testtalent.TestTalentViewModel;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.karumi.dexter.R;
import java.util.HashMap;
import o0.a.a.e.f;
import o0.a.a.e.h.g;
import p0.h;
import p0.z.c.i;
import p0.z.c.j;
import p0.z.c.u;
import u0.o.y;

public final class b extends g {
    public static final /* synthetic */ int d0 = 0;
    public final p0.g Y = o0.k.a.a.X1(h.NONE, new a(this, null, null));
    public final p0.g Z = o0.k.a.a.Y1(C0037b.g);
    public BottomSheetBehavior<?> a0;
    public final BroadcastReceiver b0 = new c(this);
    public HashMap c0;

    public static final class a extends j implements p0.z.b.a<TestTalentViewModel> {
        public final /* synthetic */ y g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(y yVar, c1.a.c.n.a aVar, p0.z.b.a aVar2) {
            super(0);
            this.g = yVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public TestTalentViewModel invoke() {
            return p0.a.a.a.u0.m.o1.c.J(this.g, u.a(TestTalentViewModel.class), null, null);
        }
    }

    /* renamed from: o0.a.a.d.r.b$b  reason: collision with other inner class name */
    public static final class C0037b extends j implements p0.z.b.a<x0.a.j.a> {
        public static final C0037b g = new C0037b();

        public C0037b() {
            super(0);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public x0.a.j.a invoke() {
            return new x0.a.j.a();
        }
    }

    public static final class c extends BroadcastReceiver {
        public final /* synthetic */ b a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public c(b bVar) {
            this.a = bVar;
        }

        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                i.f("intent");
                throw null;
            } else if (context != null && this.a.y()) {
                this.a.y0();
            }
        }
    }

    public static final /* synthetic */ BottomSheetBehavior w0(b bVar) {
        BottomSheetBehavior<?> bottomSheetBehavior = bVar.a0;
        if (bottomSheetBehavior != null) {
            return bottomSheetBehavior;
        }
        i.g("bottomSheetBehavior");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (layoutInflater != null) {
            return layoutInflater.inflate(R.layout.test_talent_fragment, viewGroup, false);
        }
        i.f("inflater");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public void M() {
        this.G = true;
        f.c();
    }

    @Override // androidx.fragment.app.Fragment, o0.a.a.e.h.g
    public void N() {
        super.N();
        HashMap hashMap = this.c0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // o0.a.a.e.h.g
    public void t0() {
        HashMap hashMap = this.c0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // o0.a.a.e.h.g
    public void u0() {
        x0().f.d(this, new d(this));
        x0().g.d(this, new e(this));
        x0().h.d(this, new f(this));
        x0().d.d(this, new d0(0, this));
        x0().e.d(this, new d0(1, this));
        Context h = h();
        if (h != null) {
            u0.q.a.a.a(h).b(this.b0, new IntentFilter("testtalent"));
        }
        BottomSheetBehavior<?> H = BottomSheetBehavior.H((ConstraintLayout) v0(R.id.cl_bottomsheet_ikutites));
        i.b(H, "BottomSheetBehavior.from(cl_bottomsheet_ikutites)");
        this.a0 = H;
        c cVar = new c(this);
        if (!H.F.contains(cVar)) {
            H.F.add(cVar);
        }
        BottomSheetBehavior<?> bottomSheetBehavior = this.a0;
        if (bottomSheetBehavior != null) {
            o0.a.a.e.i.f.b(bottomSheetBehavior);
            ((LinearLayout) v0(R.id.ll_transparant)).setOnClickListener(new a0(0, this));
            ((ExtendedFloatingActionButton) v0(R.id.efab_ikuti_test)).setOnClickListener(new a0(1, this));
            ((MaterialButton) v0(R.id.btn_kerjakan)).setOnClickListener(new a0(2, this));
            ((CardView) v0(R.id.cv_daftar_test)).setOnClickListener(new a0(3, this));
            ((CardView) v0(R.id.cv_undangan_test)).setOnClickListener(new a0(4, this));
            y0();
            return;
        }
        i.g("bottomSheetBehavior");
        throw null;
    }

    public View v0(int i) {
        if (this.c0 == null) {
            this.c0 = new HashMap();
        }
        View view = (View) this.c0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = this.I;
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.c0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final TestTalentViewModel x0() {
        return (TestTalentViewModel) this.Y.getValue();
    }

    public final void y0() {
        TestTalentViewModel x02 = x0();
        x02.e.i(o0.a.a.b.c.a.f);
        x0.a.j.a i = x02.i();
        o0.a.a.b.d.a aVar = x02.j;
        String str = x02.i;
        if (str != null) {
            f.e(i, aVar.a.a.e(str), new g(x02), null, new h(x02), 4);
        } else {
            i.f("token");
            throw null;
        }
    }
}
