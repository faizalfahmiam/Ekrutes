package o0.d.a.l.w.e;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import u0.b.g.c;

public final class a {
    public static volatile boolean a = true;

    public static Drawable a(Context context, Context context2, int i, Resources.Theme theme) {
        try {
            if (a) {
                return u0.b.d.a.a.b(theme != null ? new c(context2, theme) : context2, i);
            }
        } catch (NoClassDefFoundError unused) {
            a = false;
        } catch (IllegalStateException e) {
            if (!context.getPackageName().equals(context2.getPackageName())) {
                Object obj = u0.h.c.a.a;
                return context2.getDrawable(i);
            }
            throw e;
        } catch (Resources.NotFoundException unused2) {
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return context2.getResources().getDrawable(i, theme);
    }
}
