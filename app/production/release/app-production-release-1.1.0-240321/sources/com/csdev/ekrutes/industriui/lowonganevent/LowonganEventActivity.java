package com.csdev.ekrutes.industriui.lowonganevent;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.karumi.dexter.R;
import java.util.HashMap;
import o0.a.a.d.l.b;
import o0.a.a.d.l.d;
import o0.a.a.d.l.e;
import o0.a.a.d.l.i;
import o0.a.a.e.h.f;
import p0.a.a.a.u0.m.o1.c;
import p0.g;
import p0.h;
import p0.q;
import p0.z.c.j;
import p0.z.c.u;
import u0.o.y;

public final class LowonganEventActivity extends f {
    public static final /* synthetic */ int x = 0;
    public final g u = o0.k.a.a.X1(h.NONE, new a(this, null, null));
    public String v;
    public HashMap w;

    public static final class a extends j implements p0.z.b.a<LowonganEventViewModel> {
        public final /* synthetic */ y g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(y yVar, c1.a.c.n.a aVar, p0.z.b.a aVar2) {
            super(0);
            this.g = yVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public LowonganEventViewModel invoke() {
            return c.J(this.g, u.a(LowonganEventViewModel.class), null, null);
        }
    }

    @Override // androidx.activity.ComponentActivity, u0.l.b.e, u0.h.b.f, u0.b.c.h
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.lowongan_event_activity);
    }

    @Override // u0.l.b.e
    public void onResume() {
        super.onResume();
        if (this.v != null) {
            LowonganEventViewModel z = z();
            String str = this.v;
            if (str != null) {
                z.e.i(o0.a.a.b.c.a.f);
                x0.a.j.a i = z.i();
                o0.a.a.b.d.a aVar = z.h;
                String str2 = z.g;
                if (str2 != null) {
                    o0.a.a.e.f.e(i, aVar.a.a.z(str2, str), new o0.a.a.d.l.h(z), null, new i(z), 4);
                } else {
                    p0.z.c.i.f("token");
                    throw null;
                }
            } else {
                throw new q("null cannot be cast to non-null type kotlin.String");
            }
        }
    }

    @Override // o0.a.a.e.h.f
    public void x() {
        this.v = getIntent().getStringExtra("idEvent");
        z().d.d(this, new o0.a.a.d.l.c(this));
        z().f.d(this, new d(this));
        z().e.d(this, new e(this));
        ((Toolbar) y(R.id.toolbar)).setNavigationOnClickListener(new b(this));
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

    public final LowonganEventViewModel z() {
        return (LowonganEventViewModel) this.u.getValue();
    }
}
