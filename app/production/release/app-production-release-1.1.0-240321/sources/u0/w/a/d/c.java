package u0.w.a.d;

import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import com.csdev.ekrutes.data.local.LocalDb_Impl;
import java.util.List;
import java.util.Objects;
import u0.u.b;
import u0.u.c;
import u0.u.d;
import u0.w.a.c;

public class c implements u0.w.a.c {
    public final a a;

    public static class a extends SQLiteOpenHelper {
        public final b[] f;
        public final c.a g;
        public boolean h;

        /* renamed from: u0.w.a.d.c$a$a  reason: collision with other inner class name */
        public class C0250a implements DatabaseErrorHandler {
            public final /* synthetic */ b[] a;
            public final /* synthetic */ c.a b;

            public C0250a(b[] bVarArr, c.a aVar) {
                this.a = bVarArr;
                this.b = aVar;
            }

            /* JADX WARNING: Code restructure failed: missing block: B:10:0x003f, code lost:
                if (r1 != null) goto L_0x0041;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:11:0x0041, code lost:
                r4 = r1.iterator();
             */
            /* JADX WARNING: Code restructure failed: missing block: B:13:0x0049, code lost:
                if (r4.hasNext() != false) goto L_0x004b;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:14:0x004b, code lost:
                r0.a((java.lang.String) r4.next().second);
             */
            /* JADX WARNING: Code restructure failed: missing block: B:15:0x0059, code lost:
                r0.a(r4.a());
             */
            /* JADX WARNING: Code restructure failed: missing block: B:16:0x0060, code lost:
                throw r2;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:7:0x0037, code lost:
                r2 = move-exception;
             */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:8:0x0039 */
            /* JADX WARNING: Removed duplicated region for block: B:19:0x0064  */
            /* JADX WARNING: Removed duplicated region for block: B:7:0x0037 A[ExcHandler: all (r2v4 'th' java.lang.Throwable A[CUSTOM_DECLARE]), PHI: r1 
              PHI: (r1v11 java.util.List<android.util.Pair<java.lang.String, java.lang.String>>) = (r1v4 java.util.List<android.util.Pair<java.lang.String, java.lang.String>>), (r1v5 java.util.List<android.util.Pair<java.lang.String, java.lang.String>>), (r1v5 java.util.List<android.util.Pair<java.lang.String, java.lang.String>>) binds: [B:5:0x0030, B:8:0x0039, B:9:?] A[DONT_GENERATE, DONT_INLINE], Splitter:B:5:0x0030] */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public void onCorruption(android.database.sqlite.SQLiteDatabase r4) {
                /*
                // Method dump skipped, instructions count: 132
                */
                throw new UnsupportedOperationException("Method not decompiled: u0.w.a.d.c.a.C0250a.onCorruption(android.database.sqlite.SQLiteDatabase):void");
            }
        }

        public a(Context context, String str, b[] bVarArr, c.a aVar) {
            super(context, str, null, aVar.a, new C0250a(bVarArr, aVar));
            this.g = aVar;
            this.f = bVarArr;
        }

        public b a(SQLiteDatabase sQLiteDatabase) {
            b[] bVarArr = this.f;
            if (bVarArr[0] == null) {
                bVarArr[0] = new b(sQLiteDatabase);
            }
            return bVarArr[0];
        }

        @Override // java.lang.AutoCloseable
        public synchronized void close() {
            super.close();
            this.f[0] = null;
        }

        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            c.a aVar = this.g;
            a(sQLiteDatabase);
            Objects.requireNonNull((d) aVar);
        }

        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            c.a aVar = this.g;
            b a = a(sQLiteDatabase);
            d dVar = (d) aVar;
            dVar.c(a);
            dVar.c.a(a);
            LocalDb_Impl.a aVar2 = (LocalDb_Impl.a) dVar.c;
            List<c.b> list = LocalDb_Impl.this.e;
            if (list != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    Objects.requireNonNull(LocalDb_Impl.this.e.get(i));
                }
            }
        }

        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            this.h = true;
            ((d) this.g).b(a(sQLiteDatabase), i, i2);
        }

        /* JADX INFO: finally extract failed */
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            String str;
            if (!this.h) {
                c.a aVar = this.g;
                b a = a(sQLiteDatabase);
                d dVar = (d) aVar;
                Objects.requireNonNull(dVar);
                Cursor f2 = a.f(new u0.w.a.a("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'"));
                try {
                    boolean z = f2.moveToFirst() && f2.getInt(0) != 0;
                    f2.close();
                    if (z) {
                        Cursor f3 = a.f(new u0.w.a.a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
                        try {
                            str = f3.moveToFirst() ? f3.getString(0) : null;
                        } finally {
                            f3.close();
                        }
                    } else {
                        str = null;
                    }
                    if ("c7b2df2daad8c0517ac7eadfa9b13742".equals(str) || "4acc6d14645f807bb8cf95cc495a45e2".equals(str)) {
                        LocalDb_Impl.a aVar2 = (LocalDb_Impl.a) dVar.c;
                        LocalDb_Impl.this.a = a;
                        b bVar = LocalDb_Impl.this.c;
                        synchronized (bVar) {
                            if (bVar.g) {
                                Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                            } else {
                                a.f.beginTransaction();
                                try {
                                    a.f.execSQL("PRAGMA temp_store = MEMORY;");
                                    a.f.execSQL("PRAGMA recursive_triggers='ON';");
                                    a.f.execSQL("CREATE TEMP TABLE room_table_modification_log(version INTEGER PRIMARY KEY AUTOINCREMENT, table_id INTEGER)");
                                    a.f.setTransactionSuccessful();
                                    a.f.endTransaction();
                                    bVar.c(a);
                                    bVar.h = new f(a.f.compileStatement("DELETE FROM room_table_modification_log WHERE version NOT IN( SELECT MAX(version) FROM room_table_modification_log GROUP BY table_id)"));
                                    bVar.g = true;
                                } catch (Throwable th) {
                                    a.f.endTransaction();
                                    throw th;
                                }
                            }
                        }
                        List<c.b> list = LocalDb_Impl.this.e;
                        if (list != null) {
                            int size = list.size();
                            for (int i = 0; i < size; i++) {
                                Objects.requireNonNull(LocalDb_Impl.this.e.get(i));
                            }
                        }
                        dVar.b = null;
                        return;
                    }
                    throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number.");
                } catch (Throwable th2) {
                    f2.close();
                    throw th2;
                }
            }
        }

        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            this.h = true;
            this.g.b(a(sQLiteDatabase), i, i2);
        }
    }

    public c(Context context, String str, c.a aVar) {
        this.a = new a(context, str, new b[1], aVar);
    }
}
