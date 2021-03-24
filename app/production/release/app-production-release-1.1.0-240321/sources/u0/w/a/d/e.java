package u0.w.a.d;

import android.database.sqlite.SQLiteProgram;
import java.io.Closeable;

public class e implements Closeable {
    public final SQLiteProgram f;

    public e(SQLiteProgram sQLiteProgram) {
        this.f = sQLiteProgram;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f.close();
    }
}
