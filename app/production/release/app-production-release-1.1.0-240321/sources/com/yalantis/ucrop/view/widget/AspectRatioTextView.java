package com.yalantis.ucrop.view.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import com.karumi.dexter.R;
import java.util.Locale;
import o0.k.a.b;
import u0.h.c.a;

public class AspectRatioTextView extends TextView {
    public final Rect f = new Rect();
    public Paint g;
    public int h;
    public float i;
    public String j;
    public float k;
    public float l;

    public AspectRatioTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.a);
        setGravity(1);
        this.j = obtainStyledAttributes.getString(0);
        this.k = obtainStyledAttributes.getFloat(1, 0.0f);
        float f2 = obtainStyledAttributes.getFloat(2, 0.0f);
        this.l = f2;
        float f3 = this.k;
        if (f3 == 0.0f || f2 == 0.0f) {
            this.i = 0.0f;
        } else {
            this.i = f3 / f2;
        }
        this.h = getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_size_dot_scale_text_view);
        Paint paint = new Paint(1);
        this.g = paint;
        paint.setStyle(Paint.Style.FILL);
        b();
        a(getResources().getColor(R.color.ucrop_color_widget_active));
        obtainStyledAttributes.recycle();
    }

    public final void a(int i2) {
        Paint paint = this.g;
        if (paint != null) {
            paint.setColor(i2);
        }
        setTextColor(new ColorStateList(new int[][]{new int[]{16842913}, new int[]{0}}, new int[]{i2, a.b(getContext(), R.color.ucrop_color_widget)}));
    }

    public final void b() {
        String str;
        if (!TextUtils.isEmpty(this.j)) {
            str = this.j;
        } else {
            str = String.format(Locale.US, "%d:%d", Integer.valueOf((int) this.k), Integer.valueOf((int) this.l));
        }
        setText(str);
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isSelected()) {
            canvas.getClipBounds(this.f);
            Rect rect = this.f;
            int i2 = rect.bottom;
            int i3 = this.h;
            canvas.drawCircle(((float) (rect.right - rect.left)) / 2.0f, (float) (i2 - i3), (float) (i3 / 2), this.g);
        }
    }

    public void setActiveColor(int i2) {
        a(i2);
        invalidate();
    }

    public void setAspectRatio(o0.k.a.j.a aVar) {
        this.j = aVar.f;
        float f2 = aVar.g;
        this.k = f2;
        float f3 = aVar.h;
        this.l = f3;
        if (f2 == 0.0f || f3 == 0.0f) {
            this.i = 0.0f;
        } else {
            this.i = f2 / f3;
        }
        b();
    }
}
