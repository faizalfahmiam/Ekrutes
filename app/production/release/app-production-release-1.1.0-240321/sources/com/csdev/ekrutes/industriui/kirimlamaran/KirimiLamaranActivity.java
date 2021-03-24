package com.csdev.ekrutes.industriui.kirimlamaran;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import com.csdev.ekrutes.data.model.infoLamaranUser;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentActivity;
import com.google.android.material.button.MaterialButton;
import com.karumi.dexter.R;
import java.util.HashMap;
import java.util.Objects;
import o0.a.a.d.i.c;
import o0.a.a.d.i.d;
import o0.a.a.d.i.e;
import o0.a.a.e.h.f;
import p0.g;
import p0.h;
import p0.q;
import p0.z.c.i;
import p0.z.c.j;
import p0.z.c.u;
import u0.o.y;

public final class KirimiLamaranActivity extends f {
    public final g u = o0.k.a.a.X1(h.NONE, new b(this, null, null));
    public int v;
    public infoLamaranUser w;
    public HashMap x;

    /* compiled from: java-style lambda group */
    public static final class a implements View.OnClickListener {
        public final /* synthetic */ int f;
        public final /* synthetic */ Object g;

        public a(int i, Object obj) {
            this.f = i;
            this.g = obj;
        }

        public final void onClick(View view) {
            Boolean bool;
            int i = this.f;
            boolean z = true;
            if (i == 0) {
                KirimiLamaranActivity kirimiLamaranActivity = (KirimiLamaranActivity) this.g;
                infoLamaranUser infolamaranuser = kirimiLamaranActivity.w;
                if (infolamaranuser != null) {
                    String pendidikan = infolamaranuser.getPendidikan();
                    if (pendidikan != null) {
                        bool = Boolean.valueOf(pendidikan.length() == 0);
                    } else {
                        bool = null;
                    }
                    if (bool != null) {
                        if (!bool.booleanValue()) {
                            infoLamaranUser infolamaranuser2 = kirimiLamaranActivity.w;
                            if (infolamaranuser2 != null) {
                                String pengalaman = infolamaranuser2.getPengalaman();
                                if (!(pengalaman == null || pengalaman.length() == 0)) {
                                    infoLamaranUser infolamaranuser3 = kirimiLamaranActivity.w;
                                    if (infolamaranuser3 != null) {
                                        String gaji = infolamaranuser3.getGaji();
                                        if (!(gaji == null || gaji.length() == 0)) {
                                            z = false;
                                        }
                                        if (!z) {
                                            EditText editText = (EditText) kirimiLamaranActivity.y(R.id.et_deskripsi);
                                            i.b(editText, "et_deskripsi");
                                            String obj = editText.getText().toString();
                                            KirimLamaranViewModel z2 = kirimiLamaranActivity.z();
                                            int i2 = kirimiLamaranActivity.v;
                                            Objects.requireNonNull(z2);
                                            if (obj != null) {
                                                String str = "Bearer " + z2.h.c();
                                                z2.f.i(o0.a.a.b.c.a.f);
                                                x0.a.j.a i3 = z2.i();
                                                o0.a.a.b.d.a aVar = z2.h;
                                                if (str != null) {
                                                    o0.a.a.e.f.e(i3, aVar.a.a.d0(str, i2, obj), new c(z2), null, new d(z2), 4);
                                                    return;
                                                } else {
                                                    i.f("token");
                                                    throw null;
                                                }
                                            } else {
                                                i.f("keterangan");
                                                throw null;
                                            }
                                        }
                                    } else {
                                        i.g("infoLamaranUser");
                                        throw null;
                                    }
                                }
                            } else {
                                i.g("infoLamaranUser");
                                throw null;
                            }
                        }
                        Toast.makeText(kirimiLamaranActivity, "Silahkan lengkapi profile terlebih dahulu", 0).show();
                        return;
                    }
                    throw new q("null cannot be cast to non-null type kotlin.Boolean");
                }
                i.g("infoLamaranUser");
                throw null;
            } else if (i == 1) {
                o0.a.a.e.f.g((KirimiLamaranActivity) this.g, EditProfileTalentActivity.class);
            } else {
                throw null;
            }
        }
    }

    public static final class b extends j implements p0.z.b.a<KirimLamaranViewModel> {
        public final /* synthetic */ y g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(y yVar, c1.a.c.n.a aVar, p0.z.b.a aVar2) {
            super(0);
            this.g = yVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public KirimLamaranViewModel invoke() {
            return p0.a.a.a.u0.m.o1.c.J(this.g, u.a(KirimLamaranViewModel.class), null, null);
        }
    }

    @Override // androidx.activity.ComponentActivity, u0.l.b.e, u0.h.b.f, u0.b.c.h
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.kirim_lamaran_activity);
    }

    @Override // o0.a.a.e.h.f
    public void x() {
        View findViewById = findViewById(R.id.toolbar);
        if (findViewById != null) {
            r().x((Toolbar) findViewById);
            u0.b.c.a s = s();
            if (s != null) {
                s.m(true);
            }
            u0.b.c.a s2 = s();
            if (s2 != null) {
                s2.n(true);
            }
            this.v = getIntent().getIntExtra("id_lowongan", 0);
            z().d.d(this, new e(this));
            z().e.d(this, new o0.a.a.d.i.f(this));
            z().g.d(this, o0.a.a.d.i.g.a);
            z().f.d(this, new o0.a.a.d.i.h(this));
            KirimLamaranViewModel z = z();
            Objects.requireNonNull(z);
            String J = o0.b.a.a.a.J(z.h, o0.b.a.a.a.s("Bearer "));
            z.f.i(o0.a.a.b.c.a.f);
            x0.a.j.a i = z.i();
            o0.a.a.b.d.a aVar = z.h;
            if (J != null) {
                o0.a.a.e.f.e(i, aVar.a.a.Z(J), new o0.a.a.d.i.a(z), null, new o0.a.a.d.i.b(z), 4);
                ((MaterialButton) y(R.id.btn_kirimlamaran)).setOnClickListener(new a(0, this));
                ((MaterialButton) y(R.id.btn_edit_profile)).setOnClickListener(new a(1, this));
                return;
            }
            i.f("token");
            throw null;
        }
        throw new q("null cannot be cast to non-null type androidx.appcompat.widget.Toolbar");
    }

    public View y(int i) {
        if (this.x == null) {
            this.x = new HashMap();
        }
        View view = (View) this.x.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.x.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final KirimLamaranViewModel z() {
        return (KirimLamaranViewModel) this.u.getValue();
    }
}
