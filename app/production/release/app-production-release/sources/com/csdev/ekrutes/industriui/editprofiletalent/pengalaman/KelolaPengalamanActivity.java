package com.csdev.ekrutes.industriui.editprofiletalent.pengalaman;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.csdev.ekrutes.data.model.Pengalaman;
import com.csdev.ekrutes.data.model.Perusahaan;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.google.android.material.button.MaterialButton;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import java.util.ArrayList;
import java.util.HashMap;
import m0.a.a.d.e.a1.b;
import m0.a.a.d.e.a1.d;
import m0.a.a.d.e.a1.e;
import m0.a.a.d.e.c0;
import m0.a.a.d.e.d0;
import m0.a.a.e.h.f;
import n0.a.a.a.u0.m.o1.c;
import n0.g;
import n0.h;
import n0.q;
import n0.z.c.i;
import n0.z.c.j;
import n0.z.c.u;
import s0.o.y;

public final class KelolaPengalamanActivity extends f {
    public static final /* synthetic */ int G = 0;
    public int A;
    public String B = BuildConfig.FLAVOR;
    public ArrayList<Perusahaan> C = new ArrayList<>();
    public boolean D;
    public Pengalaman E;
    public HashMap F;
    public final g u = m0.k.a.a.X1(h.NONE, new a(this, null, null));
    public final int v = R.styleable.AppCompatTheme_textAppearanceListItemSecondary;
    public final int w = R.styleable.AppCompatTheme_textAppearanceListItemSmall;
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

    @Override // s0.l.b.e
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            Integer num = null;
            if (i == this.v) {
                Integer valueOf = intent != null ? Integer.valueOf(intent.getIntExtra("id", 0)) : null;
                if (valueOf != null) {
                    this.x = valueOf.intValue();
                    ((EditText) y(2131362100)).setText(intent.getStringExtra("text"));
                    if (this.x != 0) {
                        TextView textView = (TextView) y(2131362143);
                        i.b(textView, "header10");
                        textView.setVisibility(8);
                        EditText editText = (EditText) y(2131362101);
                        i.b(editText, "et_posisi_lainnya");
                        editText.setVisibility(8);
                    } else {
                        TextView textView2 = (TextView) y(2131362143);
                        i.b(textView2, "header10");
                        textView2.setVisibility(0);
                        ((EditText) y(2131362101)).setText(BuildConfig.FLAVOR);
                        EditText editText2 = (EditText) y(2131362101);
                        i.b(editText2, "et_posisi_lainnya");
                        editText2.setVisibility(0);
                    }
                } else {
                    throw new q("null cannot be cast to non-null type kotlin.Int");
                }
            }
            if (i == this.w) {
                if (intent != null) {
                    num = Integer.valueOf(intent.getIntExtra("id", 0));
                }
                if (num != null) {
                    this.y = num.intValue();
                    ((EditText) y(2131362105)).setText(intent.getStringExtra("text"));
                    return;
                }
                throw new q("null cannot be cast to non-null type kotlin.Int");
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, s0.b.c.h, s0.l.b.e, s0.h.b.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131558486);
    }

    @Override // m0.a.a.e.h.f
    public void x() {
        boolean z2 = false;
        this.D = getIntent().getBooleanExtra("is_update", false);
        z().l.d(this, new m0.a.a.d.e.a1.c(this));
        z().q.d(this, new d(this));
        z().o.d(this, new e(this));
        EditProfileTalentViewModel z3 = z();
        z3.m.i(m0.a.a.b.c.a.f);
        v0.a.j.a i = z3.i();
        m0.a.a.b.d.a aVar = z3.t;
        String str = z3.s;
        String str2 = null;
        if (str != null) {
            m0.a.a.e.f.e(i, aVar.a.a.z(str, BuildConfig.FLAVOR), new c0(z3), null, new d0(z3), 4);
            ((CheckBox) y(2131361926)).setOnCheckedChangeListener(new m0.a.a.d.e.a1.a(this));
            ((Toolbar) y(2131362466)).setNavigationOnClickListener(new j(0, this));
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) y(2131362095);
            i.b(autoCompleteTextView, "et_nama_perusahaan");
            autoCompleteTextView.setOnItemClickListener(new b(this));
            ((EditText) y(2131362109)).setOnClickListener(new j(1, this));
            ((EditText) y(2131362107)).setOnClickListener(new j(2, this));
            ((EditText) y(2131362100)).setOnClickListener(new j(3, this));
            ((EditText) y(2131362105)).setOnClickListener(new j(4, this));
            ((MaterialButton) y(2131361894)).setOnClickListener(new j(5, this));
            if (this.D) {
                Pengalaman pengalaman = (Pengalaman) getIntent().getParcelableExtra("pengalaman");
                this.E = pengalaman;
                if (pengalaman != null) {
                    AutoCompleteTextView autoCompleteTextView2 = (AutoCompleteTextView) y(2131362095);
                    Pengalaman pengalaman2 = this.E;
                    autoCompleteTextView2.setText(pengalaman2 != null ? pengalaman2.getNamaPerusahaan() : null);
                    EditText editText = (EditText) y(2131362100);
                    Pengalaman pengalaman3 = this.E;
                    editText.setText(pengalaman3 != null ? pengalaman3.getPosisiKerja() : null);
                    EditText editText2 = (EditText) y(2131362105);
                    Pengalaman pengalaman4 = this.E;
                    editText2.setText(pengalaman4 != null ? pengalaman4.getJabatanStruktural() : null);
                    EditText editText3 = (EditText) y(2131362081);
                    Pengalaman pengalaman5 = this.E;
                    editText3.setText(pengalaman5 != null ? pengalaman5.getNominal() : null);
                    EditText editText4 = (EditText) y(2131362077);
                    Pengalaman pengalaman6 = this.E;
                    editText4.setText(pengalaman6 != null ? pengalaman6.getDeskripsi() : null);
                    EditText editText5 = (EditText) y(2131362109);
                    Pengalaman pengalaman7 = this.E;
                    editText5.setText(pengalaman7 != null ? pengalaman7.getMulaiBekerja() : null);
                    Pengalaman pengalaman8 = this.E;
                    Integer idPosisi = pengalaman8 != null ? pengalaman8.getIdPosisi() : null;
                    if (idPosisi != null) {
                        this.x = idPosisi.intValue();
                        Pengalaman pengalaman9 = this.E;
                        Integer idPerusahaan = pengalaman9 != null ? pengalaman9.getIdPerusahaan() : null;
                        if (idPerusahaan != null) {
                            this.A = idPerusahaan.intValue();
                            Pengalaman pengalaman10 = this.E;
                            String namaPerusahaan = pengalaman10 != null ? pengalaman10.getNamaPerusahaan() : null;
                            if (namaPerusahaan != null) {
                                this.B = namaPerusahaan;
                                Pengalaman pengalaman11 = this.E;
                                Integer idUserPengalaman = pengalaman11 != null ? pengalaman11.getIdUserPengalaman() : null;
                                if (idUserPengalaman != null) {
                                    this.z = idUserPengalaman.intValue();
                                    if (this.x != 0) {
                                        TextView textView = (TextView) y(2131362143);
                                        i.b(textView, "header10");
                                        textView.setVisibility(8);
                                        EditText editText6 = (EditText) y(2131362101);
                                        i.b(editText6, "et_posisi_lainnya");
                                        editText6.setVisibility(8);
                                    } else {
                                        TextView textView2 = (TextView) y(2131362143);
                                        i.b(textView2, "header10");
                                        textView2.setVisibility(0);
                                        EditText editText7 = (EditText) y(2131362101);
                                        i.b(editText7, "et_posisi_lainnya");
                                        editText7.setVisibility(0);
                                        EditText editText8 = (EditText) y(2131362101);
                                        Pengalaman pengalaman12 = this.E;
                                        editText8.setText(pengalaman12 != null ? pengalaman12.getCustomJabatan() : null);
                                    }
                                    CheckBox checkBox = (CheckBox) y(2131361926);
                                    i.b(checkBox, "cb_pengalaman");
                                    Pengalaman pengalaman13 = this.E;
                                    Integer statusKerja = pengalaman13 != null ? pengalaman13.getStatusKerja() : null;
                                    if (statusKerja != null && statusKerja.intValue() == 0) {
                                        z2 = true;
                                    }
                                    checkBox.setChecked(z2);
                                    Pengalaman pengalaman14 = this.E;
                                    if ((pengalaman14 != null ? pengalaman14.getAkhirBekerja() : null) != null) {
                                        EditText editText9 = (EditText) y(2131362107);
                                        Pengalaman pengalaman15 = this.E;
                                        if (pengalaman15 != null) {
                                            str2 = pengalaman15.getAkhirBekerja();
                                        }
                                        editText9.setText(str2);
                                        return;
                                    }
                                    return;
                                }
                                throw new q("null cannot be cast to non-null type kotlin.Int");
                            }
                            throw new q("null cannot be cast to non-null type kotlin.String");
                        }
                        throw new q("null cannot be cast to non-null type kotlin.Int");
                    }
                    throw new q("null cannot be cast to non-null type kotlin.Int");
                }
                return;
            }
            return;
        }
        i.f("token");
        throw null;
    }

    public View y(int i) {
        if (this.F == null) {
            this.F = new HashMap();
        }
        View view = (View) this.F.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.F.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final EditProfileTalentViewModel z() {
        return (EditProfileTalentViewModel) this.u.getValue();
    }
}
