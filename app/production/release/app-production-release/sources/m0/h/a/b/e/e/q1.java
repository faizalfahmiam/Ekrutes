package m0.h.a.b.e.e;

import android.database.Cursor;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import s0.e.a;

public final /* synthetic */ class q1 implements t1 {
    public final n1 a;

    public q1(n1 n1Var) {
        this.a = n1Var;
    }

    @Override // m0.h.a.b.e.e.t1
    public final Object a() {
        n1 n1Var = this.a;
        Cursor query = n1Var.a.query(n1Var.b, n1.h, null, null, null);
        if (query == null) {
            return Collections.emptyMap();
        }
        try {
            int count = query.getCount();
            if (count == 0) {
                return Collections.emptyMap();
            }
            Map aVar = count <= 256 ? new a(count) : new HashMap(count, 1.0f);
            while (query.moveToNext()) {
                aVar.put(query.getString(0), query.getString(1));
            }
            query.close();
            return aVar;
        } finally {
            query.close();
        }
    }
}
