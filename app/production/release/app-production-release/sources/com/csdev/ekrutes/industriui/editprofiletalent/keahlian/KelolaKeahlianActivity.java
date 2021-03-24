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
import java.util.HashMap;
import m0.a.a.d.e.y0.b;
import m0.a.a.d.e.y0.d;
import m0.a.a.e.h.f;
import n0.a.a.a.u0.m.o1.c;
import n0.g;
import n0.h;
import n0.q;
import n0.z.c.i;
import n0.z.c.j;
import n0.z.c.u;
import s0.o.y;

public final class KelolaKeahlianActivity extends f {
    public KeahlianUser A;
    public HashMap B;
    public final g u = m0.k.a.a.X1(h.NONE, new a(this, null, null));
    public int v = 301;
    public int w;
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
        if (i2 == -1 && i == this.v) {
            Integer valueOf = intent != null ? Integer.valueOf(intent.getIntExtra("id", 0)) : null;
            if (valueOf != null) {
                this.w = valueOf.intValue();
                ((EditText) y(2131362087)).setText(intent.getStringExtra("text"));
                return;
            }
            throw new q("null cannot be cast to non-null type kotlin.Int");
        }
    }

    @Override // androidx.activity.ComponentActivity, s0.b.c.h, s0.l.b.e, s0.h.b.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131558483);
    }

    @Override // m0.a.a.e.h.f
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
                        EditText editText = (EditText) y(2131362087);
                        KeahlianUser keahlianUser3 = this.A;
                        editText.setText(keahlianUser3 != null ? keahlianUser3.getNamaKeahlian() : null);
                        TextView textView = (TextView) y(2131362542);
                        i.b(textView, "tv_level");
                        KeahlianUser keahlianUser4 = this.A;
                        textView.setText(String.valueOf(keahlianUser4 != null ? keahlianUser4.getScoreKeahlian() : null));
                        KeahlianUser keahlianUser5 = this.A;
                        Integer scoreKeahlian = keahlianUser5 != null ? keahlianUser5.getScoreKeahlian() : null;
                        if (scoreKeahlian != null) {
                            this.y = scoreKeahlian.intValue();
                            SeekBar seekBar = (SeekBar) y(2131362369);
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
        z().q.d(this, new m0.a.a.d.e.y0.c(this));
        z().m.d(this, new d(this));
        ((SeekBar) y(2131362369)).setOnSeekBarChangeListener(new b(this));
        ((Toolbar) y(2131362466)).setNavigationOnClickListener(new p(0, this));
        ((MaterialButton) y(2131361894)).setOnClickListener(new p(1, this));
        ((EditText) y(2131362087)).setOnClickListener(new p(2, this));
        if (this.z) {
            MaterialButton materialButton = (MaterialButton) y(2131361894);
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
