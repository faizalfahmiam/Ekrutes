package com.csdev.ekrutes.industriui.editprofiletalent.cv;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.google.android.material.button.MaterialButton;
import com.karumi.dexter.R;
import java.io.File;
import java.util.HashMap;
import m0.a.a.d.e.s0;
import m0.a.a.d.e.t0;
import m0.a.a.e.h.e;
import m0.a.a.e.h.f;
import n0.a.a.a.u0.m.o1.c;
import n0.g;
import n0.h;
import n0.q;
import n0.z.c.i;
import n0.z.c.j;
import n0.z.c.u;
import s0.o.y;
import v0.a.d;
import y0.e0;
import y0.y;
import y0.z;

public final class ProfileCvActivity extends f {
    public static final /* synthetic */ int x = 0;
    public final g u = m0.k.a.a.X1(h.NONE, new a(this, null, null));
    public String v = "ekrutes.id";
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
        public final /* synthetic */ ProfileCvActivity f;

        public b(ProfileCvActivity profileCvActivity) {
            this.f = profileCvActivity;
        }

        public final void onClick(View view) {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType("*/*");
            intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/msword", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", "application/pdf"});
            this.f.startActivityForResult(Intent.createChooser(intent, "Select a file"), R.styleable.AppCompatTheme_toolbarStyle);
        }
    }

    @Override // s0.l.b.e
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 111 && i2 == -1) {
            String c = m0.a.a.e.a.c(this, intent != null ? intent.getData() : null);
            if (c != null) {
                File file = new File(c);
                y.a aVar = y0.y.f;
                z.c b2 = z.c.b("file_cv", file.getName(), new e0.a.C0254a(file, y.a.b("application/pdf")));
                EditProfileTalentViewModel z = z();
                z.m.i(m0.a.a.b.c.a.f);
                v0.a.j.a i3 = z.i();
                m0.a.a.b.d.a aVar2 = z.t;
                String str = z.s;
                if (str != null) {
                    d<e> c0 = aVar2.a.a.c0(str, b2);
                    if (c0 != null) {
                        m0.a.a.e.f.e(i3, c0, new s0(z), null, new t0(z), 4);
                    } else {
                        i.e();
                        throw null;
                    }
                } else {
                    i.f("token");
                    throw null;
                }
            } else {
                throw new q("null cannot be cast to non-null type kotlin.String");
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, s0.b.c.h, s0.l.b.e, s0.h.b.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131558547);
    }

    @Override // s0.l.b.e
    public void onResume() {
        super.onResume();
        z().l();
    }

    @Override // m0.a.a.e.h.f
    public void x() {
        ((Toolbar) y(2131362466)).setNavigationOnClickListener(new b0(0, this));
        ((TextView) y(2131362605)).setOnClickListener(new b0(1, this));
        ((TextView) y(2131362502)).setOnClickListener(new m0.a.a.d.e.v0.a(this));
        z().q.d(this, new m0.a.a.d.e.v0.b(this));
        z().r.d(this, new m0.a.a.d.e.v0.c(this));
        z().m.d(this, new g0(0, this));
        z().n.d(this, new g0(1, this));
        ((MaterialButton) y(2131361912)).setOnClickListener(new b(this));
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
