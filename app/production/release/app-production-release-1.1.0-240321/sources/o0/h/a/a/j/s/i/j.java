package o0.h.a.a.j.s.i;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.ListIterator;
import java.util.Objects;
import java.util.Set;
import o0.h.a.a.b;
import o0.h.a.a.j.f;
import o0.h.a.a.j.i;
import o0.h.a.a.j.s.i.t;

public final /* synthetic */ class j implements t.b {
    public final t a;
    public final i b;

    public j(t tVar, i iVar) {
        this.a = tVar;
        this.b = iVar;
    }

    /* JADX INFO: finally extract failed */
    @Override // o0.h.a.a.j.s.i.t.b
    public Object a(Object obj) {
        t tVar = this.a;
        i iVar = this.b;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        b bVar = t.j;
        Objects.requireNonNull(tVar);
        ArrayList arrayList = new ArrayList();
        Long g = tVar.g(sQLiteDatabase, iVar);
        if (g != null) {
            t.u(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{g.toString()}, null, null, null, String.valueOf(tVar.i.c())), new k(tVar, arrayList, iVar));
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < arrayList.size(); i++) {
            sb.append(((h) arrayList.get(i)).b());
            if (i < arrayList.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        Cursor query = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
        while (query.moveToNext()) {
            try {
                long j = query.getLong(0);
                Set set = (Set) hashMap.get(Long.valueOf(j));
                if (set == null) {
                    set = new HashSet();
                    hashMap.put(Long.valueOf(j), set);
                }
                set.add(new t.c(query.getString(1), query.getString(2), null));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = arrayList.listIterator();
        while (listIterator.hasNext()) {
            h hVar = (h) listIterator.next();
            if (hashMap.containsKey(Long.valueOf(hVar.b()))) {
                f.a i2 = hVar.a().i();
                for (t.c cVar : (Set) hashMap.get(Long.valueOf(hVar.b()))) {
                    i2.a(cVar.a, cVar.b);
                }
                listIterator.set(new b(hVar.b(), hVar.c(), i2.b()));
            }
        }
        return arrayList;
    }
}
