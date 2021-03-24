package com.csdev.ekrutes.industriui.editprofiletalent.bahasa;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.csdev.ekrutes.data.model.BahasaUser;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.google.android.material.button.MaterialButton;
import com.karumi.dexter.R;
import java.util.HashMap;
import o0.a.a.d.f.u0.b;
import o0.a.a.d.f.u0.d;
import o0.a.a.d.f.u0.e;
import o0.a.a.e.h.f;
import p0.a.a.a.u0.m.o1.c;
import p0.g;
import p0.h;
import p0.q;
import p0.z.c.i;
import p0.z.c.j;
import p0.z.c.u;
import u0.o.y;

public final class KelolaBahasaActivity extends f {
    public boolean A;
    public BahasaUser B;
    public HashMap C;
    public final g u = o0.k.a.a.X1(h.NONE, new a(this, null, null));
    public int v;
    public int w;
    public int x;
    public int y;
    public int z = 401;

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
        if (i2 == -1 && i == this.z) {
            Integer valueOf = intent != null ? Integer.valueOf(intent.getIntExtra("id", 0)) : null;
            if (valueOf != null) {
                this.v = valueOf.intValue();
                ((EditText) y(R.id.et_bahasa)).setText(intent.getStringExtra("text"));
                return;
            }
            throw new q("null cannot be cast to non-null type kotlin.Int");
        }
    }

    @Override // androidx.activity.ComponentActivity, u0.l.b.e, u0.h.b.f, u0.b.c.h
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.kelola_bahasa_activity);
    }

    @Override // o0.a.a.e.h.f
    public void x() {
        z().q.d(this, new d(this));
        z().m.d(this, new e(this));
        boolean booleanExtra = getIntent().getBooleanExtra("is_update", false);
        this.A = booleanExtra;
        if (booleanExtra) {
            BahasaUser bahasaUser = (BahasaUser) getIntent().getParcelableExtra("bahasa");
            this.B = bahasaUser;
            if (bahasaUser != null) {
                Integer num = null;
                Integer idUserBahasa = bahasaUser.getIdUserBahasa();
                if (idUserBahasa != null) {
                    this.w = idUserBahasa.intValue();
                    BahasaUser bahasaUser2 = this.B;
                    Integer idBahasaRef = bahasaUser2 != null ? bahasaUser2.getIdBahasaRef() : null;
                    if (idBahasaRef != null) {
                        this.v = idBahasaRef.intValue();
                        BahasaUser bahasaUser3 = this.B;
                        Integer scoreLisan = bahasaUser3 != null ? bahasaUser3.getScoreLisan() : null;
                        if (scoreLisan != null) {
                            this.x = scoreLisan.intValue();
                            BahasaUser bahasaUser4 = this.B;
                            Integer scoreTulisan = bahasaUser4 != null ? bahasaUser4.getScoreTulisan() : null;
                            if (scoreTulisan != null) {
                                this.y = scoreTulisan.intValue();
                                EditText editText = (EditText) y(R.id.et_bahasa);
                                BahasaUser bahasaUser5 = this.B;
                                editText.setText(bahasaUser5 != null ? bahasaUser5.getNamaBahasa() : null);
                                EditText editText2 = (EditText) y(R.id.et_bahasa);
                                i.b(editText2, "et_bahasa");
                                editText2.setEnabled(false);
                                SeekBar seekBar = (SeekBar) y(R.id.sb_level_lisan);
                                i.b(seekBar, "sb_level_lisan");
                                BahasaUser bahasaUser6 = this.B;
                                Integer scoreLisan2 = bahasaUser6 != null ? bahasaUser6.getScoreLisan() : null;
                                if (scoreLisan2 != null) {
                                    seekBar.setProgress(scoreLisan2.intValue());
                                    SeekBar seekBar2 = (SeekBar) y(R.id.sb_level_tulisan);
                                    i.b(seekBar2, "sb_level_tulisan");
                                    BahasaUser bahasaUser7 = this.B;
                                    Integer scoreTulisan2 = bahasaUser7 != null ? bahasaUser7.getScoreTulisan() : null;
                                    if (scoreTulisan2 != null) {
                                        seekBar2.setProgress(scoreTulisan2.intValue());
                                        TextView textView = (TextView) y(R.id.tv_level_lisan);
                                        i.b(textView, "tv_level_lisan");
                                        BahasaUser bahasaUser8 = this.B;
                                        textView.setText(String.valueOf(bahasaUser8 != null ? bahasaUser8.getScoreLisan() : null));
                                        TextView textView2 = (TextView) y(R.id.tv_level_tulisan);
                                        i.b(textView2, "tv_level_tulisan");
                                        BahasaUser bahasaUser9 = this.B;
                                        if (bahasaUser9 != null) {
                                            num = bahasaUser9.getScoreTulisan();
                                        }
                                        textView2.setText(String.valueOf(num));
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
                    } else {
                        throw new q("null cannot be cast to non-null type kotlin.Int");
                    }
                } else {
                    throw new q("null cannot be cast to non-null type kotlin.Int");
                }
            }
        }
        ((Toolbar) y(R.id.toolbar)).setNavigationOnClickListener(new y(0, this));
        ((EditText) y(R.id.et_bahasa)).setOnClickListener(new y(1, this));
        ((MaterialButton) y(R.id.btn_berikutnya)).setOnClickListener(new y(2, this));
        if (this.A) {
            MaterialButton materialButton = (MaterialButton) y(R.id.btn_berikutnya);
            i.b(materialButton, "btn_berikutnya");
            materialButton.setText("Perbaharui");
        }
        ((SeekBar) y(R.id.sb_level_lisan)).setOnSeekBarChangeListener(new b(this));
        ((SeekBar) y(R.id.sb_level_tulisan)).setOnSeekBarChangeListener(new o0.a.a.d.f.u0.c(this));
    }

    public View y(int i) {
        if (this.C == null) {
            this.C = new HashMap();
        }
        View view = (View) this.C.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.C.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final EditProfileTalentViewModel z() {
        return (EditProfileTalentViewModel) this.u.getValue();
    }
}
