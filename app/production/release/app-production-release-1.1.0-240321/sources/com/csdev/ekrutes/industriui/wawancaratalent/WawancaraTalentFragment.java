package com.csdev.ekrutes.industriui.wawancaratalent;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import com.karumi.dexter.R;
import java.util.HashMap;
import o0.a.a.e.f;
import o0.a.a.e.h.g;
import p0.a.a.a.u0.m.o1.c;
import p0.h;
import p0.z.c.i;
import p0.z.c.j;
import p0.z.c.u;
import u0.l.b.e;
import u0.o.y;

public final class WawancaraTalentFragment extends g {
    public final p0.g Y = o0.k.a.a.X1(h.NONE, new a(this, null, null));
    public HashMap Z;

    public static final class a extends j implements p0.z.b.a<WawancaraViewModel> {
        public final /* synthetic */ y g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(y yVar, c1.a.c.n.a aVar, p0.z.b.a aVar2) {
            super(0);
            this.g = yVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public WawancaraViewModel invoke() {
            return c.J(this.g, u.a(WawancaraViewModel.class), null, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (layoutInflater != null) {
            return layoutInflater.inflate(R.layout.wawancara_talent_fragment, viewGroup, false);
        }
        i.f("inflater");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment, o0.a.a.e.h.g
    public void N() {
        super.N();
        HashMap hashMap = this.Z;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void X() {
        this.G = true;
        WawancaraViewModel w02 = w0();
        w02.d.i(o0.a.a.b.c.a.f);
        x0.a.j.a i = w02.i();
        o0.a.a.b.d.a aVar = w02.h;
        String str = w02.g;
        if (str != null) {
            f.e(i, aVar.a.a.g(str), new o0.a.a.d.t.i(w02), null, new o0.a.a.d.t.j(w02), 4);
            o0.a.a.d.t.c cVar = new o0.a.a.d.t.c(this, true);
            e g0 = g0();
            i.b(g0, "requireActivity()");
            g0.j.a(this, cVar);
            return;
        }
        i.f("token");
        throw null;
    }

    @Override // o0.a.a.e.h.g
    public void t0() {
        HashMap hashMap = this.Z;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // o0.a.a.e.h.g
    public void u0() {
        w0().e.d(this, new o0.a.a.d.t.f(this));
        w0().f.d(this, new o0.a.a.d.t.g(this));
        w0().d.d(this, new o0.a.a.d.t.h(this));
        o0.a.a.d.t.c cVar = new o0.a.a.d.t.c(this, true);
        e g0 = g0();
        i.b(g0, "requireActivity()");
        g0.j.a(this, cVar);
        ((Toolbar) v0(R.id.toolbar)).setNavigationOnClickListener(new o0.a.a.d.t.e(this));
    }

    public View v0(int i) {
        if (this.Z == null) {
            this.Z = new HashMap();
        }
        View view = (View) this.Z.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = this.I;
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.Z.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final WawancaraViewModel w0() {
        return (WawancaraViewModel) this.Y.getValue();
    }
}
