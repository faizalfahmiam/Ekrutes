package o0.h.a.c.o;

import android.content.Context;
import com.karumi.dexter.R;

public class a {
    public final boolean a;
    public final int b;
    public final int c;
    public final float d;

    public a(Context context) {
        this.a = o0.h.a.c.a.w(context, R.attr.elevationOverlayEnabled, false);
        this.b = o0.h.a.c.a.j(context, R.attr.elevationOverlayColor, 0);
        this.c = o0.h.a.c.a.j(context, R.attr.colorSurface, 0);
        this.d = context.getResources().getDisplayMetrics().density;
    }
}
