package com.csdev.ekrutes.industriui.editprofiletalent.informasipribadi;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.widget.Toolbar;
import com.csdev.ekrutes.data.model.InformasiPribadi;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.google.android.material.button.MaterialButton;
import de.hdodenhof.circleimageview.CircleImageView;
import java.io.File;
import java.util.HashMap;
import java.util.Objects;
import m0.a.a.d.e.g0;
import m0.a.a.d.e.h0;
import m0.a.a.e.h.f;
import m0.d.a.b;
import n0.a.a.a.u0.m.o1.c;
import n0.g;
import n0.h;
import n0.q;
import n0.z.c.i;
import n0.z.c.j;
import n0.z.c.u;
import s0.o.y;
import y0.e0;
import y0.y;
import y0.z;

public final class ProfileInformasiPribadiActivity extends f {
    public static final /* synthetic */ int H = 0;
    public final int A = 201;
    public final int B = 202;
    public final int C = 203;
    public final int D = 204;
    public File E;
    public File F;
    public HashMap G;
    public final g u = m0.k.a.a.X1(h.NONE, new a(this, null, null));
    public InformasiPribadi v;
    public int w;
    public int x;
    public int y;
    public int z;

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

    public final void A(File file) {
        EditProfileTalentViewModel z2 = z();
        Objects.requireNonNull(z2);
        y.a aVar = y0.y.f;
        z.c b = z.c.b("url_foto", file.getName(), new e0.a.C0254a(file, y.a.b("image/*")));
        z2.n.i(m0.a.a.b.c.a.f);
        v0.a.j.a i = z2.i();
        m0.a.a.b.d.a aVar2 = z2.t;
        String str = z2.s;
        if (str != null) {
            m0.a.a.e.f.e(i, aVar2.a.a.h(str, b), new g0(z2), null, new h0(z2), 4);
        } else {
            i.f("token");
            throw null;
        }
    }

    @Override // s0.l.b.e
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            int i3 = 0;
            if (i == this.D) {
                Integer valueOf = intent != null ? Integer.valueOf(intent.getIntExtra("id", 0)) : null;
                if (valueOf != null) {
                    this.z = valueOf.intValue();
                    ((EditText) y(2131362085)).setText(intent.getStringExtra("text"));
                } else {
                    throw new q("null cannot be cast to non-null type kotlin.Int");
                }
            }
            if (i == this.A) {
                Integer valueOf2 = intent != null ? Integer.valueOf(intent.getIntExtra("id", 0)) : null;
                if (valueOf2 != null) {
                    this.w = valueOf2.intValue();
                    this.x = 0;
                    this.y = 0;
                    ((EditText) y(2131362103)).setText(intent.getStringExtra("text"));
                    EditText editText = (EditText) y(2131362091);
                    i.b(editText, "et_kota");
                    editText.setText((CharSequence) null);
                    EditText editText2 = (EditText) y(2131362091);
                    i.b(editText2, "et_kota");
                    editText2.setHint(getResources().getString(2131886274));
                    EditText editText3 = (EditText) y(2131362091);
                    i.b(editText3, "et_kota");
                    editText3.setEnabled(true);
                    EditText editText4 = (EditText) y(2131362088);
                    i.b(editText4, "et_kecamatan");
                    editText4.setText((CharSequence) null);
                    EditText editText5 = (EditText) y(2131362088);
                    i.b(editText5, "et_kecamatan");
                    editText5.setHint(getResources().getString(2131886265));
                    EditText editText6 = (EditText) y(2131362088);
                    i.b(editText6, "et_kecamatan");
                    i3 = 0;
                    editText6.setEnabled(false);
                } else {
                    throw new q("null cannot be cast to non-null type kotlin.Int");
                }
            }
            if (i == this.B) {
                Integer valueOf3 = intent != null ? Integer.valueOf(intent.getIntExtra("id", i3)) : null;
                if (valueOf3 != null) {
                    this.x = valueOf3.intValue();
                    this.y = i3;
                    ((EditText) y(2131362091)).setText(intent.getStringExtra("text"));
                    EditText editText7 = (EditText) y(2131362088);
                    i.b(editText7, "et_kecamatan");
                    editText7.setText((CharSequence) null);
                    EditText editText8 = (EditText) y(2131362088);
                    i.b(editText8, "et_kecamatan");
                    editText8.setHint(getResources().getString(2131886265));
                    EditText editText9 = (EditText) y(2131362088);
                    i.b(editText9, "et_kecamatan");
                    editText9.setEnabled(true);
                } else {
                    throw new q("null cannot be cast to non-null type kotlin.Int");
                }
            }
            if (i == this.C) {
                Integer valueOf4 = intent != null ? Integer.valueOf(intent.getIntExtra("id", 0)) : null;
                if (valueOf4 != null) {
                    this.y = valueOf4.intValue();
                    ((EditText) y(2131362088)).setText(intent.getStringExtra("text"));
                } else {
                    throw new q("null cannot be cast to non-null type kotlin.Int");
                }
            }
            if (i == 102) {
                String stringExtra = intent != null ? intent.getStringExtra("extra.file_path") : null;
                File file = stringExtra != null ? new File(stringExtra) : null;
                if (file != null) {
                    this.F = file;
                    m0.d.a.h f = b.f(this);
                    File file2 = this.F;
                    m0.d.a.g<Drawable> l = f.l();
                    l.K = file2;
                    l.N = true;
                    l.B((CircleImageView) y(2131361943));
                    File file3 = this.F;
                    if (file3 != null) {
                        A(file3);
                    } else {
                        throw new q("null cannot be cast to non-null type java.io.File");
                    }
                } else {
                    i.e();
                    throw null;
                }
            }
            if (i == 103) {
                String stringExtra2 = intent != null ? intent.getStringExtra("extra.file_path") : null;
                File file4 = stringExtra2 != null ? new File(stringExtra2) : null;
                if (file4 != null) {
                    this.E = file4;
                    m0.d.a.h f2 = b.f(this);
                    File file5 = this.E;
                    m0.d.a.g<Drawable> l2 = f2.l();
                    l2.K = file5;
                    l2.N = true;
                    l2.B((CircleImageView) y(2131361943));
                    File file6 = this.E;
                    if (file6 != null) {
                        A(file6);
                        return;
                    }
                    throw new q("null cannot be cast to non-null type java.io.File");
                }
                i.e();
                throw null;
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, s0.b.c.h, s0.l.b.e, s0.h.b.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131558549);
    }

    @Override // m0.a.a.e.h.f
    public void x() {
        z().k.d(this, new m0.a.a.d.e.x0.a(this));
        z().q.d(this, new m0.a.a.d.e.x0.b(this));
        z().n.d(this, new m0.a.a.d.e.x0.c(this));
        z().m();
        ((Toolbar) y(2131362466)).setNavigationOnClickListener(new e0(0, this));
        ((EditText) y(2131362108)).setOnClickListener(new e0(1, this));
        ((EditText) y(2131362085)).setOnClickListener(new e0(2, this));
        ((EditText) y(2131362103)).setOnClickListener(new e0(3, this));
        ((EditText) y(2131362091)).setOnClickListener(new e0(4, this));
        ((EditText) y(2131362088)).setOnClickListener(new e0(5, this));
        ((CircleImageView) y(2131361950)).setOnClickListener(new e0(6, this));
        ((MaterialButton) y(2131361915)).setOnClickListener(new e0(7, this));
    }

    public View y(int i) {
        if (this.G == null) {
            this.G = new HashMap();
        }
        View view = (View) this.G.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.G.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final EditProfileTalentViewModel z() {
        return (EditProfileTalentViewModel) this.u.getValue();
    }
}
