package m0.h.a.a.j.s.i;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import m0.h.a.a.b;
import m0.h.a.a.j.f;
import m0.h.a.a.j.i;
import m0.h.a.a.j.s.i.t;
import m0.h.a.a.j.v.a;

public final /* synthetic */ class s implements t.b {
    public final t a;
    public final i b;
    public final f c;

    public s(t tVar, i iVar, f fVar) {
        this.a = tVar;
        this.b = iVar;
        this.c = fVar;
    }

    @Override // m0.h.a.a.j.s.i.t.b
    public Object a(Object obj) {
        long j;
        t tVar = this.a;
        i iVar = this.b;
        f fVar = this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        b bVar = t.j;
        if (tVar.f().compileStatement("PRAGMA page_size").simpleQueryForLong() * tVar.f().compileStatement("PRAGMA page_count").simpleQueryForLong() >= tVar.i.e()) {
            return -1L;
        }
        Long g = tVar.g(sQLiteDatabase, iVar);
        if (g != null) {
            j = g.longValue();
        } else {
            ContentValues contentValues = new ContentValues();
            contentValues.put("backend_name", iVar.b());
            contentValues.put("priority", Integer.valueOf(a.a(iVar.d())));
            contentValues.put("next_request_ms", (Integer) 0);
            if (iVar.c() != null) {
                contentValues.put("extras", Base64.encodeToString(iVar.c(), 0));
            }
            j = sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        int d = tVar.i.d();
        byte[] bArr = fVar.d().b;
        boolean z = bArr.length <= d;
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put("context_id", Long.valueOf(j));
        contentValues2.put("transport_name", fVar.g());
        contentValues2.put("timestamp_ms", Long.valueOf(fVar.e()));
        contentValues2.put("uptime_ms", Long.valueOf(fVar.h()));
        contentValues2.put("payload_encoding", fVar.d().a.a);
        contentValues2.put("code", fVar.c());
        contentValues2.put("num_attempts", (Integer) 0);
        contentValues2.put("inline", Boolean.valueOf(z));
        contentValues2.put("payload", z ? bArr : new byte[0]);
        long insert = sQLiteDatabase.insert("events", null, contentValues2);
        if (!z) {
            int ceil = (int) Math.ceil(((double) bArr.length) / ((double) d));
            for (int i = 1; i <= ceil; i++) {
                byte[] copyOfRange = Arrays.copyOfRange(bArr, (i - 1) * d, Math.min(i * d, bArr.length));
                ContentValues contentValues3 = new ContentValues();
                contentValues3.put("event_id", Long.valueOf(insert));
                contentValues3.put("sequence_num", Integer.valueOf(i));
                contentValues3.put("bytes", copyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues3);
            }
        }
        for (Map.Entry entry : Collections.unmodifiableMap(fVar.b()).entrySet()) {
            ContentValues contentValues4 = new ContentValues();
            contentValues4.put("event_id", Long.valueOf(insert));
            contentValues4.put("name", (String) entry.getKey());
            contentValues4.put("value", (String) entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues4);
        }
        return Long.valueOf(insert);
    }
}
