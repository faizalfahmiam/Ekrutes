package s0.w.a.d;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import s0.w.a.a;

public class b implements s0.w.a.b {
    public static final String[] g = new String[0];
    public final SQLiteDatabase f;

    public b(SQLiteDatabase sQLiteDatabase) {
        this.f = sQLiteDatabase;
    }

    public String a() {
        return this.f.getPath();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f.close();
    }

    public Cursor f(a aVar) {
        return this.f.rawQueryWithFactory(new a(this, aVar), aVar.a, g, null);
    }

    public Cursor g(String str) {
        return f(new a(str));
    }
}
