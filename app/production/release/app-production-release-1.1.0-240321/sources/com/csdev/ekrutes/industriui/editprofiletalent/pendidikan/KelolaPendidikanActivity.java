package com.csdev.ekrutes.industriui.editprofiletalent.pendidikan;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.csdev.ekrutes.data.model.JenjangPendidikanProfile;
import com.csdev.ekrutes.data.model.Pendidikan;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.google.android.material.button.MaterialButton;
import com.karumi.dexter.R;
import java.util.HashMap;
import o0.a.a.d.f.z0.b;
import o0.a.a.e.h.f;
import p0.a.a.a.u0.m.o1.c;
import p0.g;
import p0.h;
import p0.q;
import p0.z.c.i;
import p0.z.c.j;
import p0.z.c.u;
import u0.o.y;

public final class KelolaPendidikanActivity extends f {
    public static final /* synthetic */ int C = 0;
    public Pendidikan A;
    public HashMap B;
    public final g u = o0.k.a.a.X1(h.NONE, new a(this, null, null));
    public final int v = 100;
    public final int w = R.styleable.AppCompatTheme_textAppearanceListItem;
    public int x;
    public int y;
    public boolean z;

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

    @Override // u0.l.b.e
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == this.w) {
                Integer valueOf = intent != null ? Integer.valueOf(intent.getIntExtra("id", 0)) : null;
                if (valueOf != null) {
                    this.x = valueOf.intValue();
                    ((EditText) y(R.id.et_program_studi)).setText(intent.getStringExtra("text"));
                } else {
                    throw new q("null cannot be cast to non-null type kotlin.Int");
                }
            }
            if (i == this.v) {
                String stringExtra = intent != null ? intent.getStringExtra("text") : null;
                String stringExtra2 = intent != null ? intent.getStringExtra("id") : null;
                if (stringExtra2 != null) {
                    i.b(stringExtra2, "data?.getStringExtra(\"id\")!!");
                    this.y = Integer.parseInt(stringExtra2);
                    ((EditText) y(R.id.et_jenjang_pendidikan)).setText(stringExtra);
                    int i3 = this.y;
                    if (i3 == 1 || i3 == 2 || i3 == 3) {
                        TextView textView = (TextView) y(R.id.header3);
                        i.b(textView, "header3");
                        textView.setVisibility(8);
                        EditText editText = (EditText) y(R.id.et_program_studi);
                        i.b(editText, "et_program_studi");
                        editText.setVisibility(8);
                        TextView textView2 = (TextView) y(R.id.header5);
                        i.b(textView2, "header5");
                        textView2.setVisibility(8);
                        EditText editText2 = (EditText) y(R.id.et_ipk);
                        i.b(editText2, "et_ipk");
                        editText2.setVisibility(8);
                        return;
                    }
                    TextView textView3 = (TextView) y(R.id.header3);
                    i.b(textView3, "header3");
                    textView3.setVisibility(0);
                    EditText editText3 = (EditText) y(R.id.et_program_studi);
                    i.b(editText3, "et_program_studi");
                    editText3.setVisibility(0);
                    TextView textView4 = (TextView) y(R.id.header5);
                    i.b(textView4, "header5");
                    textView4.setVisibility(0);
                    EditText editText4 = (EditText) y(R.id.et_ipk);
                    i.b(editText4, "et_ipk");
                    editText4.setVisibility(0);
                    return;
                }
                i.e();
                throw null;
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, u0.l.b.e, u0.h.b.f, u0.b.c.h
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.kelola_pendidikan_activity);
    }

    @Override // o0.a.a.e.h.f
    public void x() {
        String str;
        EditText editText;
        JenjangPendidikanProfile jenjangPendidikan;
        JenjangPendidikanProfile jenjangPendidikan2;
        this.z = getIntent().getBooleanExtra("is_update", false);
        z().q.d(this, new o0.a.a.d.f.z0.a(this));
        z().m.d(this, new b(this));
        ((Toolbar) y(R.id.toolbar)).setNavigationOnClickListener(new w(0, this));
        ((EditText) y(R.id.et_jenjang_pendidikan)).setOnClickListener(new w(1, this));
        ((EditText) y(R.id.et_program_studi)).setOnClickListener(new w(2, this));
        ((EditText) y(R.id.et_kelulusan)).setOnClickListener(new w(3, this));
        ((MaterialButton) y(R.id.btn_tambahkan)).setOnClickListener(new w(4, this));
        if (this.z) {
            MaterialButton materialButton = (MaterialButton) y(R.id.btn_tambahkan);
            i.b(materialButton, "btn_tambahkan");
            materialButton.setText("Perbaharui");
        }
        if (this.z) {
            Pendidikan pendidikan = (Pendidikan) getIntent().getParcelableExtra("pendidikan");
            this.A = pendidikan;
            if (pendidikan != null) {
                String str2 = null;
                String idProgramStudiRef = pendidikan.getIdProgramStudiRef();
                Integer valueOf = idProgramStudiRef != null ? Integer.valueOf(Integer.parseInt(idProgramStudiRef)) : null;
                if (valueOf != null) {
                    this.x = valueOf.intValue();
                    EditText editText2 = (EditText) y(R.id.et_nama_instansi);
                    Pendidikan pendidikan2 = this.A;
                    editText2.setText(pendidikan2 != null ? pendidikan2.getNamaInstitusi() : null);
                    Pendidikan pendidikan3 = this.A;
                    if ((pendidikan3 != null ? pendidikan3.getNamaProgramstudi() : null) == null) {
                        editText = (EditText) y(R.id.et_program_studi);
                        str = " ";
                    } else {
                        editText = (EditText) y(R.id.et_program_studi);
                        Pendidikan pendidikan4 = this.A;
                        str = pendidikan4 != null ? pendidikan4.getNamaProgramstudi() : null;
                    }
                    editText.setText(str);
                    EditText editText3 = (EditText) y(R.id.et_kelulusan);
                    Pendidikan pendidikan5 = this.A;
                    editText3.setText(pendidikan5 != null ? pendidikan5.getTahunKelulusan() : null);
                    Pendidikan pendidikan6 = this.A;
                    String label = (pendidikan6 == null || (jenjangPendidikan2 = pendidikan6.getJenjangPendidikan()) == null) ? null : jenjangPendidikan2.getLabel();
                    Pendidikan pendidikan7 = this.A;
                    String value = (pendidikan7 == null || (jenjangPendidikan = pendidikan7.getJenjangPendidikan()) == null) ? null : jenjangPendidikan.getValue();
                    ((EditText) y(R.id.et_jenjang_pendidikan)).setText(label);
                    if (!(!i.a(value, "1")) || !(!i.a(value, "2")) || !(!i.a(label, "3"))) {
                        TextView textView = (TextView) y(R.id.header3);
                        i.b(textView, "header3");
                        textView.setVisibility(8);
                        EditText editText4 = (EditText) y(R.id.et_program_studi);
                        i.b(editText4, "et_program_studi");
                        editText4.setVisibility(8);
                        TextView textView2 = (TextView) y(R.id.header5);
                        i.b(textView2, "header5");
                        textView2.setVisibility(8);
                        EditText editText5 = (EditText) y(R.id.et_ipk);
                        i.b(editText5, "et_ipk");
                        editText5.setVisibility(8);
                        return;
                    }
                    TextView textView3 = (TextView) y(R.id.header3);
                    i.b(textView3, "header3");
                    textView3.setVisibility(0);
                    EditText editText6 = (EditText) y(R.id.et_program_studi);
                    i.b(editText6, "et_program_studi");
                    editText6.setVisibility(0);
                    TextView textView4 = (TextView) y(R.id.header5);
                    i.b(textView4, "header5");
                    textView4.setVisibility(0);
                    EditText editText7 = (EditText) y(R.id.et_ipk);
                    i.b(editText7, "et_ipk");
                    editText7.setVisibility(0);
                    Pendidikan pendidikan8 = this.A;
                    if ((pendidikan8 != null ? pendidikan8.getIpkDiperoleh() : null) != null) {
                        EditText editText8 = (EditText) y(R.id.et_ipk);
                        Pendidikan pendidikan9 = this.A;
                        if (pendidikan9 != null) {
                            str2 = pendidikan9.getIpkDiperoleh();
                        }
                        editText8.setText(str2);
                        return;
                    }
                    return;
                }
                throw new q("null cannot be cast to non-null type kotlin.Int");
            }
        }
    }

    public View y(int i) {
        if (this.B == null) {
            this.B = new HashMap();
        }
        View view = (View) this.B.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.B.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final EditProfileTalentViewModel z() {
        return (EditProfileTalentViewModel) this.u.getValue();
    }
}
