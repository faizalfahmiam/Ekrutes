package com.csdev.ekrutes.industriui.editprofiletalent;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.karumi.dexter.R;
import java.util.HashMap;
import o0.a.a.e.h.f;

public final class EditProfileTalentActivity extends f {
    public HashMap u;

    @Override // androidx.activity.ComponentActivity, u0.l.b.e, u0.h.b.f, u0.b.c.h
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.edit_profile_talent_activity);
    }

    @Override // o0.a.a.e.h.f
    public void x() {
        ((TextView) y(R.id.tv_pengalaman)).setOnClickListener(new m(0, this));
        ((TextView) y(R.id.tv_pendidikan)).setOnClickListener(new m(1, this));
        ((TextView) y(R.id.tv_keahlian)).setOnClickListener(new m(2, this));
        ((TextView) y(R.id.tv_bahasa)).setOnClickListener(new m(3, this));
        ((TextView) y(R.id.tv_ekspektasi)).setOnClickListener(new m(4, this));
        ((TextView) y(R.id.tv_infopribadi)).setOnClickListener(new m(5, this));
        ((TextView) y(R.id.tv_cv)).setOnClickListener(new m(6, this));
        ((Toolbar) y(R.id.toolbar)).setNavigationOnClickListener(new m(7, this));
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
