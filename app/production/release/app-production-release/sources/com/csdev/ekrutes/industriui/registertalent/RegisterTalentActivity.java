package com.csdev.ekrutes.industriui.registertalent;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.material.button.MaterialButton;
import java.util.HashMap;
import m0.a.a.d.n.b;
import m0.a.a.e.h.f;
import n0.a.a.a.u0.m.o1.c;
import n0.g;
import n0.h;
import n0.z.c.j;
import n0.z.c.u;
import s0.o.y;

public final class RegisterTalentActivity extends f {
    public static final /* synthetic */ int x = 0;
    public final g u = m0.k.a.a.X1(h.NONE, new a(this, null, null));
    public boolean v;
    public HashMap w;

    public static final class a extends j implements n0.z.b.a<RegisterTalentViewModel> {
        public final /* synthetic */ y g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(y yVar, a1.a.c.n.a aVar, n0.z.b.a aVar2) {
            super(0);
            this.g = yVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public RegisterTalentViewModel invoke() {
            return c.J(this.g, u.a(RegisterTalentViewModel.class), null, null);
        }
    }

    @Override // androidx.activity.ComponentActivity, s0.b.c.h, s0.l.b.e, s0.h.b.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131558554);
    }

    @Override // m0.a.a.e.h.f
    public void x() {
        z().e.d(this, new b(this));
        z().d.d(this, new m0.a.a.d.n.c(this));
        ((MaterialButton) y(2131361895)).setOnClickListener(new q(0, this));
        ((EditText) y(2131362099)).setOnTouchListener(new m0.a.a.d.n.a(this));
        ((CheckBox) y(2131361927)).setOnClickListener(new q(1, this));
        ((TextView) y(2131362600)).setOnClickListener(new q(2, this));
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

    public final RegisterTalentViewModel z() {
        return (RegisterTalentViewModel) this.u.getValue();
    }
}
