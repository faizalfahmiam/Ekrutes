package com.csdev.ekrutes.industriui.editprofiletalent.bahasa;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import java.util.HashMap;
import m0.a.a.d.e.q;
import m0.a.a.d.e.r;
import m0.a.a.e.h.f;
import n0.a.a.a.u0.m.o1.c;
import n0.g;
import n0.h;
import n0.z.c.i;
import n0.z.c.j;
import n0.z.c.u;
import s0.o.y;

public final class ProfileBahasaActivity extends f {
    public static final /* synthetic */ int x = 0;
    public final g u = m0.k.a.a.X1(h.NONE, new a(this, null, null));
    public m0.a.a.d.e.u0.a v;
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

    public static final class b implements View.OnClickListener {
        public final /* synthetic */ ProfileBahasaActivity f;

        public b(ProfileBahasaActivity profileBahasaActivity) {
            this.f = profileBahasaActivity;
        }

        public final void onClick(View view) {
            m0.a.a.e.f.g(this.f, KelolaBahasaActivity.class);
        }
    }

    @Override // androidx.activity.ComponentActivity, s0.b.c.h, s0.l.b.e, s0.h.b.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131558546);
    }

    @Override // s0.l.b.e
    public void onResume() {
        super.onResume();
        EditProfileTalentViewModel z = z();
        z.m.i(m0.a.a.b.c.a.f);
        v0.a.j.a i = z.i();
        m0.a.a.b.d.a aVar = z.t;
        String str = z.s;
        if (str != null) {
            m0.a.a.e.f.e(i, aVar.a.a.w(str), new q(z), null, new r(z), 4);
        } else {
            i.f("token");
            throw null;
        }
    }

    @Override // m0.a.a.e.h.f
    public void x() {
        ((Toolbar) y(2131362466)).setNavigationOnClickListener(new f(0, this));
        ((ExtendedFloatingActionButton) y(2131362065)).setOnClickListener(new f(1, this));
        ((ExtendedFloatingActionButton) y(2131362065)).setOnClickListener(new b(this));
        z().i.d(this, new m0.a.a.d.e.u0.f(this));
        z().q.d(this, new m0.a.a.d.e.u0.g(this));
        z().m.d(this, new m0.a.a.d.e.u0.h(this));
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
