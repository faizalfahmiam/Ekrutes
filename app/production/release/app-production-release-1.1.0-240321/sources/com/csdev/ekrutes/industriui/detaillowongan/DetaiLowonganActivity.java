package com.csdev.ekrutes.industriui.detaillowongan;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.industriui.kirimlamaran.KirimiLamaranActivity;
import com.karumi.dexter.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import o0.a.a.d.d.d;
import o0.a.a.d.d.m;
import o0.a.a.e.h.f;
import p0.a.a.a.u0.m.o1.c;
import p0.g;
import p0.h;
import p0.z.c.i;
import p0.z.c.j;
import p0.z.c.u;
import u0.o.y;

public final class DetaiLowonganActivity extends f {
    public static final /* synthetic */ int z = 0;
    public final g u = o0.k.a.a.X1(h.NONE, new b(this, null, null));
    public int v;
    public boolean w;
    public m x;
    public HashMap y;

    /* compiled from: java-style lambda group */
    public static final class a implements View.OnClickListener {
        public final /* synthetic */ int f;
        public final /* synthetic */ Object g;

        public a(int i, Object obj) {
            this.f = i;
            this.g = obj;
        }

        public final void onClick(View view) {
            int i = this.f;
            if (i == 0) {
                ((DetaiLowonganActivity) this.g).finish();
            } else if (i == 1) {
                Intent intent = new Intent((DetaiLowonganActivity) this.g, KirimiLamaranActivity.class);
                intent.putExtra("id_lowongan", ((DetaiLowonganActivity) this.g).v);
                ((DetaiLowonganActivity) this.g).startActivity(intent);
            } else {
                throw null;
            }
        }
    }

    public static final class b extends j implements p0.z.b.a<DetailLowonganViewModel> {
        public final /* synthetic */ y g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(y yVar, c1.a.c.n.a aVar, p0.z.b.a aVar2) {
            super(0);
            this.g = yVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public DetailLowonganViewModel invoke() {
            return c.J(this.g, u.a(DetailLowonganViewModel.class), null, null);
        }
    }

    @Override // androidx.activity.ComponentActivity, u0.l.b.e, u0.h.b.f, u0.b.c.h
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.detail_lowongan_activity);
    }

    @Override // o0.a.a.e.h.f
    public void x() {
        this.v = getIntent().getIntExtra("id_lowongan", 0);
        boolean booleanExtra = getIntent().getBooleanExtra("is_hide", false);
        this.w = booleanExtra;
        if (booleanExtra) {
            LinearLayout linearLayout = (LinearLayout) y(R.id.ll_menu_detail_lowongan);
            i.b(linearLayout, "ll_menu_detail_lowongan");
            linearLayout.setVisibility(8);
        } else {
            LinearLayout linearLayout2 = (LinearLayout) y(R.id.ll_menu_detail_lowongan);
            i.b(linearLayout2, "ll_menu_detail_lowongan");
            linearLayout2.setVisibility(0);
        }
        ((ImageView) y(R.id.iv_back)).setOnClickListener(new a(0, this));
        z().e.d(this, new o0.a.a.d.d.a(this));
        z().d.d(this, new o0.a.a.d.d.b(this));
        z().g.d(this, o0.a.a.d.d.c.a);
        z().f.d(this, new d(this));
        if (this.v != 0) {
            DetailLowonganViewModel z2 = z();
            int i = this.v;
            Objects.requireNonNull(z2);
            StringBuilder sb = new StringBuilder();
            sb.append("Bearer ");
            String J = o0.b.a.a.a.J(z2.h, sb);
            z2.f.i(o0.a.a.b.c.a.f);
            x0.a.j.a i2 = z2.i();
            o0.a.a.b.d.a aVar = z2.h;
            if (J != null) {
                o0.a.a.e.f.e(i2, aVar.a.a.a(J, i), new o0.a.a.d.d.i(z2), null, new o0.a.a.d.d.j(z2), 4);
            } else {
                i.f("token");
                throw null;
            }
        } else {
            finish();
        }
        ((TextView) y(R.id.tv_lamar_sekarang)).setOnClickListener(new a(1, this));
        RecyclerView recyclerView = (RecyclerView) y(R.id.rv_foto);
        i.b(recyclerView, "rv_foto");
        recyclerView.setLayoutManager(new LinearLayoutManager(0, false));
        this.x = new m(new ArrayList());
        RecyclerView recyclerView2 = (RecyclerView) y(R.id.rv_foto);
        i.b(recyclerView2, "rv_foto");
        m mVar = this.x;
        if (mVar != null) {
            recyclerView2.setAdapter(mVar);
        } else {
            i.g("adapter");
            throw null;
        }
    }

    public View y(int i) {
        if (this.y == null) {
            this.y = new HashMap();
        }
        View view = (View) this.y.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.y.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final DetailLowonganViewModel z() {
        return (DetailLowonganViewModel) this.u.getValue();
    }
}
