package m0.h.a.b.e.e;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import java.util.Iterator;
import java.util.Map;
import s0.e.a;
import s0.e.g;
import s0.e.h;

public final class i2 implements r1 {
    public static final Map<String, i2> e = new a();
    public final SharedPreferences a;
    public final SharedPreferences.OnSharedPreferenceChangeListener b;
    public final Object c;
    public volatile Map<String, ?> d;

    public static i2 a(Context context, String str) {
        i2 i2Var;
        if (!o1.a()) {
            synchronized (i2.class) {
                i2Var = (i2) ((h) e).get(null);
                if (i2Var == null) {
                    StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        throw null;
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(allowThreadDiskReads);
                        throw th;
                    }
                }
            }
            return i2Var;
        }
        throw null;
    }

    public static synchronized void b() {
        Map<String, i2> map = e;
        synchronized (i2.class) {
            Iterator it = ((g.e) ((a) map).values()).iterator();
            while (it.hasNext()) {
                i2 i2Var = (i2) it.next();
                i2Var.a.unregisterOnSharedPreferenceChangeListener(i2Var.b);
            }
            ((h) map).clear();
        }
    }

    /* JADX INFO: finally extract failed */
    @Override // m0.h.a.b.e.e.r1
    public final Object h(String str) {
        Map<String, ?> map = this.d;
        if (map == null) {
            synchronized (this.c) {
                map = this.d;
                if (map == null) {
                    StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        Map<String, ?> all = this.a.getAll();
                        this.d = all;
                        StrictMode.setThreadPolicy(allowThreadDiskReads);
                        map = all;
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(allowThreadDiskReads);
                        throw th;
                    }
                }
            }
        }
        if (map != null) {
            return map.get(str);
        }
        return null;
    }
}
