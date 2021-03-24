package m0.h.a.b.e.e;

import android.annotation.SuppressLint;
import android.content.Context;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public abstract class z1<T> {
    public static final Object f = new Object();
    @SuppressLint({"StaticFieldLeak"})
    public static volatile Context g;
    public static volatile l2<k2<w1>> h;
    public static final AtomicInteger i = new AtomicInteger();
    public final g2 a;
    public final String b;
    public final T c;
    public volatile int d = -1;
    public volatile T e;

    static {
        new AtomicReference();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public z1(g2 g2Var, String str, Object obj, boolean z, b2 b2Var) {
        if (g2Var.a != null) {
            this.a = g2Var;
            this.b = str;
            this.c = obj;
            return;
        }
        throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
    }

    public abstract T a(Object obj);

    public final String b(String str) {
        if (str != null && str.isEmpty()) {
            return this.b;
        }
        String valueOf = String.valueOf(str);
        String valueOf2 = String.valueOf(this.b);
        return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
    }

    public final String c() {
        Objects.requireNonNull(this.a);
        return b(BuildConfig.FLAVOR);
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00cc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final T d() {
        /*
        // Method dump skipped, instructions count: 298
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.a.b.e.e.z1.d():java.lang.Object");
    }
}
