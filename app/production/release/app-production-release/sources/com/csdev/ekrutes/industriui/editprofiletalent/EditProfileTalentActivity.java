package com.csdev.ekrutes.industriui.editprofiletalent;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import java.util.HashMap;
import m0.a.a.e.h.f;

public final class EditProfileTalentActivity extends f {
    public HashMap u;

    @Override // androidx.activity.ComponentActivity, s0.b.c.h, s0.l.b.e, s0.h.b.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131558459);
    }

    @Override // m0.a.a.e.h.f
    public void x() {
        ((TextView) y(2131362566)).setOnClickListener(new m(0, this));
        ((TextView) y(2131362564)).setOnClickListener(new m(1, this));
        ((TextView) y(2131362534)).setOnClickListener(new m(2, this));
        ((TextView) y(2131362481)).setOnClickListener(new m(3, this));
        ((TextView) y(2131362496)).setOnClickListener(new m(4, this));
        ((TextView) y(2131362521)).setOnClickListener(new m(5, this));
        ((TextView) y(2131362490)).setOnClickListener(new m(6, this));
        ((Toolbar) y(2131362466)).setNavigationOnClickListener(new m(7, this));
    }

    public View y(int i) {
        if (this.u == null) {
            this.u = new HashMap();
        }
        View view = (View) this.u.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.u.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }
}
