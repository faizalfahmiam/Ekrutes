package m0.h.a.b.e.e;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import m0.h.a.b.b.p.d;
import s0.e.a;
import s0.e.g;
import s0.e.h;

public final class n1 implements r1 {
    public static final Map<Uri, n1> g = new a();
    public static final String[] h = {"key", "value"};
    public final ContentResolver a;
    public final Uri b;
    public final ContentObserver c;
    public final Object d = new Object();
    public volatile Map<String, String> e;
    public final List<s1> f = new ArrayList();

    public n1(ContentResolver contentResolver, Uri uri) {
        p1 p1Var = new p1(this);
        this.c = p1Var;
        this.a = contentResolver;
        this.b = uri;
        contentResolver.registerContentObserver(uri, false, p1Var);
    }

    public static n1 a(ContentResolver contentResolver, Uri uri) {
        n1 n1Var;
        synchronized (n1.class) {
            Map<Uri, n1> map = g;
            n1Var = (n1) ((h) map).get(uri);
            if (n1Var == null) {
                try {
                    n1 n1Var2 = new n1(contentResolver, uri);
                    try {
                        ((h) map).put(uri, n1Var2);
                    } catch (SecurityException unused) {
                    }
                    n1Var = n1Var2;
                } catch (SecurityException unused2) {
                }
            }
        }
        return n1Var;
    }

    public static synchronized void c() {
        Map<Uri, n1> map = g;
        synchronized (n1.class) {
            Iterator it = ((g.e) ((a) map).values()).iterator();
            while (it.hasNext()) {
                n1 n1Var = (n1) it.next();
                n1Var.a.unregisterContentObserver(n1Var.c);
            }
            ((h) map).clear();
        }
    }

    /* JADX INFO: finally extract failed */
    public final Map<String, String> b() {
        Map<String, String> map;
        Map<String, String> map2 = this.e;
        if (map2 == null) {
            synchronized (this.d) {
                map2 = this.e;
                if (map2 == null) {
                    StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        map = (Map) d.x(new q1(this));
                        StrictMode.setThreadPolicy(allowThreadDiskReads);
                    } catch (SQLiteException | IllegalStateException | SecurityException unused) {
                        Log.e("ConfigurationContentLoader", "PhenotypeFlag unable to load ContentProvider, using default values");
                        StrictMode.setThreadPolicy(allowThreadDiskReads);
                        map = null;
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(allowThreadDiskReads);
                        throw th;
                    }
                    this.e = map;
                    map2 = map;
                }
            }
        }
        return map2 != null ? map2 : Collections.emptyMap();
    }

    @Override // m0.h.a.b.e.e.r1
    public final /* synthetic */ Object h(String str) {
        return b().get(str);
    }
}
