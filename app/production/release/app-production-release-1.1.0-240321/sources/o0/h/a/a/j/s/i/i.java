package o0.h.a.a.j.s.i;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import o0.h.a.a.b;
import o0.h.a.a.j.s.i.t;
import o0.h.a.a.j.v.a;

public final /* synthetic */ class i implements t.b {
    public final long a;
    public final o0.h.a.a.j.i b;

    public i(long j, o0.h.a.a.j.i iVar) {
        this.a = j;
        this.b = iVar;
    }

    @Override // o0.h.a.a.j.s.i.t.b
    public Object a(Object obj) {
        long j = this.a;
        o0.h.a.a.j.i iVar = this.b;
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
