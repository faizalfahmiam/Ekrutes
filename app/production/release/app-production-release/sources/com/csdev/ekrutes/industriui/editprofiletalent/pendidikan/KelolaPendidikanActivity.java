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
import m0.a.a.d.e.z0.b;
import m0.a.a.e.h.f;
import n0.a.a.a.u0.m.o1.c;
import n0.g;
import n0.h;
import n0.q;
import n0.z.c.i;
import n0.z.c.j;
import n0.z.c.u;
import s0.o.y;

public final class KelolaPendidikanActivity extends f {
    public static final /* synthetic */ int C = 0;
    public Pendidikan A;
    public HashMap B;
    public final g u = m0.k.a.a.X1(h.NONE, new a(this, null, null));
    public final int v = 100;
    public final int w = R.styleable.AppCompatTheme_textAppearanceListItem;
    public int x;
    public int y;
    public boolean z;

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
            if (i == this.w) {
                Integer valueOf = intent != null ? Integer.valueOf(intent.getIntExtra("id", 0)) : null;
                if (valueOf != null) {
                    this.x = valueOf.intValue();
                    ((EditText) y(2131362102)).setText(intent.getStringExtra("text"));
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
                    ((EditText) y(2131362086)).setText(stringExtra);
                    int i3 = this.y;
                    if (i3 == 1 || i3 == 2 || i3 == 3) {
                        TextView textView = (TextView) y(2131362145);
                        i.b(textView, "header3");
                        textView.setVisibility(8);
                        EditText editText = (EditText) y(2131362102);
                        i.b(editText, "et_program_studi");
                        editText.setVisibility(8);
                        TextView textView2 = (TextView) y(2131362147);
                        i.b(textView2, "header5");
                        textView2.setVisibility(8);
                        EditText editText2 = (EditText) y(2131362084);
                        i.b(editText2, "et_ipk");
                        editText2.setVisibility(8);
                        return;
                    }
                    TextView textView3 = (TextView) y(2131362145);
                    i.b(textView3, "header3");
                    textView3.setVisibility(0);
                    EditText editText3 = (EditText) y(2131362102);
                    i.b(editText3, "et_program_studi");
                    editText3.setVisibility(0);
                    TextView textView4 = (TextView) y(2131362147);
                    i.b(textView4, "header5");
                    textView4.setVisibility(0);
                    EditText editText4 = (EditText) y(2131362084);
                    i.b(editText4, "et_ipk");
                    editText4.setVisibility(0);
                    return;
                }
                i.e();
                throw null;
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, s0.b.c.h, s0.l.b.e, s0.h.b.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131558485);
    }

    @Override // m0.a.a.e.h.f
    public void x() {
        String str;
        EditText editText;
        JenjangPendidikanProfile jenjangPendidikan;
        JenjangPendidikanProfile jenjangPendidikan2;
        this.z = getIntent().getBooleanExtra("is_update", false);
        z().q.d(this, new m0.a.a.d.e.z0.a(this));
        z().m.d(this, new b(this));
        ((Toolbar) y(2131362466)).setNavigationOnClickListener(new w(0, this));
        ((EditText) y(2131362086)).setOnClickListener(new w(1, this));
        ((EditText) y(2131362102)).setOnClickListener(new w(2, this));
        ((EditText) y(2131362089)).setOnClickListener(new w(3, this));
        ((MaterialButton) y(2131361916)).setOnClickListener(new w(4, this));
        if (this.z) {
            MaterialButton materialButton = (MaterialButton) y(2131361916);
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
                    EditText editText2 = (EditText) y(2131362094);
                    Pendidikan pendidikan2 = this.A;
                    editText2.setText(pendidikan2 != null ? pendidikan2.getNamaInstitusi() : null);
                    Pendidikan pendidikan3 = this.A;
                    if ((pendidikan3 != null ? pendidikan3.getNamaProgramstudi() : null) == null) {
                        editText = (EditText) y(2131362102);
                        str = " ";
                    } else {
                        editText = (EditText) y(2131362102);
                        Pendidikan pendidikan4 = this.A;
                        str = pendidikan4 != null ? pendidikan4.getNamaProgramstudi() : null;
                    }
                    editText.setText(str);
                    EditText editText3 = (EditText) y(2131362089);
                    Pendidikan pendidikan5 = this.A;
                    editText3.setText(pendidikan5 != null ? pendidikan5.getTahunKelulusan() : null);
                    Pendidikan pendidikan6 = this.A;
                    String label = (pendidikan6 == null || (jenjangPendidikan2 = pendidikan6.getJenjangPendidikan()) == null) ? null : jenjangPendidikan2.getLabel();
                    Pendidikan pendidikan7 = this.A;
                    String value = (pendidikan7 == null || (jenjangPendidikan = pendidikan7.getJenjangPendidikan()) == null) ? null : jenjangPendidikan.getValue();
                    ((EditText) y(2131362086)).setText(label);
                    if (!(!i.a(value, "1")) || !(!i.a(value, "2")) || !(!i.a(label, "3"))) {
                        TextView textView = (TextView) y(2131362145);
                        i.b(textView, "header3");
                        textView.setVisibility(8);
                        EditText editText4 = (EditText) y(2131362102);
                        i.b(editText4, "et_program_studi");
                        editText4.setVisibility(8);
                        TextView textView2 = (TextView) y(2131362147);
                        i.b(textView2, "header5");
                        textView2.setVisibility(8);
                        EditText editText5 = (EditText) y(2131362084);
                        i.b(editText5, "et_ipk");
                        editText5.setVisibility(8);
                        return;
                    }
                    TextView textView3 = (TextView) y(2131362145);
                    i.b(textView3, "header3");
                    textView3.setVisibility(0);
                    EditText editText6 = (EditText) y(2131362102);
                    i.b(editText6, "et_program_studi");
                    editText6.setVisibility(0);
                    TextView textView4 = (TextView) y(2131362147);
                    i.b(textView4, "header5");
                    textView4.setVisibility(0);
                    EditText editText7 = (EditText) y(2131362084);
                    i.b(editText7, "et_ipk");
                    editText7.setVisibility(0);
                    Pendidikan pendidikan8 = this.A;
                    if ((pendidikan8 != null ? pendidikan8.getIpkDiperoleh() : null) != null) {
                        EditText editText8 = (EditText) y(2131362084);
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
