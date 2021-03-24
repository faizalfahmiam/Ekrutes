package com.csdev.ekrutes.industriui.editprofiletalent.keahlian;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import java.util.ArrayList;
import java.util.HashMap;
import m0.a.a.d.e.v;
import m0.a.a.d.e.y0.e;
import m0.a.a.e.h.f;
import n0.a.a.a.u0.m.o1.c;
import n0.g;
import n0.h;
import n0.z.c.i;
import n0.z.c.j;
import n0.z.c.u;
import s0.o.y;

public final class ProfileKeahlianActivity extends f {
    public static final /* synthetic */ int x = 0;
    public final g u = m0.k.a.a.X1(h.NONE, new a(this, null, null));
    public m0.a.a.d.e.y0.a v;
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

    public ProfileKeahlianActivity() {
        new ArrayList();
    }

    @Override // androidx.activity.ComponentActivity, s0.b.c.h, s0.l.b.e, s0.h.b.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131558550);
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
            m0.a.a.e.f.e(i, aVar.a.a.I(str), new m0.a.a.d.e.u(z), null, new v(z), 4);
        } else {
            i.f("token");
            throw null;
        }
    }

    @Override // m0.a.a.e.h.f
    public void x() {
        ((Toolbar) y(2131362466)).setNavigationOnClickListener(new l(0, this));
        ((ExtendedFloatingActionButton) y(2131362066)).setOnClickListener(new l(1, this));
        new ArrayList();
        z().h.d(this, new e(this));
        z().q.d(this, new m0.a.a.d.e.y0.f(this));
        z().m.d(this, new m0.a.a.d.e.y0.g(this));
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
