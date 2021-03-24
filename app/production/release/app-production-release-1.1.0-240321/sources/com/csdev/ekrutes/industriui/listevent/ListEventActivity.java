package com.csdev.ekrutes.industriui.listevent;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.karumi.dexter.R;
import java.util.HashMap;
import o0.a.a.d.k.b;
import o0.a.a.d.k.d;
import o0.a.a.d.k.e;
import o0.a.a.d.k.i;
import o0.a.a.e.h.f;
import p0.a.a.a.u0.m.o1.c;
import p0.g;
import p0.h;
import p0.z.c.j;
import p0.z.c.u;
import u0.o.y;

public final class ListEventActivity extends f {
    public static final /* synthetic */ int w = 0;
    public final g u = o0.k.a.a.X1(h.NONE, new a(this, null, null));
    public HashMap v;

    public static final class a extends j implements p0.z.b.a<ListEventViewModel> {
        public final /* synthetic */ y g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(y yVar, c1.a.c.n.a aVar, p0.z.b.a aVar2) {
            super(0);
            this.g = yVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public ListEventViewModel invoke() {
            return c.J(this.g, u.a(ListEventViewModel.class), null, null);
        }
    }

    @Override // androidx.activity.ComponentActivity, u0.l.b.e, u0.h.b.f, u0.b.c.h
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.list_event_activity);
    }

    @Override // u0.l.b.e
    public void onResume() {
        super.onResume();
        ListEventViewModel z = z();
        z.e.i(o0.a.a.b.c.a.f);
        x0.a.j.a i = z.i();
        o0.a.a.b.d.a aVar = z.h;
        String str = z.g;
        if (str != null) {
            o0.a.a.e.f.e(i, aVar.a.a.D(str), new o0.a.a.d.k.h(z), null, new i(z), 4);
        } else {
            p0.z.c.i.f("token");
            throw null;
        }
    }

    @Override // o0.a.a.e.h.f
    public void x() {
        z().d.d(this, new o0.a.a.d.k.c(this));
        z().f.d(this, new d(this));
        z().e.d(this, new e(this));
        ((Toolbar) y(R.id.toolbar)).setNavigationOnClickListener(new b(this));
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

    public final ListEventViewModel z() {
        return (ListEventViewModel) this.u.getValue();
    }
}
