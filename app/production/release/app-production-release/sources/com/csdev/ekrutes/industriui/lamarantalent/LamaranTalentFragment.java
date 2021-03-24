package com.csdev.ekrutes.industriui.lamarantalent;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import java.util.HashMap;
import m0.a.a.d.i.d;
import m0.a.a.d.i.f;
import m0.a.a.d.i.k;
import m0.a.a.d.i.l;
import m0.a.a.e.h.g;
import n0.a.a.a.u0.m.o1.c;
import n0.h;
import n0.z.c.i;
import n0.z.c.j;
import n0.z.c.u;
import s0.l.b.e;
import s0.o.y;

public final class LamaranTalentFragment extends g {
    public static final /* synthetic */ int a0 = 0;
    public final n0.g Y = m0.k.a.a.X1(h.NONE, new a(this, null, null));
    public HashMap Z;

    public static final class a extends j implements n0.z.b.a<LamaranViewModel> {
        public final /* synthetic */ y g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(y yVar, a1.a.c.n.a aVar, n0.z.b.a aVar2) {
            super(0);
            this.g = yVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public LamaranViewModel invoke() {
            return c.J(this.g, u.a(LamaranViewModel.class), null, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (layoutInflater != null) {
            return layoutInflater.inflate(2131558488, viewGroup, false);
        }
        i.f("inflater");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment, m0.a.a.e.h.g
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
        x0();
        d dVar = new d(this, true);
        e g0 = g0();
        i.b(g0, "requireActivity()");
        g0.j.a(this, dVar);
    }

    @Override // m0.a.a.e.h.g
    public void t0() {
        HashMap hashMap = this.Z;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // m0.a.a.e.h.g
    public void u0() {
        d dVar = new d(this, true);
        e g0 = g0();
        i.b(g0, "requireActivity()");
        g0.j.a(this, dVar);
        w0().g.d(this, new m0.a.a.d.i.g(this));
        w0().e.d(this, new m0.a.a.d.i.h(this));
        w0().f.d(this, new m0.a.a.d.i.i(this));
        w0().d.d(this, new m0.a.a.d.i.j(this));
        ((Toolbar) v0(2131362466)).setNavigationOnClickListener(new f(this));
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

    public final LamaranViewModel w0() {
        return (LamaranViewModel) this.Y.getValue();
    }

    public final void x0() {
        LamaranViewModel w02 = w0();
        w02.d.i(m0.a.a.b.c.a.f);
        v0.a.j.a i = w02.i();
        m0.a.a.b.d.a aVar = w02.i;
        String str = w02.h;
        if (str != null) {
            m0.a.a.e.f.e(i, aVar.a.a.X(str), new k(w02), null, new l(w02), 4);
        } else {
            i.f("token");
            throw null;
        }
    }
}
