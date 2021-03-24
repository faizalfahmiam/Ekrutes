package m0.h.a.b.f.b;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.SystemClock;
import java.util.Objects;

public final class s3 extends c5 {
    public final v3 c = new v3(this, this.a.a, "google_app_measurement_local.db");
    public boolean d;

    public s3(a5 a5Var) {
        super(a5Var);
    }

    public static long x(SQLiteDatabase sQLiteDatabase) {
        Cursor cursor = null;
        try {
            Cursor query = sQLiteDatabase.query("messages", new String[]{"rowid"}, "type=?", new String[]{"3"}, null, null, "rowid desc", "1");
            if (query.moveToFirst()) {
                long j = query.getLong(0);
                query.close();
                return j;
            }
            query.close();
            return -1;
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final boolean A() {
        b();
        Objects.requireNonNull(this.a);
        if (this.d || !this.a.a.getDatabasePath("google_app_measurement_local.db").exists()) {
            return false;
        }
        int i = 5;
        for (int i2 = 0; i2 < 5; i2++) {
            SQLiteDatabase sQLiteDatabase = null;
            try {
                SQLiteDatabase B = B();
                if (B == null) {
                    this.d = true;
                    if (B != null) {
                        B.close();
                    }
                    return false;
                }
                B.beginTransaction();
                B.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                B.setTransactionSuccessful();
                B.endTransaction();
                B.close();
                return true;
            } catch (SQLiteFullException e) {
                j().f.b("Error deleting app launch break from local database", e);
                this.d = true;
                if (0 == 0) {
                }
                sQLiteDatabase.close();
            } catch (SQLiteDatabaseLockedException unused) {
                SystemClock.sleep((long) i);
                i += 20;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            } catch (SQLiteException e2) {
                if (0 != 0) {
                    if (sQLiteDatabase.inTransaction()) {
                        sQLiteDatabase.endTransaction();
                    }
                }
                j().f.b("Error deleting app launch break from local database", e2);
                this.d = true;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
                throw th;
            }
        }
        j().i.a("Error deleting app launch break from local database in reasonable time");
        return false;
    }

    public final SQLiteDatabase B() {
        if (this.d) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.c.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.d = true;
        return null;
    }

    @Override // m0.h.a.b.f.b.c5
    public final boolean w() {
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x00c7 A[SYNTHETIC, Splitter:B:47:0x00c7] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00f6  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x010e  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x011e  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0123  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0116 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0116 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0116 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean y(int r17, byte[] r18) {
        /*
        // Method dump skipped, instructions count: 308
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.a.b.f.b.s3.y(int, byte[]):boolean");
    }

    public final void z() {
        Objects.requireNonNull(this.a);
        b();
        try {
            int delete = B().delete("messages", null, null) + 0;
            if (delete > 0) {
                j().n.b("Reset local analytics data. records", Integer.valueOf(delete));
            }
        } catch (SQLiteException e) {
            j().f.b("Error resetting local analytics data. error", e);
        }
    }
}
