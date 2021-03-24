package com.csdev.ekrutes.industriui.profiletalent;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.HashMap;
import java.util.Objects;
import m0.a.a.e.f;
import m0.a.a.e.h.g;
import n0.a.a.a.u0.m.o1.c;
import n0.h;
import n0.z.c.i;
import n0.z.c.j;
import n0.z.c.u;
import s0.l.b.e;
import s0.o.y;

public final class ProfileTalentFragment extends g {
    public static final /* synthetic */ int a0 = 0;
    public final n0.g Y = m0.k.a.a.X1(h.NONE, new a(this, null, null));
    public HashMap Z;

    public static final class a extends j implements n0.z.b.a<ProfileTalentViewModel> {
        public final /* synthetic */ y g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(y yVar, a1.a.c.n.a aVar, n0.z.b.a aVar2) {
            super(0);
            this.g = yVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public ProfileTalentViewModel invoke() {
            return c.J(this.g, u.a(ProfileTalentViewModel.class), null, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (layoutInflater != null) {
            return layoutInflater.inflate(2131558553, viewGroup, false);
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
        ProfileTalentViewModel w02 = w0();
        Objects.requireNonNull(w02);
        StringBuilder sb = new StringBuilder();
        sb.append("Bearer ");
        String J = m0.b.a.a.a.J(w02.g, sb);
        w02.e.i(m0.a.a.b.c.a.f);
        v0.a.j.a i = w02.i();
        m0.a.a.b.d.a aVar = w02.g;
        if (J != null) {
            f.e(i, aVar.a.a.D(J), new m0.a.a.d.m.i(w02), null, new m0.a.a.d.m.j(w02), 4);
            m0.a.a.d.m.a aVar2 = new m0.a.a.d.m.a(this, true);
            e g0 = g0();
            i.b(g0, "requireActivity()");
            g0.j.a(this, aVar2);
            return;
        }
        i.f("token");
        throw null;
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
        m0.a.a.d.m.a aVar = new m0.a.a.d.m.a(this, true);
        e g0 = g0();
        i.b(g0, "requireActivity()");
        g0.j.a(this, aVar);
        w0().d.d(this, new m0.a.a.d.m.f(this));
        w0().f.d(this, new m0.a.a.d.m.g(this));
        w0().e.d(this, new m0.a.a.d.m.h(this));
        ((ImageView) v0(2131362189)).setOnClickListener(new n(0, this));
        ((ImageView) v0(2131362197)).setOnClickListener(new n(1, this));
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

    public final ProfileTalentViewModel w0() {
        return (ProfileTalentViewModel) this.Y.getValue();
    }
}
