package com.csdev.ekrutes.industriui.filterlowongan;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.csdev.ekrutes.generalui.list.ListActivity;
import com.google.android.material.button.MaterialButton;
import com.karumi.dexter.R;
import java.util.HashMap;
import o0.a.a.e.h.f;
import p0.q;
import p0.z.c.i;

public final class FilterActivity extends f {
    public int u;
    public int v;
    public final int w = 201;
    public final int x = 202;
    public HashMap y;

    @Override // u0.l.b.e
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            Integer num = null;
            if (i == this.w) {
                Integer valueOf = intent != null ? Integer.valueOf(intent.getIntExtra("id", 0)) : null;
                if (valueOf != null) {
                    this.u = valueOf.intValue();
                    Toast.makeText(this, "Silahkan pilih kota", 0).show();
                    Intent intent2 = new Intent(this, ListActivity.class);
                    intent2.putExtra("type", "kota");
                    intent2.putExtra("search", 0);
                    intent2.putExtra("id_provinsi", this.u);
                    startActivityForResult(intent2, this.x);
                } else {
                    throw new q("null cannot be cast to non-null type kotlin.Int");
                }
            }
            if (i == this.x) {
                if (intent != null) {
                    num = Integer.valueOf(intent.getIntExtra("id", 0));
                }
                if (num != null) {
                    this.v = num.intValue();
                    TextView textView = (TextView) y(R.id.tv_kota);
                    i.b(textView, "tv_kota");
                    textView.setText(intent.getStringExtra("text"));
                    ConstraintLayout constraintLayout = (ConstraintLayout) y(R.id.cl_kota);
                    i.b(constraintLayout, "cl_kota");
                    constraintLayout.setVisibility(0);
                    return;
                }
                throw new q("null cannot be cast to non-null type kotlin.Int");
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, u0.l.b.e, u0.h.b.f, u0.b.c.h
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.filter_activity);
    }

    @Override // o0.a.a.e.h.f
    public void x() {
        ((Toolbar) y(R.id.toolbar)).setNavigationOnClickListener(new s(0, this));
        ((TextView) y(R.id.tv_header_lokasi)).setOnClickListener(new s(1, this));
        ((ImageView) y(R.id.iv_clear_kota)).setOnClickListener(new s(2, this));
        ((MaterialButton) y(R.id.btn_terapkan)).setOnClickListener(new s(3, this));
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
}
