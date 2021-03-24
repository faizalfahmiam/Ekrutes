package com.google.android.material.theme;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;
import m0.h.a.c.j.a;
import m0.h.a.c.z.p;
import s0.b.c.q;
import s0.b.h.d;
import s0.b.h.f;
import s0.b.h.g;

public class MaterialComponentsViewInflater extends q {
    @Override // s0.b.c.q
    public d a(Context context, AttributeSet attributeSet) {
        return new p(context, attributeSet);
    }

    @Override // s0.b.c.q
    public f b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // s0.b.c.q
    public g c(Context context, AttributeSet attributeSet) {
        return new a(context, attributeSet);
    }

    @Override // s0.b.c.q
    public s0.b.h.q d(Context context, AttributeSet attributeSet) {
        return new m0.h.a.c.s.a(context, attributeSet);
    }

    @Override // s0.b.c.q
    public AppCompatTextView e(Context context, AttributeSet attributeSet) {
        return new MaterialTextView(context, attributeSet);
    }
}
