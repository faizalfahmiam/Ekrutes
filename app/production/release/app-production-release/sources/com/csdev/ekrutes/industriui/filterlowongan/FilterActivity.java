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
import java.util.HashMap;
import m0.a.a.e.h.f;
import n0.q;
import n0.z.c.i;

public final class FilterActivity extends f {
    public int u;
    public int v;
    public final int w = 201;
    public final int x = 202;
    public HashMap y;

    @Override // s0.l.b.e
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
                    TextView textView = (TextView) y(2131362539);
                    i.b(textView, "tv_kota");
                    textView.setText(intent.getStringExtra("text"));
                    ConstraintLayout constraintLayout = (ConstraintLayout) y(2131361979);
                    i.b(constraintLayout, "cl_kota");
                    constraintLayout.setVisibility(0);
                    return;
                }
                throw new q("null cannot be cast to non-null type kotlin.Int");
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, s0.b.c.h, s0.l.b.e, s0.h.b.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131558460);
    }

    @Override // m0.a.a.e.h.f
    public void x() {
        ((Toolbar) y(2131362466)).setNavigationOnClickListener(new s(0, this));
        ((TextView) y(2131362511)).setOnClickListener(new s(1, this));
        ((ImageView) y(2131362194)).setOnClickListener(new s(2, this));
        ((MaterialButton) y(2131361918)).setOnClickListener(new s(3, this));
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
