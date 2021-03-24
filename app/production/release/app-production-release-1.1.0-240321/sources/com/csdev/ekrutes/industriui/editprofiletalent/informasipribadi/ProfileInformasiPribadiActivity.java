package com.csdev.ekrutes.industriui.editprofiletalent.informasipribadi;

import a1.e0;
import a1.y;
import a1.z;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.widget.Toolbar;
import com.csdev.ekrutes.data.model.InformasiPribadi;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.google.android.material.button.MaterialButton;
import com.karumi.dexter.R;
import de.hdodenhof.circleimageview.CircleImageView;
import java.io.File;
import java.util.HashMap;
import java.util.Objects;
import o0.a.a.d.f.g0;
import o0.a.a.d.f.h0;
import o0.a.a.e.h.f;
import o0.d.a.b;
import p0.a.a.a.u0.m.o1.c;
import p0.g;
import p0.h;
import p0.q;
import p0.z.c.i;
import p0.z.c.j;
import p0.z.c.u;
import u0.o.y;

public final class ProfileInformasiPribadiActivity extends f {
    public static final /* synthetic */ int H = 0;
    public final int A = 201;
    public final int B = 202;
    public final int C = 203;
    public final int D = 204;
    public File E;
    public File F;
    public HashMap G;
    public final g u = o0.k.a.a.X1(h.NONE, new a(this, null, null));
    public InformasiPribadi v;
    public int w;
    public int x;
    public int y;
    public int z;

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

    public final void A(File file) {
        EditProfileTalentViewModel z2 = z();
        Objects.requireNonNull(z2);
        y.a aVar = a1.y.f;
        z.c b = z.c.b("url_foto", file.getName(), new e0.a.C0001a(file, y.a.b("image/*")));
        z2.n.i(o0.a.a.b.c.a.f);
        x0.a.j.a i = z2.i();
        o0.a.a.b.d.a aVar2 = z2.t;
        String str = z2.s;
        if (str != null) {
            o0.a.a.e.f.e(i, aVar2.a.a.h(str, b), new g0(z2), null, new h0(z2), 4);
        } else {
            i.f("token");
            throw null;
        }
    }

    @Override // u0.l.b.e
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            int i3 = 0;
            if (i == this.D) {
                Integer valueOf = intent != null ? Integer.valueOf(intent.getIntExtra("id", 0)) : null;
                if (valueOf != null) {
                    this.z = valueOf.intValue();
                    ((EditText) y(R.id.et_jeniskelamin)).setText(intent.getStringExtra("text"));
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
                    ((EditText) y(R.id.et_provinsi)).setText(intent.getStringExtra("text"));
                    EditText editText = (EditText) y(R.id.et_kota);
                    i.b(editText, "et_kota");
                    editText.setText((CharSequence) null);
                    EditText editText2 = (EditText) y(R.id.et_kota);
                    i.b(editText2, "et_kota");
                    editText2.setHint(getResources().getString(R.string.str_kota_kabupaten));
                    EditText editText3 = (EditText) y(R.id.et_kota);
                    i.b(editText3, "et_kota");
                    editText3.setEnabled(true);
                    EditText editText4 = (EditText) y(R.id.et_kecamatan);
                    i.b(editText4, "et_kecamatan");
                    editText4.setText((CharSequence) null);
                    EditText editText5 = (EditText) y(R.id.et_kecamatan);
                    i.b(editText5, "et_kecamatan");
                    editText5.setHint(getResources().getString(R.string.str_kecamatan));
                    EditText editText6 = (EditText) y(R.id.et_kecamatan);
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
                    ((EditText) y(R.id.et_kota)).setText(intent.getStringExtra("text"));
                    EditText editText7 = (EditText) y(R.id.et_kecamatan);
                    i.b(editText7, "et_kecamatan");
                    editText7.setText((CharSequence) null);
                    EditText editText8 = (EditText) y(R.id.et_kecamatan);
                    i.b(editText8, "et_kecamatan");
                    editText8.setHint(getResources().getString(R.string.str_kecamatan));
                    EditText editText9 = (EditText) y(R.id.et_kecamatan);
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
                    ((EditText) y(R.id.et_kecamatan)).setText(intent.getStringExtra("text"));
                } else {
                    throw new q("null cannot be cast to non-null type kotlin.Int");
                }
            }
            if (i == 102) {
                String stringExtra = intent != null ? intent.getStringExtra("extra.file_path") : null;
                File file = stringExtra != null ? new File(stringExtra) : null;
                if (file != null) {
                    this.F = file;
                    o0.d.a.h g = b.g(this);
                    File file2 = this.F;
                    o0.d.a.g<Drawable> l = g.l();
                    l.K = file2;
                    l.N = true;
                    l.B((CircleImageView) y(R.id.civ_foto));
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
                    o0.d.a.h g2 = b.g(this);
                    File file5 = this.E;
                    o0.d.a.g<Drawable> l2 = g2.l();
                    l2.K = file5;
                    l2.N = true;
                    l2.B((CircleImageView) y(R.id.civ_foto));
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

    @Override // androidx.activity.ComponentActivity, u0.l.b.e, u0.h.b.f, u0.b.c.h
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.profile_informasi_pribadi_activity);
    }

    @Override // o0.a.a.e.h.f
    public void x() {
        z().k.d(this, new o0.a.a.d.f.x0.a(this));
        z().q.d(this, new o0.a.a.d.f.x0.b(this));
        z().n.d(this, new o0.a.a.d.f.x0.c(this));
        z().m();
        ((Toolbar) y(R.id.toolbar)).setNavigationOnClickListener(new e0(0, this));
        ((EditText) y(R.id.et_tanggallahir)).setOnClickListener(new e0(1, this));
        ((EditText) y(R.id.et_jeniskelamin)).setOnClickListener(new e0(2, this));
        ((EditText) y(R.id.et_provinsi)).setOnClickListener(new e0(3, this));
        ((EditText) y(R.id.et_kota)).setOnClickListener(new e0(4, this));
        ((EditText) y(R.id.et_kecamatan)).setOnClickListener(new e0(5, this));
        ((CircleImageView) y(R.id.civ_upload_foto)).setOnClickListener(new e0(6, this));
        ((MaterialButton) y(R.id.btn_simpan)).setOnClickListener(new e0(7, this));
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
