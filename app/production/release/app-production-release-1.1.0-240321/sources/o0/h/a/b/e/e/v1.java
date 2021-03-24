package o0.h.a.b.e.e;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;
import javax.annotation.Nullable;
import o0.h.a.b.b.p.d;
import u0.h.b.c;

public final class v1 implements r1 {
    public static v1 c;
    @Nullable
    public final Context a;
    @Nullable
    public final ContentObserver b;

    public v1() {
        this.a = null;
        this.b = null;
    }

    public v1(Context context) {
        this.a = context;
        x1 x1Var = new x1();
        this.b = x1Var;
        context.getContentResolver().registerContentObserver(m1.a, true, x1Var);
    }

    public static v1 a(Context context) {
        v1 v1Var;
        synchronized (v1.class) {
            if (c == null) {
                c = c.g(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new v1(context) : new v1();
            }
            v1Var = c;
        }
        return v1Var;
    }

    @Override // o0.h.a.b.e.e.r1
    public final Object h(String str) {
        if (this.a == null) {
            return null;
        }
        try {
            return (String) d.x(new u1(this, str));
        } catch (IllegalStateException | SecurityException e) {
            String valueOf = String.valueOf(str);
            Log.e("GservicesLoader", valueOf.length() != 0 ? "Unable to read GServices for: ".concat(valueOf) : new String("Unable to read GServices for: "), e);
            return null;
        }
    }
}
