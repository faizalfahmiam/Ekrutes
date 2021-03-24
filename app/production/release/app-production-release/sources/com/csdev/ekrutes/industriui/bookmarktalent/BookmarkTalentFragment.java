package com.csdev.ekrutes.industriui.bookmarktalent;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import m0.a.a.d.a.c;
import m0.a.a.d.a.d;
import m0.a.a.d.a.f;
import m0.a.a.d.a.m;
import m0.a.a.d.a.n;
import m0.a.a.e.h.g;
import n0.h;
import n0.z.c.i;
import n0.z.c.j;
import n0.z.c.u;
import s0.l.b.e;
import s0.o.y;

public final class BookmarkTalentFragment extends g {
    public final n0.g Y = m0.k.a.a.X1(h.NONE, new a(this, null, null));
    public c Z;
    public HashMap a0;

    public static final class a extends j implements n0.z.b.a<BookmarkViewModel> {
        public final /* synthetic */ y g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(y yVar, a1.a.c.n.a aVar, n0.z.b.a aVar2) {
            super(0);
            this.g = yVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public BookmarkViewModel invoke() {
            return n0.a.a.a.u0.m.o1.c.J(this.g, u.a(BookmarkViewModel.class), null, null);
        }
    }

    public BookmarkTalentFragment() {
        new ArrayList();
    }

    @Override // androidx.fragment.app.Fragment
    public View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (layoutInflater != null) {
            return layoutInflater.inflate(2131558430, viewGroup, false);
        }
        i.f("inflater");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment, m0.a.a.e.h.g
    public void N() {
        super.N();
        HashMap hashMap = this.a0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void X() {
        this.G = true;
        d dVar = new d(this, true);
        e g0 = g0();
        i.b(g0, "requireActivity()");
        g0.j.a(this, dVar);
    }

    @Override // m0.a.a.e.h.g
    public void t0() {
        HashMap hashMap = this.a0;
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
        ((Toolbar) v0(2131362466)).setNavigationOnClickListener(new m0.a.a.d.a.e(this));
        new ArrayList();
        RecyclerView recyclerView = (RecyclerView) v0(2131362352);
        i.b(recyclerView, "rv_bookmark");
        recyclerView.setLayoutManager(new LinearLayoutManager(h()));
        this.Z = new c(new ArrayList(), w0());
        RecyclerView recyclerView2 = (RecyclerView) v0(2131362352);
        i.b(recyclerView2, "rv_bookmark");
        c cVar = this.Z;
        if (cVar != null) {
            recyclerView2.setAdapter(cVar);
            w0().d.d(this, new f(this));
            w0().f.d(this, new m0.a.a.d.a.g(this));
            w0().e.d(this, new m0.a.a.d.a.h(this));
            BookmarkViewModel w02 = w0();
            Objects.requireNonNull(w02);
            String J = m0.b.a.a.a.J(w02.g, m0.b.a.a.a.s("Bearer "));
            w02.e.i(m0.a.a.b.c.a.f);
            v0.a.j.a i = w02.i();
            m0.a.a.b.d.a aVar = w02.g;
            if (J != null) {
                m0.a.a.e.f.e(i, aVar.a.a.T(J), new m(w02), null, new n(w02), 4);
            } else {
                i.f("token");
                throw null;
            }
        } else {
            i.g("adapter");
            throw null;
        }
    }

    public View v0(int i) {
        if (this.a0 == null) {
            this.a0 = new HashMap();
        }
        View view = (View) this.a0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = this.I;
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.a0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final BookmarkViewModel w0() {
        return (BookmarkViewModel) this.Y.getValue();
    }
}
