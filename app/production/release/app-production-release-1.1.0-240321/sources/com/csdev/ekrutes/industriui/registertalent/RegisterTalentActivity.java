package com.csdev.ekrutes.industriui.registertalent;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.material.button.MaterialButton;
import com.karumi.dexter.R;
import java.util.HashMap;
import o0.a.a.d.q.b;
import o0.a.a.e.h.f;
import p0.a.a.a.u0.m.o1.c;
import p0.g;
import p0.h;
import p0.z.c.j;
import p0.z.c.u;
import u0.o.y;

public final class RegisterTalentActivity extends f {
    public static final /* synthetic */ int x = 0;
    public final g u = o0.k.a.a.X1(h.NONE, new a(this, null, null));
    public boolean v;
    public HashMap w;

    public static final class a extends j implements p0.z.b.a<RegisterTalentViewModel> {
        public final /* synthetic */ y g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(y yVar, c1.a.c.n.a aVar, p0.z.b.a aVar2) {
            super(0);
            this.g = yVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public RegisterTalentViewModel invoke() {
            return c.J(this.g, u.a(RegisterTalentViewModel.class), null, null);
        }
    }

    @Override // androidx.activity.ComponentActivity, u0.l.b.e, u0.h.b.f, u0.b.c.h
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.register_talent_activity);
    }

    @Override // o0.a.a.e.h.f
    public void x() {
        z().e.d(this, new b(this));
        z().d.d(this, new o0.a.a.d.q.c(this));
        ((MaterialButton) y(R.id.btn_buatakun)).setOnClickListener(new q(0, this));
        ((EditText) y(R.id.et_password)).setOnTouchListener(new o0.a.a.d.q.a(this));
        ((CheckBox) y(R.id.cb_privasi)).setOnClickListener(new q(1, this));
        ((TextView) y(R.id.tv_tx_privacy)).setOnClickListener(new q(2, this));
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
