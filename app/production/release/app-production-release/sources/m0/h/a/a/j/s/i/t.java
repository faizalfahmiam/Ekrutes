package m0.h.a.a.j.s.i;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import m0.h.a.a.j.f;
import m0.h.a.a.j.i;
import m0.h.a.a.j.t.b;

public class t implements c, m0.h.a.a.j.t.b {
    public static final m0.h.a.a.b j = new m0.h.a.a.b("proto");
    public final z f;
    public final m0.h.a.a.j.u.a g;
    public final m0.h.a.a.j.u.a h;
    public final d i;

    public interface b<T, U> {
        U a(T t);
    }

    public static class c {
        public final String a;
        public final String b;

        public c(String str, String str2, a aVar) {
            this.a = str;
            this.b = str2;
        }
    }

    public interface d<T> {
        T a();
    }

    public t(m0.h.a.a.j.u.a aVar, m0.h.a.a.j.u.a aVar2, d dVar, z zVar) {
        this.f = zVar;
        this.g = aVar;
        this.h = aVar2;
        this.i = dVar;
    }

    public static String l(Iterable<h> iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator<h> it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(it.next().b());
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static <T> T u(Cursor cursor, b<Cursor, T> bVar) {
        try {
            return bVar.a(cursor);
        } finally {
            cursor.close();
        }
    }

    @Override // m0.h.a.a.j.s.i.c
    public h A(i iVar, f fVar) {
        m0.g.a.a.c.r("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", iVar.d(), fVar.g(), iVar.b());
        long longValue = ((Long) h(new s(this, iVar, fVar))).longValue();
        if (longValue < 1) {
            return null;
        }
        return new b(longValue, iVar, fVar);
    }

    @Override // m0.h.a.a.j.s.i.c
    public Iterable<i> B() {
        SQLiteDatabase f2 = f();
        f2.beginTransaction();
        try {
            List list = (List) u(f2.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), p.a);
            f2.setTransactionSuccessful();
            return list;
        } finally {
            f2.endTransaction();
        }
    }

    /* JADX INFO: finally extract failed */
    @Override // m0.h.a.a.j.s.i.c
    public long G(i iVar) {
        Cursor rawQuery = f().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{iVar.b(), String.valueOf(m0.h.a.a.j.v.a.a(iVar.d()))});
        try {
            Long valueOf = Long.valueOf(rawQuery.moveToNext() ? rawQuery.getLong(0) : 0);
            rawQuery.close();
            return valueOf.longValue();
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    /* JADX INFO: finally extract failed */
    @Override // m0.h.a.a.j.s.i.c
    public boolean K(i iVar) {
        Boolean bool;
        SQLiteDatabase f2 = f();
        f2.beginTransaction();
        try {
            Long g2 = g(f2, iVar);
            if (g2 == null) {
                bool = Boolean.FALSE;
            } else {
                bool = (Boolean) u(f().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{g2.toString()}), q.a);
            }
            f2.setTransactionSuccessful();
            f2.endTransaction();
            return bool.booleanValue();
        } catch (Throwable th) {
            f2.endTransaction();
            throw th;
        }
    }

    @Override // m0.h.a.a.j.s.i.c
    public void L(Iterable<h> iterable) {
        if (iterable.iterator().hasNext()) {
            StringBuilder s = m0.b.a.a.a.s("UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ");
            s.append(l(iterable));
            String sb = s.toString();
            SQLiteDatabase f2 = f();
            f2.beginTransaction();
            try {
                f2.compileStatement(sb).execute();
                f2.compileStatement("DELETE FROM events WHERE num_attempts >= 10").execute();
                f2.setTransactionSuccessful();
            } finally {
                f2.endTransaction();
            }
        }
    }

    @Override // m0.h.a.a.j.t.b
    public <T> T a(b.a<T> aVar) {
        SQLiteDatabase f2 = f();
        i(new m(f2), n.a);
        try {
            T f3 = aVar.f();
            f2.setTransactionSuccessful();
            return f3;
        } finally {
            f2.endTransaction();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f.close();
    }

    public SQLiteDatabase f() {
        z zVar = this.f;
        zVar.getClass();
        return (SQLiteDatabase) i(new o(zVar), r.a);
    }

    public final Long g(SQLiteDatabase sQLiteDatabase, i iVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(iVar.b(), String.valueOf(m0.h.a.a.j.v.a.a(iVar.d()))));
        if (iVar.c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(iVar.c(), 0));
        }
        Cursor query = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !query.moveToNext() ? null : Long.valueOf(query.getLong(0));
        } finally {
            query.close();
        }
    }

    public final <T> T h(b<SQLiteDatabase, T> bVar) {
        SQLiteDatabase f2 = f();
        f2.beginTransaction();
        try {
            T a2 = bVar.a(f2);
            f2.setTransactionSuccessful();
            return a2;
        } finally {
            f2.endTransaction();
        }
    }

    public final <T> T i(d<T> dVar, b<Throwable, T> bVar) {
        long a2 = this.h.a();
        while (true) {
            try {
                return dVar.a();
            } catch (SQLiteDatabaseLockedException e) {
                if (this.h.a() >= ((long) this.i.a()) + a2) {
                    return bVar.a(e);
                }
                SystemClock.sleep(50);
            }
        }
    }

    /* JADX INFO: finally extract failed */
    @Override // m0.h.a.a.j.s.i.c
    public int j() {
        long a2 = this.g.a() - this.i.b();
        SQLiteDatabase f2 = f();
        f2.beginTransaction();
        try {
            Integer valueOf = Integer.valueOf(f2.delete("events", "timestamp_ms < ?", new String[]{String.valueOf(a2)}));
            f2.setTransactionSuccessful();
            f2.endTransaction();
            return valueOf.intValue();
        } catch (Throwable th) {
            f2.endTransaction();
            throw th;
        }
    }

    @Override // m0.h.a.a.j.s.i.c
    public void m(Iterable<h> iterable) {
        if (iterable.iterator().hasNext()) {
            StringBuilder s = m0.b.a.a.a.s("DELETE FROM events WHERE _id in ");
            s.append(l(iterable));
            f().compileStatement(s.toString()).execute();
        }
    }

    @Override // m0.h.a.a.j.s.i.c
    public Iterable<h> t(i iVar) {
        return (Iterable) h(new j(this, iVar));
    }

    @Override // m0.h.a.a.j.s.i.c
    public void w(i iVar, long j2) {
        h(new i(j2, iVar));
    }
}
