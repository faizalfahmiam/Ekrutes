package o0.h.a.c.m;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.karumi.dexter.R;
import o0.h.a.c.a;
import o0.h.a.c.b;

public final class c {
    public final b a;
    public final b b;
    public final b c;
    public final b d;
    public final b e;
    public final b f;
    public final b g;
    public final Paint h;

    public c(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(a.x(context, R.attr.materialCalendarStyle, g.class.getCanonicalName()), b.m);
        this.a = b.a(context, obtainStyledAttributes.getResourceId(3, 0));
        this.g = b.a(context, obtainStyledAttributes.getResourceId(1, 0));
        this.b = b.a(context, obtainStyledAttributes.getResourceId(2, 0));
        this.c = b.a(context, obtainStyledAttributes.getResourceId(4, 0));
        ColorStateList l = a.l(context, obtainStyledAttributes, 5);
        this.d = b.a(context, obtainStyledAttributes.getResourceId(7, 0));
        this.e = b.a(context, obtainStyledAttributes.getResourceId(6, 0));
        this.f = b.a(context, obtainStyledAttributes.getResourceId(8, 0));
        Paint paint = new Paint();
        this.h = paint;
        paint.setColor(l.getDefaultColor());
        obtainStyledAttributes.recycle();
    }
}
