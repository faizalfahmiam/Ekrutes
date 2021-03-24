package s0.u;

import android.app.ActivityManager;
import android.content.Context;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import s0.e.i;
import s0.w.a.c;

public abstract class c {
    public volatile s0.w.a.b a;
    public s0.w.a.c b;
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
            EnumC0233c cVar;
            String str;
            EnumC0233c cVar2 = EnumC0233c.WRITE_AHEAD_LOGGING;
            Context context = this.c;
            if (context == null) {
                throw new IllegalArgumentException("Cannot provide null context for the database.");
            } else if (this.a != null) {
                if (this.d == null) {
                    this.d = s0.c.a.a.a.d;
                }
                if (this.e == null) {
                    this.e = new s0.w.a.d.d();
                }
                String str2 = this.b;
                c.b bVar = this.e;
                d dVar = this.g;
                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                if (activityManager == null || activityManager.isLowRamDevice()) {
                    cVar = EnumC0233c.TRUNCATE;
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
                    s0.w.a.c b2 = t.b(aVar);
                    t.b = b2;
                    if (aVar.e != cVar2) {
                        z = false;
                    }
                    ((s0.w.a.d.c) b2).a.setWriteAheadLoggingEnabled(z);
                    t.e = null;
                    t.d = z;
                    return t;
                } catch (ClassNotFoundException unused) {
                    StringBuilder s = m0.b.a.a.a.s("cannot find implementation for ");
                    s.append(cls.getCanonicalName());
                    s.append(". ");
                    s.append(str3);
                    s.append(" does not exist");
                    throw new RuntimeException(s.toString());
                } catch (IllegalAccessException unused2) {
                    StringBuilder s2 = m0.b.a.a.a.s("Cannot access the constructor");
                    s2.append(cls.getCanonicalName());
                    throw new RuntimeException(s2.toString());
                } catch (InstantiationException unused3) {
                    StringBuilder s3 = m0.b.a.a.a.s("Failed to create an instance of ");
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

    /* renamed from: s0.u.c$c  reason: collision with other inner class name */
    public enum EnumC0233c {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING
    }

    public static class d {
        public i<i<s0.u.e.a>> a = new i<>(10);
    }

    public abstract b a();

    public abstract s0.w.a.c b(a aVar);
}
