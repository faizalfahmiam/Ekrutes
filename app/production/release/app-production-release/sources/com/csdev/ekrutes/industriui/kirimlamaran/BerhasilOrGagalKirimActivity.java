package com.csdev.ekrutes.industriui.kirimlamaran;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity;
import java.util.HashMap;
import m0.a.a.e.f;
import m0.d.a.b;
import n0.z.c.i;
import s0.b.c.h;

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

    @Override // androidx.activity.ComponentActivity, s0.h.b.f, s0.b.c.h, s0.l.b.e
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131558428);
        boolean booleanExtra = getIntent().getBooleanExtra("status", true);
        this.u = booleanExtra;
        if (!booleanExtra) {
            b.f(this).n(2131230979).B((ImageView) x(2131362192));
            b.f(this).n(2131230940).B((ImageView) x(2131362196));
            TextView textView = (TextView) x(2131362602);
            i.b(textView, "tv_txterkirim");
            textView.setText("Lamaran belum terkirim");
            TextView textView2 = (TextView) x(2131361914);
            i.b(textView2, "btn_selesai");
            textView2.setText("Kirim Ulang");
            TextView textView3 = (TextView) x(2131362601);
            i.b(textView3, "tv_txdes");
            textView3.setText("Pastikan sambungan internet berfungsi dengan normal, atau lowongan tidak kedaluarsa.");
        }
        ((TextView) x(2131361914)).setOnClickListener(new a(this));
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
