package com.csdev.ekrutes.industriui.editprofiletalent.cv;

import a1.e0;
import a1.y;
import a1.z;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.google.android.material.button.MaterialButton;
import com.karumi.dexter.R;
import java.io.File;
import java.util.HashMap;
import o0.a.a.d.f.s0;
import o0.a.a.d.f.t0;
import o0.a.a.e.h.e;
import o0.a.a.e.h.f;
import p0.a.a.a.u0.m.o1.c;
import p0.g;
import p0.h;
import p0.z.c.i;
import p0.z.c.j;
import p0.z.c.u;
import u0.o.y;
import x0.a.d;

public final class ProfileCvActivity extends f {
    public static final /* synthetic */ int x = 0;
    public final g u = o0.k.a.a.X1(h.NONE, new a(this, null, null));
    public String v = "ekrutes.id";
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
        public final /* synthetic */ ProfileCvActivity f;

        public b(ProfileCvActivity profileCvActivity) {
            this.f = profileCvActivity;
        }

        public final void onClick(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                Toast.makeText(this.f, "Saat ini Versi Android R tidak dapat menggunakan fitur upload cv, untuk alternatif silahkan upload melalu website kami", 1).show();
                return;
            }
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType("*/*");
            intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/msword", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", "application/pdf"});
            this.f.startActivityForResult(Intent.createChooser(intent, "Select a file"), R.styleable.AppCompatTheme_toolbarStyle);
        }
    }

    @Override // u0.l.b.e
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 111 && i2 == -1) {
            File file = new File(o0.a.a.e.a.c(this, intent != null ? intent.getData() : null));
            y.a aVar = a1.y.f;
            z.c b2 = z.c.b("file_cv", file.getName(), new e0.a.C0001a(file, y.a.b("application/pdf")));
            EditProfileTalentViewModel z = z();
            z.m.i(o0.a.a.b.c.a.f);
            x0.a.j.a i3 = z.i();
            o0.a.a.b.d.a aVar2 = z.t;
            String str = z.s;
            if (str != null) {
                d<e> f0 = aVar2.a.a.f0(str, b2);
                if (f0 != null) {
                    o0.a.a.e.f.e(i3, f0, new s0(z), null, new t0(z), 4);
                } else {
                    i.e();
                    throw null;
                }
            } else {
                i.f("token");
                throw null;
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, u0.l.b.e, u0.h.b.f, u0.b.c.h
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.profile_cv_activity);
    }

    @Override // u0.l.b.e
    public void onResume() {
        super.onResume();
        z().l();
    }

    @Override // o0.a.a.e.h.f
    public void x() {
        ((Toolbar) y(R.id.toolbar)).setNavigationOnClickListener(new b0(0, this));
        ((TextView) y(R.id.tv_urlcv)).setOnClickListener(new b0(1, this));
        ((TextView) y(R.id.tv_hapus_cv)).setOnClickListener(new o0.a.a.d.f.v0.a(this));
        z().q.d(this, new o0.a.a.d.f.v0.b(this));
        z().r.d(this, new o0.a.a.d.f.v0.c(this));
        z().m.d(this, new g0(0, this));
        z().n.d(this, new g0(1, this));
        ((MaterialButton) y(R.id.btn_pilih_file)).setOnClickListener(new b(this));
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
