package o0.h.a.a.j.s.i;

import android.database.sqlite.SQLiteDatabase;
import java.util.List;
import o0.h.a.a.j.s.i.z;

public final /* synthetic */ class x implements z.a {
    public static final x a = new x();

    @Override // o0.h.a.a.j.s.i.z.a
    public void a(SQLiteDatabase sQLiteDatabase) {
        List<z.a> list = z.h;
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN payload_encoding TEXT");
    }
}
