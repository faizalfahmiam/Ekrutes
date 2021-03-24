package m0.h.a.a.j.s.i;

import android.database.Cursor;
import java.util.HashMap;
import java.util.List;
import m0.h.a.a.b;
import m0.h.a.a.j.a;
import m0.h.a.a.j.e;
import m0.h.a.a.j.i;
import m0.h.a.a.j.s.i.t;

public final /* synthetic */ class k implements t.b {
    public final t a;
    public final List b;
    public final i c;

    public k(t tVar, List list, i iVar) {
        this.a = tVar;
        this.b = list;
        this.c = iVar;
    }

    @Override // m0.h.a.a.j.s.i.t.b
    public Object a(Object obj) {
        b bVar;
        b bVar2;
        t tVar = this.a;
        List list = this.b;
        i iVar = this.c;
        Cursor cursor = (Cursor) obj;
        b bVar3 = t.j;
        while (cursor.moveToNext()) {
            long j = cursor.getLong(0);
            boolean z = cursor.getInt(7) != 0;
            a.b bVar4 = new a.b();
            bVar4.f = new HashMap();
            bVar4.f(cursor.getString(1));
            bVar4.e(cursor.getLong(2));
            bVar4.g(cursor.getLong(3));
            if (z) {
                String string = cursor.getString(4);
                if (string == null) {
                    bVar2 = t.j;
                } else {
                    bVar2 = new b(string);
                }
                bVar4.d(new e(bVar2, cursor.getBlob(5)));
            } else {
                String string2 = cursor.getString(4);
                if (string2 == null) {
                    bVar = t.j;
                } else {
                    bVar = new b(string2);
                }
                bVar4.d(new e(bVar, (byte[]) t.u(tVar.f().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num"), l.a)));
            }
            if (!cursor.isNull(6)) {
                bVar4.b = Integer.valueOf(cursor.getInt(6));
            }
            list.add(new b(j, iVar, bVar4.b()));
        }
        return null;
    }
}
