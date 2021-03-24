package com.csdev.ekrutes.industriui.editprofiletalent.keahlian;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.csdev.ekrutes.data.model.KeahlianUser;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.google.android.material.button.MaterialButton;
import com.karumi.dexter.R;
import java.util.HashMap;
import o0.a.a.d.f.y0.b;
import o0.a.a.d.f.y0.d;
import o0.a.a.e.h.f;
import p0.a.a.a.u0.m.o1.c;
import p0.g;
import p0.h;
import p0.q;
import p0.z.c.i;
import p0.z.c.j;
import p0.z.c.u;
import u0.o.y;

public final class KelolaKeahlianActivity extends f {
    public KeahlianUser A;
    public HashMap B;
    public final g u = o0.k.a.a.X1(h.NONE, new a(this, null, null));
    public int v = 301;
    public int w;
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
        if (i2 == -1 && i == this.v) {
            Integer valueOf = intent != null ? Integer.valueOf(intent.getIntExtra("id", 0)) : null;
            if (valueOf != null) {
                this.w = valueOf.intValue();
                ((EditText) y(R.id.et_keahlian)).setText(intent.getStringExtra("text"));
                return;
            }
            throw new q("null cannot be cast to non-null type kotlin.Int");
        }
    }

    @Override // androidx.activity.ComponentActivity, u0.l.b.e, u0.h.b.f, u0.b.c.h
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.kelola_keahlian_activity);
    }

    @Override // o0.a.a.e.h.f
    public void x() {
        boolean booleanExtra = getIntent().getBooleanExtra("is_update", false);
        this.z = booleanExtra;
        if (booleanExtra) {
            KeahlianUser keahlianUser = (KeahlianUser) getIntent().getParcelableExtra("keahlian");
            this.A = keahlianUser;
            if (keahlianUser != null) {
                Integer num = null;
                Integer idUserKeahlian = keahlianUser.getIdUserKeahlian();
                if (idUserKeahlian != null) {
                    this.x = idUserKeahlian.intValue();
                    KeahlianUser keahlianUser2 = this.A;
                    Integer idKeahlianRef = keahlianUser2 != null ? keahlianUser2.getIdKeahlianRef() : null;
                    if (idKeahlianRef != null) {
                        this.w = idKeahlianRef.intValue();
                        EditText editText = (EditText) y(R.id.et_keahlian);
                        KeahlianUser keahlianUser3 = this.A;
                        editText.setText(keahlianUser3 != null ? keahlianUser3.getNamaKeahlian() : null);
                        TextView textView = (TextView) y(R.id.tv_level);
                        i.b(textView, "tv_level");
                        KeahlianUser keahlianUser4 = this.A;
                        textView.setText(String.valueOf(keahlianUser4 != null ? keahlianUser4.getScoreKeahlian() : null));
                        KeahlianUser keahlianUser5 = this.A;
                        Integer scoreKeahlian = keahlianUser5 != null ? keahlianUser5.getScoreKeahlian() : null;
                        if (scoreKeahlian != null) {
                            this.y = scoreKeahlian.intValue();
                            SeekBar seekBar = (SeekBar) y(R.id.sb_level);
                            i.b(seekBar, "sb_level");
                            KeahlianUser keahlianUser6 = this.A;
                            if (keahlianUser6 != null) {
                                num = keahlianUser6.getScoreKeahlian();
                            }
                            if (num != null) {
                                seekBar.setProgress(num.intValue());
                            } else {
                                throw new q("null cannot be cast to non-null type kotlin.Int");
                            }
                        } else {
                            throw new q("null cannot be cast to non-null type kotlin.Int");
                        }
                    } else {
                        throw new q("null cannot be cast to non-null type kotlin.Int");
                    }
                } else {
                    throw new q("null cannot be cast to non-null type kotlin.Int");
                }
            }
        }
        z().q.d(this, new o0.a.a.d.f.y0.c(this));
        z().m.d(this, new d(this));
        ((SeekBar) y(R.id.sb_level)).setOnSeekBarChangeListener(new b(this));
        ((Toolbar) y(R.id.toolbar)).setNavigationOnClickListener(new p(0, this));
        ((MaterialButton) y(R.id.btn_berikutnya)).setOnClickListener(new p(1, this));
        ((EditText) y(R.id.et_keahlian)).setOnClickListener(new p(2, this));
        if (this.z) {
            MaterialButton materialButton = (MaterialButton) y(R.id.btn_berikutnya);
            i.b(materialButton, "btn_berikutnya");
            materialButton.setText("Perbaharui");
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
