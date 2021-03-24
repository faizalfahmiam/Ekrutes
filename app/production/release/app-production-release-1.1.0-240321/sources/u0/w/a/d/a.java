package u0.w.a.d;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;

public class a implements SQLiteDatabase.CursorFactory {
    public final /* synthetic */ u0.w.a.a a;

    public a(b bVar, u0.w.a.a aVar) {
        this.a = aVar;
    }

    public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        double d;
        long j;
        int i;
        Object[] objArr = this.a.b;
        if (objArr != null) {
            int length = objArr.length;
            int i2 = 0;
            while (i2 < length) {
                Object obj = objArr[i2];
                i2++;
                if (obj == null) {
                    sQLiteQuery.bindNull(i2);
                } else if (obj instanceof byte[]) {
                    sQLiteQuery.bindBlob(i2, (byte[]) obj);
                } else {
                    if (obj instanceof Float) {
                        d = (double) ((Float) obj).floatValue();
                    } else if (obj instanceof Double) {
                        d = ((Double) obj).doubleValue();
                    } else {
                        if (obj instanceof Long) {
                            j = ((Long) obj).longValue();
                        } else {
                            if (obj instanceof Integer) {
                                i = ((Integer) obj).intValue();
                            } else if (obj instanceof Short) {
                                i = ((Short) obj).shortValue();
                            } else if (obj instanceof Byte) {
                                i = ((Byte) obj).byteValue();
                            } else if (obj instanceof String) {
                                sQLiteQuery.bindString(i2, (String) obj);
                            } else if (obj instanceof Boolean) {
                                j = ((Boolean) obj).booleanValue() ? 1 : 0;
                            } else {
                                throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i2 + " Supported types: null, byte[], float, double, long, int, short, byte," + " string");
                            }
                            j = (long) i;
                        }
                        sQLiteQuery.bindLong(i2, j);
                    }
                    sQLiteQuery.bindDouble(i2, d);
                }
            }
        }
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }
}
