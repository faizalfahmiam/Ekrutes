package com.csdev.ekrutes.industriui.editprofiletalent.ekspektasilokasi;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import m0.a.a.d.e.s;
import m0.a.a.d.e.t;
import m0.a.a.d.e.w0.i;
import m0.a.a.d.e.w0.k;
import m0.a.a.d.e.w0.l;
import m0.a.a.d.e.w0.m;
import m0.a.a.d.e.w0.n;
import m0.a.a.e.h.f;
import n0.a.a.a.u0.m.o1.c;
import n0.g;
import n0.h;
import n0.z.c.j;
import n0.z.c.u;
import s0.o.y;

public final class ProfileEkspektasiActivity extends f {
    public final g u = m0.k.a.a.X1(h.NONE, new a(this, null, null));
    public i v;
    public HashMap w;

    public static final class a extends j implements n0.z.b.a<EditProfileTalentViewModel> {
        public final /* synthetic */ y g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(y yVar, a1.a.c.n.a aVar, n0.z.b.a aVar2) {
            super(0);
            this.g = yVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public EditProfileTalentViewModel invoke() {
            return c.J(this.g, u.a(EditProfileTalentViewModel.class), null, null);
        }
    }

    public ProfileEkspektasiActivity() {
        new ArrayList();
    }

    @Override // androidx.activity.ComponentActivity, s0.b.c.h, s0.l.b.e, s0.h.b.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131558548);
    }

    @Override // s0.l.b.e
    public void onResume() {
        super.onResume();
        EditProfileTalentViewModel z = z();
        Objects.requireNonNull(z);
        StringBuilder sb = new StringBuilder();
        sb.append("Bearer ");
        String J = m0.b.a.a.a.J(z.t, sb);
        z.m.i(m0.a.a.b.c.a.f);
        v0.a.j.a i = z.i();
        m0.a.a.b.d.a aVar = z.t;
        if (J != null) {
            m0.a.a.e.f.e(i, aVar.a.a.m(J), new s(z), null, new t(z), 4);
        } else {
            n0.z.c.i.f("token");
            throw null;
        }
    }

    @Override // m0.a.a.e.h.f
    public void x() {
        ((Toolbar) y(2131362466)).setNavigationOnClickListener(new c0(0, this));
        ((TextView) y(2131362589)).setOnClickListener(new c0(1, this));
        new ArrayList();
        RecyclerView recyclerView = (RecyclerView) y(2131362357);
        n0.z.c.i.b(recyclerView, "rv_lokasi");
        recyclerView.setLayoutManager(new LinearLayoutManager(1, false));
        this.v = new i(new ArrayList(), z());
        RecyclerView recyclerView2 = (RecyclerView) y(2131362357);
        n0.z.c.i.b(recyclerView2, "rv_lokasi");
        i iVar = this.v;
        if (iVar != null) {
            recyclerView2.setAdapter(iVar);
            ((EditText) y(2131362081)).setOnEditorActionListener(new n(this));
            z().e.d(this, new m0.a.a.d.e.w0.j(this));
            z().q.d(this, new k(this));
            z().p.d(this, new l(this));
            z().m.d(this, new m(this));
            return;
        }
        n0.z.c.i.g("adapter");
        throw null;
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

    public final EditProfileTalentViewModel z() {
        return (EditProfileTalentViewModel) this.u.getValue();
    }
}
