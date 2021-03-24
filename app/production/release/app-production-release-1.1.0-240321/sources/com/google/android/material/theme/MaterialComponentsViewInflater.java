package com.google.android.material.theme;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;
import o0.h.a.c.j.a;
import o0.h.a.c.z.p;
import u0.b.c.q;
import u0.b.h.d;
import u0.b.h.f;
import u0.b.h.g;

public class MaterialComponentsViewInflater extends q {
    @Override // u0.b.c.q
    public d a(Context context, AttributeSet attributeSet) {
        return new p(context, attributeSet);
    }

    @Override // u0.b.c.q
    public f b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // u0.b.c.q
    public g c(Context context, AttributeSet attributeSet) {
        return new a(context, attributeSet);
    }

    @Override // u0.b.c.q
    public u0.b.h.q d(Context context, AttributeSet attributeSet) {
        return new o0.h.a.c.s.a(context, attributeSet);
    }

    @Override // u0.b.c.q
    public AppCompatTextView e(Context context, AttributeSet attributeSet) {
        return new MaterialTextView(context, attributeSet);
    }
}
