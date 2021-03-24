package com.csdev.ekrutes.industriui.detailwawancara;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.karumi.dexter.R;
import java.util.HashMap;
import java.util.Objects;
import o0.a.a.d.e.d;
import o0.a.a.d.e.e;
import o0.a.a.e.h.f;
import p0.a.a.a.u0.m.o1.c;
import p0.g;
import p0.h;
import p0.q;
import p0.z.c.i;
import p0.z.c.j;
import p0.z.c.u;
import u0.o.y;

public final class DetailWawancaraActivity extends f {
    public static final /* synthetic */ int C = 0;
    public String A;
    public HashMap B;
    public final g u = o0.k.a.a.X1(h.NONE, new a(this, null, null));
    public final g v = o0.k.a.a.Y1(b.g);
    public BottomSheetBehavior<?> w;
    public BottomSheetBehavior<?> x;
    public BottomSheetBehavior<?> y;
    public String z;

    public static final class a extends j implements p0.z.b.a<DetailWawancaraViewModel> {
        public final /* synthetic */ y g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(y yVar, c1.a.c.n.a aVar, p0.z.b.a aVar2) {
            super(0);
            this.g = yVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public DetailWawancaraViewModel invoke() {
            return c.J(this.g, u.a(DetailWawancaraViewModel.class), null, null);
        }
    }

    public static final class b extends j implements p0.z.b.a<x0.a.j.a> {
        public static final b g = new b();

        public b() {
            super(0);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public x0.a.j.a invoke() {
            return new x0.a.j.a();
        }
    }

    public static final x0.a.j.a A(DetailWawancaraActivity detailWawancaraActivity) {
        return (x0.a.j.a) detailWawancaraActivity.v.getValue();
    }

    public static final void B(DetailWawancaraActivity detailWawancaraActivity, String str) {
        Objects.requireNonNull(detailWawancaraActivity);
        int hashCode = str.hashCode();
        if (hashCode != -1224870411) {
            boolean z2 = true;
            if (hashCode != 110542139) {
                if (hashCode == 505069002 && str.equals("reschedule")) {
                    String H = o0.b.a.a.a.H((EditText) detailWawancaraActivity.y(R.id.et_deskripsi_reschedule), "et_deskripsi_reschedule");
                    if (H != null) {
                        String obj = p0.d0.g.J(H).toString();
                        String H2 = o0.b.a.a.a.H((EditText) detailWawancaraActivity.y(R.id.et_tanggal), "et_tanggal");
                        if (H2 != null) {
                            String obj2 = p0.d0.g.J(H2).toString();
                            String H3 = o0.b.a.a.a.H((EditText) detailWawancaraActivity.y(R.id.et_waktu), "et_waktu");
                            if (H3 != null) {
                                String obj3 = p0.d0.g.J(H3).toString();
                                if (!(obj2.length() == 0)) {
                                    if (!(obj3.length() == 0)) {
                                        String str2 = obj2 + ' ' + obj3 + ":00";
                                        if (obj.length() != 0) {
                                            z2 = false;
                                        }
                                        if (z2) {
                                            DetailWawancaraViewModel D = detailWawancaraActivity.D();
                                            String str3 = detailWawancaraActivity.z;
                                            if (str3 != null) {
                                                D.j(str3, "2", "-", str2);
                                                return;
                                            } else {
                                                i.g("idUndangan");
                                                throw null;
                                            }
                                        } else {
                                            DetailWawancaraViewModel D2 = detailWawancaraActivity.D();
                                            String str4 = detailWawancaraActivity.z;
                                            if (str4 != null) {
                                                D2.j(str4, "2", obj, str2);
                                                return;
                                            } else {
                                                i.g("idUndangan");
                                                throw null;
                                            }
                                        }
                                    }
                                }
                                Toast.makeText(detailWawancaraActivity, "Tanggal tidak boleh kosong", 0).show();
                                return;
                            }
                            throw new q("null cannot be cast to non-null type kotlin.CharSequence");
                        }
                        throw new q("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                    throw new q("null cannot be cast to non-null type kotlin.CharSequence");
                }
            } else if (str.equals("tolak")) {
                String H4 = o0.b.a.a.a.H((EditText) detailWawancaraActivity.y(R.id.et_deskripsi_tolak), "et_deskripsi_tolak");
                if (H4 != null) {
                    String obj4 = p0.d0.g.J(H4).toString();
                    if (obj4.length() != 0) {
                        z2 = false;
                    }
                    if (z2) {
                        DetailWawancaraViewModel D3 = detailWawancaraActivity.D();
                        String str5 = detailWawancaraActivity.z;
                        if (str5 != null) {
                            D3.j(str5, "-1", "-", "-");
                        } else {
                            i.g("idUndangan");
                            throw null;
                        }
                    } else {
                        DetailWawancaraViewModel D4 = detailWawancaraActivity.D();
                        String str6 = detailWawancaraActivity.z;
                        if (str6 != null) {
                            D4.j(str6, "-1", obj4, "-");
                        } else {
                            i.g("idUndangan");
                            throw null;
                        }
                    }
                } else {
                    throw new q("null cannot be cast to non-null type kotlin.CharSequence");
                }
            }
        } else if (str.equals("hadiri")) {
            DetailWawancaraViewModel D5 = detailWawancaraActivity.D();
            String str7 = detailWawancaraActivity.z;
            if (str7 != null) {
                D5.j(str7, "1", "-", "-");
            } else {
                i.g("idUndangan");
                throw null;
            }
        }
    }

    public static final /* synthetic */ BottomSheetBehavior z(DetailWawancaraActivity detailWawancaraActivity) {
        BottomSheetBehavior<?> bottomSheetBehavior = detailWawancaraActivity.w;
        if (bottomSheetBehavior != null) {
            return bottomSheetBehavior;
        }
        i.g("bottomSheetTanggapiBehavior");
        throw null;
    }

    public final void C() {
        BottomSheetBehavior<?> bottomSheetBehavior;
        BottomSheetBehavior<?> bottomSheetBehavior2 = this.x;
        if (bottomSheetBehavior2 != null) {
            if (o0.a.a.e.i.f.c(bottomSheetBehavior2)) {
                BottomSheetBehavior<?> bottomSheetBehavior3 = this.y;
                if (bottomSheetBehavior3 == null) {
                    i.g("bottomSheetRescheduleBehavior");
                    throw null;
                } else if (o0.a.a.e.i.f.c(bottomSheetBehavior3)) {
                    bottomSheetBehavior = this.w;
                    if (bottomSheetBehavior == null) {
                        i.g("bottomSheetTanggapiBehavior");
                        throw null;
                    }
                    o0.a.a.e.i.f.b(bottomSheetBehavior);
                    LinearLayout linearLayout = (LinearLayout) y(R.id.ll_transparant);
                    i.b(linearLayout, "ll_transparant");
                    linearLayout.setVisibility(8);
                }
            }
            BottomSheetBehavior<?> bottomSheetBehavior4 = this.w;
            if (bottomSheetBehavior4 != null) {
                if (o0.a.a.e.i.f.c(bottomSheetBehavior4)) {
                    BottomSheetBehavior<?> bottomSheetBehavior5 = this.y;
                    if (bottomSheetBehavior5 == null) {
                        i.g("bottomSheetRescheduleBehavior");
                        throw null;
                    } else if (o0.a.a.e.i.f.c(bottomSheetBehavior5)) {
                        bottomSheetBehavior = this.x;
                        if (bottomSheetBehavior == null) {
                            i.g("bottomSheetTolakBehavior");
                            throw null;
                        }
                        o0.a.a.e.i.f.b(bottomSheetBehavior);
                        LinearLayout linearLayout2 = (LinearLayout) y(R.id.ll_transparant);
                        i.b(linearLayout2, "ll_transparant");
                        linearLayout2.setVisibility(8);
                    }
                }
                BottomSheetBehavior<?> bottomSheetBehavior6 = this.w;
                if (bottomSheetBehavior6 == null) {
                    i.g("bottomSheetTanggapiBehavior");
                    throw null;
                } else if (o0.a.a.e.i.f.c(bottomSheetBehavior6)) {
                    BottomSheetBehavior<?> bottomSheetBehavior7 = this.x;
                    if (bottomSheetBehavior7 == null) {
                        i.g("bottomSheetTolakBehavior");
                        throw null;
                    } else if (o0.a.a.e.i.f.c(bottomSheetBehavior7)) {
                        bottomSheetBehavior = this.y;
                        if (bottomSheetBehavior == null) {
                            i.g("bottomSheetRescheduleBehavior");
                            throw null;
                        }
                        o0.a.a.e.i.f.b(bottomSheetBehavior);
                        LinearLayout linearLayout22 = (LinearLayout) y(R.id.ll_transparant);
                        i.b(linearLayout22, "ll_transparant");
                        linearLayout22.setVisibility(8);
                    }
                }
            } else {
                i.g("bottomSheetTanggapiBehavior");
                throw null;
            }
        } else {
            i.g("bottomSheetTolakBehavior");
            throw null;
        }
    }

    public final DetailWawancaraViewModel D() {
        return (DetailWawancaraViewModel) this.u.getValue();
    }

    @Override // androidx.activity.ComponentActivity
    public void onBackPressed() {
        LinearLayout linearLayout = (LinearLayout) y(R.id.ll_transparant);
        i.b(linearLayout, "ll_transparant");
        if (linearLayout.getVisibility() == 0) {
            C();
        } else {
            this.j.b();
        }
    }

    @Override // androidx.activity.ComponentActivity, u0.l.b.e, u0.h.b.f, u0.b.c.h
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.detail_wawancara_activity);
    }

    @Override // u0.l.b.e
    public void onResume() {
        super.onResume();
        DetailWawancaraViewModel D = D();
        String str = this.z;
        if (str != null) {
            D.d.i(o0.a.a.b.c.a.f);
            x0.a.j.a i = D.i();
            o0.a.a.b.d.a aVar = D.i;
            String str2 = D.h;
            if (str2 != null) {
                o0.a.a.e.f.e(i, aVar.a.a.k(str2, str), new o0.a.a.d.e.f(D), null, new o0.a.a.d.e.g(D), 4);
            } else {
                i.f("token");
                throw null;
            }
        } else {
            i.g("idUndangan");
            throw null;
        }
    }

    @Override // o0.a.a.e.h.f
    public void x() {
        String stringExtra = getIntent().getStringExtra("idUndangan");
        if (stringExtra != null) {
            this.z = stringExtra;
            String stringExtra2 = getIntent().getStringExtra("statusUndangan");
            if (stringExtra2 != null) {
                this.A = stringExtra2;
                BottomSheetBehavior<?> H = BottomSheetBehavior.H((ConstraintLayout) y(R.id.cl_bottomsheet_tanggapi));
                i.b(H, "BottomSheetBehavior.from(cl_bottomsheet_tanggapi)");
                this.w = H;
                o0.a.a.d.e.a aVar = new o0.a.a.d.e.a(this);
                if (!H.F.contains(aVar)) {
                    H.F.add(aVar);
                }
                BottomSheetBehavior<?> bottomSheetBehavior = this.w;
                if (bottomSheetBehavior != null) {
                    o0.a.a.e.i.f.b(bottomSheetBehavior);
                    BottomSheetBehavior<?> H2 = BottomSheetBehavior.H((ConstraintLayout) y(R.id.cl_bottomsheet_tolak));
                    i.b(H2, "BottomSheetBehavior.from(cl_bottomsheet_tolak)");
                    this.x = H2;
                    o0.a.a.d.e.b bVar = new o0.a.a.d.e.b(this);
                    if (!H2.F.contains(bVar)) {
                        H2.F.add(bVar);
                    }
                    BottomSheetBehavior<?> bottomSheetBehavior2 = this.x;
                    if (bottomSheetBehavior2 != null) {
                        o0.a.a.e.i.f.b(bottomSheetBehavior2);
                        BottomSheetBehavior<?> H3 = BottomSheetBehavior.H((ConstraintLayout) y(R.id.cl_bottomsheet_reschedule));
                        i.b(H3, "BottomSheetBehavior.from…l_bottomsheet_reschedule)");
                        this.y = H3;
                        o0.a.a.d.e.c cVar = new o0.a.a.d.e.c(this);
                        if (!H3.F.contains(cVar)) {
                            H3.F.add(cVar);
                        }
                        BottomSheetBehavior<?> bottomSheetBehavior3 = this.y;
                        if (bottomSheetBehavior3 != null) {
                            o0.a.a.e.i.f.b(bottomSheetBehavior3);
                            ((Toolbar) y(R.id.toolbar)).setNavigationOnClickListener(new j0(1, this));
                            ((MaterialButton) y(R.id.btn_tanggapi)).setOnClickListener(new j0(2, this));
                            ((MaterialButton) y(R.id.btn_hadiri)).setOnClickListener(new j0(3, this));
                            ((MaterialButton) y(R.id.btn_tolak)).setOnClickListener(new j0(4, this));
                            ((MaterialButton) y(R.id.btn_gantijadwal)).setOnClickListener(new j0(5, this));
                            ((EditText) y(R.id.et_tanggal)).setOnClickListener(new j0(6, this));
                            ((EditText) y(R.id.et_waktu)).setOnClickListener(new j0(7, this));
                            ((MaterialButton) y(R.id.btn_kirimtanggapan_reschedule)).setOnClickListener(new j0(8, this));
                            ((MaterialButton) y(R.id.btn_kirimtanggapan_tolak)).setOnClickListener(new j0(9, this));
                            ((LinearLayout) y(R.id.ll_transparant)).setOnClickListener(new j0(0, this));
                            D().g.d(this, new d(this));
                            D().f.d(this, new e(this));
                            D().d.d(this, new u(0, this));
                            D().e.d(this, new u(1, this));
                            return;
                        }
                        i.g("bottomSheetRescheduleBehavior");
                        throw null;
                    }
                    i.g("bottomSheetTolakBehavior");
                    throw null;
                }
                i.g("bottomSheetTanggapiBehavior");
                throw null;
            }
            throw new q("null cannot be cast to non-null type kotlin.String");
        }
        throw new q("null cannot be cast to non-null type kotlin.String");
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
}
