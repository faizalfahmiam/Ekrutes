package u0.u;

import android.app.ActivityManager;
import android.content.Context;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import u0.e.i;
import u0.w.a.c;

public abstract class c {
    public volatile u0.w.a.b a;
    public u0.w.a.c b;
    public final b c = a();
    public boolean d;
    public List<b> e;
    public final ReentrantLock f = new ReentrantLock();

    public static class a<T extends c> {
        public final Class<T> a;
        public final String b;
        public final Context c;
        public Executor d;
        public c.b e;
        public boolean f = true;
        public final d g = new d();

        public a(Context context, Class<T> cls, String str) {
            this.c = context;
            this.a = cls;
            this.b = str;
        }

        public T a() {
            EnumC0247c cVar;
            String str;
            EnumC0247c cVar2 = EnumC0247c.WRITE_AHEAD_LOGGING;
            Context context = this.c;
            if (context == null) {
                throw new IllegalArgumentException("Cannot provide null context for the database.");
            } else if (this.a != null) {
                if (this.d == null) {
                    this.d = u0.c.a.a.a.d;
                }
                if (this.e == null) {
                    this.e = new u0.w.a.d.d();
                }
                String str2 = this.b;
                c.b bVar = this.e;
                d dVar = this.g;
                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                if (activityManager == null || activityManager.isLowRamDevice()) {
                    cVar = EnumC0247c.TRUNCATE;
                } else {
                    cVar = cVar2;
                }
                a aVar = new a(context, str2, bVar, dVar, null, false, cVar, this.d, this.f, null);
                Class<T> cls = this.a;
                String name = cls.getPackage().getName();
                String canonicalName = cls.getCanonicalName();
                boolean z = true;
                if (!name.isEmpty()) {
                    canonicalName = canonicalName.substring(name.length() + 1);
                }
                String str3 = canonicalName.replace('.', '_') + "_Impl";
                try {
                    if (name.isEmpty()) {
                        str = str3;
                    } else {
                        str = name + "." + str3;
                    }
                    T t = (T) ((c) Class.forName(str).newInstance());
                    u0.w.a.c b2 = t.b(aVar);
                    t.b = b2;
                    if (aVar.e != cVar2) {
                        z = false;
                    }
                    ((u0.w.a.d.c) b2).a.setWriteAheadLoggingEnabled(z);
                    t.e = null;
                    t.d = z;
                    return t;
                } catch (ClassNotFoundException unused) {
                    StringBuilder s = o0.b.a.a.a.s("cannot find implementation for ");
                    s.append(cls.getCanonicalName());
                    s.append(". ");
                    s.append(str3);
                    s.append(" does not exist");
                    throw new RuntimeException(s.toString());
                } catch (IllegalAccessException unused2) {
                    StringBuilder s2 = o0.b.a.a.a.s("Cannot access the constructor");
                    s2.append(cls.getCanonicalName());
                    throw new RuntimeException(s2.toString());
                } catch (InstantiationException unused3) {
                    StringBuilder s3 = o0.b.a.a.a.s("Failed to create an instance of ");
                    s3.append(cls.getCanonicalName());
                    throw new RuntimeException(s3.toString());
                }
            } else {
                throw new IllegalArgumentException("Must provide an abstract class that extends RoomDatabase");
            }
        }
    }

    public static abstract class b {
    }

    /* renamed from: u0.u.c$c  reason: collision with other inner class name */
    public enum EnumC0247c {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING
    }

    public static class d {
        public i<i<u0.u.e.a>> a = new i<>(10);
    }

    public abstract b a();

    public abstract u0.w.a.c b(a aVar);
}
