package com.csdev.ekrutes.industriui.kirimlamaran;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity;
import com.karumi.dexter.R;
import java.util.HashMap;
import o0.a.a.e.f;
import o0.d.a.b;
import p0.z.c.i;
import u0.b.c.h;

public final class BerhasilOrGagalKirimActivity extends h {
    public boolean u;
    public HashMap v;

    public static final class a implements View.OnClickListener {
        public final /* synthetic */ BerhasilOrGagalKirimActivity f;

        public a(BerhasilOrGagalKirimActivity berhasilOrGagalKirimActivity) {
            this.f = berhasilOrGagalKirimActivity;
        }

        public final void onClick(View view) {
            f.g(this.f, MainIndustriActivity.class);
            this.f.finish();
        }
    }

    @Override // androidx.activity.ComponentActivity, u0.h.b.f, u0.b.c.h, u0.l.b.e
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_berhasil_or_gagal_kirim);
        boolean booleanExtra = getIntent().getBooleanExtra("status", true);
        this.u = booleanExtra;
        if (!booleanExtra) {
            b.g(this).n(Integer.valueOf((int) R.drawable.img_lamaran_gagal)).B((ImageView) x(R.id.iv_berhasil));
            b.g(this).n(Integer.valueOf((int) R.drawable.icon_failed_circle)).B((ImageView) x(R.id.iv_done));
            TextView textView = (TextView) x(R.id.tv_txterkirim);
            i.b(textView, "tv_txterkirim");
            textView.setText("Lamaran belum terkirim");
            TextView textView2 = (TextView) x(R.id.btn_selesai);
            i.b(textView2, "btn_selesai");
            textView2.setText("Kirim Ulang");
            TextView textView3 = (TextView) x(R.id.tv_txdes);
            i.b(textView3, "tv_txdes");
            textView3.setText("Pastikan sambungan internet berfungsi dengan normal, atau lowongan tidak kedaluarsa.");
        }
        ((TextView) x(R.id.btn_selesai)).setOnClickListener(new a(this));
    }

    public View x(int i) {
        if (this.v == null) {
            this.v = new HashMap();
        }
        View view = (View) this.v.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.v.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }
}
