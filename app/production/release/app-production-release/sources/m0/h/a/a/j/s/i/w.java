package m0.h.a.a.j.s.i;

import android.database.sqlite.SQLiteDatabase;
import java.util.List;
import m0.h.a.a.j.s.i.z;

public final /* synthetic */ class w implements z.a {
    public static final w a = new w();

    @Override // m0.h.a.a.j.s.i.z.a
    public void a(SQLiteDatabase sQLiteDatabase) {
        List<z.a> list = z.h;
        sQLiteDatabase.execSQL("ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
        sQLiteDatabase.execSQL("DROP INDEX contexts_backend_priority");
    }
}
