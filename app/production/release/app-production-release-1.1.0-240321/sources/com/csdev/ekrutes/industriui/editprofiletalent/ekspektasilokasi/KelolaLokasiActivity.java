package com.csdev.ekrutes.industriui.editprofiletalent.ekspektasilokasi;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.google.android.material.button.MaterialButton;
import com.karumi.dexter.R;
import java.util.HashMap;
import java.util.Objects;
import o0.a.a.d.f.e0;
import o0.a.a.d.f.f0;
import o0.a.a.d.f.m0;
import o0.a.a.d.f.n0;
import o0.a.a.d.f.w0.d;
import o0.a.a.e.h.f;
import p0.a.a.a.u0.m.o1.c;
import p0.g;
import p0.h;
import p0.z.c.i;
import p0.z.c.j;
import p0.z.c.u;
import u0.o.y;

public final class KelolaLokasiActivity extends f {
    public static final /* synthetic */ int y = 0;
    public int u;
    public int v;
    public final g w = o0.k.a.a.X1(h.NONE, new a(this, null, null));
    public HashMap x;

    public static final class a extends j implements p0.z.b.a<EditProfileTalentViewModel> {
        public final /* synthetic */ y g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(y yVar, c1.a.c.n.a aVar, p0.z.b.a aVar2) {
            super(0);
            this.g = yVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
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
            String J = o0.b.a.a.a.J(z.t, sb);
            z.m.i(o0.a.a.b.c.a.f);
            x0.a.j.a i4 = z.i();
            o0.a.a.b.d.a aVar = z.t;
            if (J != null) {
                o0.a.a.e.f.e(i4, aVar.a.a.V(J, i2, i3), new m0(z), null, new n0(z), 4);
            } else {
                i.f("token");
                throw null;
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, u0.l.b.e, u0.h.b.f, u0.b.c.h
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.kelola_lokasi_activity);
    }

    @Override // o0.a.a.e.h.f
    public void x() {
        ((Toolbar) y(R.id.toolbar)).setNavigationOnClickListener(new o0.a.a.d.f.w0.a(this));
        z().q.d(this, new o0.a.a.d.f.w0.b(this));
        z().f.d(this, new d(this));
        z().g.d(this, new o0.a.a.d.f.w0.f(this));
        z().m.d(this, new o0.a.a.d.f.w0.g(this));
        EditProfileTalentViewModel z = z();
        Objects.requireNonNull(z);
        String J = o0.b.a.a.a.J(z.t, o0.b.a.a.a.s("Bearer "));
        z.m.i(o0.a.a.b.c.a.f);
        x0.a.j.a i = z.i();
        o0.a.a.b.d.a aVar = z.t;
        if (J != null) {
            o0.a.a.e.f.e(i, aVar.a.a.v(J), new e0(z), null, new f0(z), 4);
            ((MaterialButton) y(R.id.btn_berikutnya)).setOnClickListener(new b(this));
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
