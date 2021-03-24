package com.csdev.ekrutes.industriui.editprofiletalent.ekspektasilokasi;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.google.android.material.button.MaterialButton;
import java.util.HashMap;
import java.util.Objects;
import m0.a.a.d.e.e0;
import m0.a.a.d.e.f0;
import m0.a.a.d.e.m0;
import m0.a.a.d.e.n0;
import m0.a.a.d.e.w0.d;
import m0.a.a.e.h.f;
import n0.a.a.a.u0.m.o1.c;
import n0.g;
import n0.h;
import n0.z.c.i;
import n0.z.c.j;
import n0.z.c.u;
import s0.o.y;

public final class KelolaLokasiActivity extends f {
    public static final /* synthetic */ int y = 0;
    public int u;
    public int v;
    public final g w = m0.k.a.a.X1(h.NONE, new a(this, null, null));
    public HashMap x;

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

    public static final class b implements View.OnClickListener {
        public final /* synthetic */ KelolaLokasiActivity f;

        public b(KelolaLokasiActivity kelolaLokasiActivity) {
            this.f = kelolaLokasiActivity;
        }

        public final void onClick(View view) {
            KelolaLokasiActivity kelolaLokasiActivity = this.f;
            int i = KelolaLokasiActivity.y;
            EditProfileTalentViewModel z = kelolaLokasiActivity.z();
            KelolaLokasiActivity kelolaLokasiActivity2 = this.f;
            int i2 = kelolaLokasiActivity2.u;
            int i3 = kelolaLokasiActivity2.v;
            Objects.requireNonNull(z);
            StringBuilder sb = new StringBuilder();
            sb.append("Bearer ");
            String J = m0.b.a.a.a.J(z.t, sb);
            z.m.i(m0.a.a.b.c.a.f);
            v0.a.j.a i4 = z.i();
            m0.a.a.b.d.a aVar = z.t;
            if (J != null) {
                m0.a.a.e.f.e(i4, aVar.a.a.S(J, i2, i3), new m0(z), null, new n0(z), 4);
            } else {
                i.f("token");
                throw null;
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, s0.b.c.h, s0.l.b.e, s0.h.b.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131558484);
    }

    @Override // m0.a.a.e.h.f
    public void x() {
        ((Toolbar) y(2131362466)).setNavigationOnClickListener(new m0.a.a.d.e.w0.a(this));
        z().q.d(this, new m0.a.a.d.e.w0.b(this));
        z().f.d(this, new d(this));
        z().g.d(this, new m0.a.a.d.e.w0.f(this));
        z().m.d(this, new m0.a.a.d.e.w0.g(this));
        EditProfileTalentViewModel z = z();
        Objects.requireNonNull(z);
        String J = m0.b.a.a.a.J(z.t, m0.b.a.a.a.s("Bearer "));
        z.m.i(m0.a.a.b.c.a.f);
        v0.a.j.a i = z.i();
        m0.a.a.b.d.a aVar = z.t;
        if (J != null) {
            m0.a.a.e.f.e(i, aVar.a.a.v(J), new e0(z), null, new f0(z), 4);
            ((MaterialButton) y(2131361894)).setOnClickListener(new b(this));
            return;
        }
        i.f("token");
        throw null;
    }

    public View y(int i) {
        if (this.x == null) {
            this.x = new HashMap();
        }
        View view = (View) this.x.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.x.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final EditProfileTalentViewModel z() {
        return (EditProfileTalentViewModel) this.w.getValue();
    }
}
