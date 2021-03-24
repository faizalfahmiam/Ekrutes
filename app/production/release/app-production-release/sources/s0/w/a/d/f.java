package s0.w.a.d;

import android.database.sqlite.SQLiteStatement;
import java.io.Closeable;

public class f extends e implements Closeable {
    public final SQLiteStatement g;

    public f(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.g = sQLiteStatement;
    }
}
