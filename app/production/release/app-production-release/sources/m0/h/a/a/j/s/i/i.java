package m0.h.a.a.j.s.i;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import m0.h.a.a.b;
import m0.h.a.a.j.s.i.t;
import m0.h.a.a.j.v.a;

public final /* synthetic */ class i implements t.b {
    public final long a;
    public final m0.h.a.a.j.i b;

    public i(long j, m0.h.a.a.j.i iVar) {
        this.a = j;
        this.b = iVar;
    }

    @Override // m0.h.a.a.j.s.i.t.b
    public Object a(Object obj) {
        long j = this.a;
        m0.h.a.a.j.i iVar = this.b;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        b bVar = t.j;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{iVar.b(), String.valueOf(a.a(iVar.d()))}) < 1) {
            contentValues.put("backend_name", iVar.b());
            contentValues.put("priority", Integer.valueOf(a.a(iVar.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }
}
