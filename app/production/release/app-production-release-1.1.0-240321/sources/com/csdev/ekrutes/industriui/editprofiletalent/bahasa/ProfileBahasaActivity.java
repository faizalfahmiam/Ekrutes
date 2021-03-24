package com.csdev.ekrutes.industriui.editprofiletalent.bahasa;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.karumi.dexter.R;
import java.util.HashMap;
import o0.a.a.d.f.q;
import o0.a.a.d.f.r;
import o0.a.a.e.h.f;
import p0.a.a.a.u0.m.o1.c;
import p0.g;
import p0.h;
import p0.z.c.i;
import p0.z.c.j;
import p0.z.c.u;
import u0.o.y;

public final class ProfileBahasaActivity extends f {
    public static final /* synthetic */ int x = 0;
    public final g u = o0.k.a.a.X1(h.NONE, new a(this, null, null));
    public o0.a.a.d.f.u0.a v;
    public HashMap w;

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
        public final /* synthetic */ ProfileBahasaActivity f;

        public b(ProfileBahasaActivity profileBahasaActivity) {
            this.f = profileBahasaActivity;
        }

        public final void onClick(View view) {
            o0.a.a.e.f.g(this.f, KelolaBahasaActivity.class);
        }
    }

    @Override // androidx.activity.ComponentActivity, u0.l.b.e, u0.h.b.f, u0.b.c.h
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.profile_bahasa_activity);
    }

    @Override // u0.l.b.e
    public void onResume() {
        super.onResume();
        EditProfileTalentViewModel z = z();
        z.m.i(o0.a.a.b.c.a.f);
        x0.a.j.a i = z.i();
        o0.a.a.b.d.a aVar = z.t;
        String str = z.s;
        if (str != null) {
            o0.a.a.e.f.e(i, aVar.a.a.w(str), new q(z), null, new r(z), 4);
        } else {
            i.f("token");
            throw null;
        }
    }

    @Override // o0.a.a.e.h.f
    public void x() {
        ((Toolbar) y(R.id.toolbar)).setNavigationOnClickListener(new f(0, this));
        ((ExtendedFloatingActionButton) y(R.id.efab_tambah_bahasa)).setOnClickListener(new f(1, this));
        ((ExtendedFloatingActionButton) y(R.id.efab_tambah_bahasa)).setOnClickListener(new b(this));
        z().i.d(this, new o0.a.a.d.f.u0.f(this));
        z().q.d(this, new o0.a.a.d.f.u0.g(this));
        z().m.d(this, new o0.a.a.d.f.u0.h(this));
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
