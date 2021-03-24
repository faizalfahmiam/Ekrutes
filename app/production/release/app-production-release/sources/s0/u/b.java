package s0.u;

import android.database.sqlite.SQLiteException;
import android.util.Log;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import s0.w.a.d.f;

public class b {
    public static final String[] k = {"UPDATE", "DELETE", "INSERT"};
    public s0.e.a<String, Integer> a;
    public String[] b;
    public long[] c;
    public Object[] d = new Object[1];
    public final c e;
    public AtomicBoolean f;
    public volatile boolean g;
    public volatile f h;
    public a i;
    public final s0.c.a.b.b<Object, Object> j;

    public static class a {
        public final long[] a;
        public final boolean[] b;
        public final int[] c;
        public boolean d;

        public a(int i) {
            long[] jArr = new long[i];
            this.a = jArr;
            boolean[] zArr = new boolean[i];
            this.b = zArr;
            this.c = new int[i];
            Arrays.fill(jArr, 0L);
            Arrays.fill(zArr, false);
        }

        public int[] a() {
            synchronized (this) {
            }
            return null;
        }
    }

    public b(c cVar, String... strArr) {
        this.f = new AtomicBoolean(false);
        this.g = false;
        this.j = new s0.c.a.b.b<>();
        this.e = cVar;
        this.i = new a(strArr.length);
        this.a = new s0.e.a<>();
        int length = strArr.length;
        this.b = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            String lowerCase = strArr[i2].toLowerCase(Locale.US);
            this.a.put(lowerCase, Integer.valueOf(i2));
            this.b[i2] = lowerCase;
        }
        long[] jArr = new long[strArr.length];
        this.c = jArr;
        Arrays.fill(jArr, 0L);
    }

    public final void a(s0.w.a.b bVar, int i2) {
        String str = this.b[i2];
        StringBuilder sb = new StringBuilder();
        String[] strArr = k;
        for (String str2 : strArr) {
            sb.setLength(0);
            sb.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            sb.append("`");
            sb.append("room_table_modification_trigger_");
            sb.append(str);
            sb.append("_");
            sb.append(str2);
            sb.append("`");
            sb.append(" AFTER ");
            sb.append(str2);
            sb.append(" ON `");
            sb.append(str);
            sb.append("` BEGIN INSERT OR REPLACE INTO ");
            sb.append("room_table_modification_log");
            sb.append(" VALUES(null, ");
            sb.append(i2);
            sb.append("); END");
            ((s0.w.a.d.b) bVar).f.execSQL(sb.toString());
        }
    }

    public final void b(s0.w.a.b bVar, int i2) {
        String str = this.b[i2];
        StringBuilder sb = new StringBuilder();
        String[] strArr = k;
        for (String str2 : strArr) {
            sb.setLength(0);
            sb.append("DROP TRIGGER IF EXISTS ");
            sb.append("`");
            sb.append("room_table_modification_trigger_");
            sb.append(str);
            sb.append("_");
            sb.append(str2);
            sb.append("`");
            ((s0.w.a.d.b) bVar).f.execSQL(sb.toString());
        }
    }

    /* JADX INFO: finally extract failed */
    public void c(s0.w.a.b bVar) {
        if (!((s0.w.a.d.b) bVar).f.inTransaction()) {
            while (true) {
                try {
                    ReentrantLock reentrantLock = this.e.f;
                    reentrantLock.lock();
                    try {
                        int[] a2 = this.i.a();
                        if (a2 == null) {
                            reentrantLock.unlock();
                            return;
                        }
                        int length = a2.length;
                        try {
                            ((s0.w.a.d.b) bVar).f.beginTransaction();
                            for (int i2 = 0; i2 < length; i2++) {
                                int i3 = a2[i2];
                                if (i3 == 1) {
                                    a(bVar, i2);
                                } else if (i3 == 2) {
                                    b(bVar, i2);
                                }
                            }
                            ((s0.w.a.d.b) bVar).f.setTransactionSuccessful();
                            ((s0.w.a.d.b) bVar).f.endTransaction();
                            a aVar = this.i;
                            synchronized (aVar) {
                                aVar.d = false;
                            }
                        } catch (Throwable th) {
                            ((s0.w.a.d.b) bVar).f.endTransaction();
                            throw th;
                        }
                    } finally {
                        reentrantLock.unlock();
                    }
                } catch (SQLiteException | IllegalStateException e2) {
                    Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e2);
                    return;
                }
            }
        }
    }
}
