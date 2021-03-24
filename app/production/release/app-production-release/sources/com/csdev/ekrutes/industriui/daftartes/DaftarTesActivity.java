package com.csdev.ekrutes.industriui.daftartes;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import java.util.HashMap;
import m0.a.a.d.b.b;
import m0.a.a.d.b.d;
import m0.a.a.d.b.e;
import m0.a.a.d.b.i;
import m0.a.a.e.h.f;
import n0.a.a.a.u0.m.o1.c;
import n0.g;
import n0.h;
import n0.z.c.j;
import n0.z.c.u;
import s0.o.y;

public final class DaftarTesActivity extends f {
    public final g u = m0.k.a.a.X1(h.NONE, new a(this, null, null));
    public HashMap v;

    public static final class a extends j implements n0.z.b.a<DaftarTesViewModel> {
        public final /* synthetic */ y g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(y yVar, a1.a.c.n.a aVar, n0.z.b.a aVar2) {
            super(0);
            this.g = yVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public DaftarTesViewModel invoke() {
            return c.J(this.g, u.a(DaftarTesViewModel.class), null, null);
        }
    }

    @Override // androidx.activity.ComponentActivity, s0.b.c.h, s0.l.b.e, s0.h.b.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131558438);
    }

    @Override // s0.l.b.e
    public void onResume() {
        super.onResume();
        DaftarTesViewModel z = z();
        z.e.i(m0.a.a.b.c.a.f);
        v0.a.j.a i = z.i();
        m0.a.a.b.d.a aVar = z.h;
        String str = z.g;
        if (str != null) {
            m0.a.a.e.f.e(i, aVar.a.a.V(str), new m0.a.a.d.b.h(z), null, new i(z), 4);
        } else {
            n0.z.c.i.f("token");
            throw null;
        }
    }

    @Override // m0.a.a.e.h.f
    public void x() {
        z().d.d(this, new m0.a.a.d.b.c(this));
        z().f.d(this, new d(this));
        z().e.d(this, new e(this));
        ((Toolbar) y(2131362466)).setNavigationOnClickListener(new b(this));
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

    public final DaftarTesViewModel z() {
        return (DaftarTesViewModel) this.u.getValue();
    }
}
