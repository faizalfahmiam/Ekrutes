package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.Toolbar;
import com.karumi.dexter.R;
import java.util.concurrent.atomic.AtomicInteger;
import o0.h.a.c.a0.a.a;
import o0.h.a.c.w.g;
import u0.h.j.l;

public class MaterialToolbar extends Toolbar {
    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        super(a.a(context, attributeSet, R.attr.toolbarStyle, 2131952328), attributeSet, R.attr.toolbarStyle);
        Context context2 = getContext();
        Drawable background = getBackground();
        if (background == null || (background instanceof ColorDrawable)) {
            g gVar = new g();
            gVar.p(ColorStateList.valueOf(background != null ? ((ColorDrawable) background).getColor() : 0));
            gVar.f.b = new o0.h.a.c.o.a(context2);
            gVar.w();
            AtomicInteger atomicInteger = l.a;
            gVar.o(getElevation());
            setBackground(gVar);
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof g) {
            o0.h.a.c.a.A(this, (g) background);
        }
    }

    public void setElevation(float f) {
        super.setElevation(f);
        o0.h.a.c.a.z(this, f);
    }
}
