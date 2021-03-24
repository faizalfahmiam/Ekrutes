package m0.h.a.a.j.q;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

public class k implements e {
    public final a a;
    public final i b;
    public final Map<String, m> c = new HashMap();

    public static class a {
        public final Context a;
        public Map<String, String> b = null;

        public a(Context context) {
            this.a = context;
        }

        /* JADX WARNING: Removed duplicated region for block: B:16:0x0037  */
        /* JADX WARNING: Removed duplicated region for block: B:17:0x0041  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public m0.h.a.a.j.q.d a(java.lang.String r15) {
            /*
            // Method dump skipped, instructions count: 242
            */
            throw new UnsupportedOperationException("Method not decompiled: m0.h.a.a.j.q.k.a.a(java.lang.String):m0.h.a.a.j.q.d");
        }
    }

    public k(Context context, i iVar) {
        a aVar = new a(context);
        this.a = aVar;
        this.b = iVar;
    }

    @Override // m0.h.a.a.j.q.e
    public synchronized m a(String str) {
        if (this.c.containsKey(str)) {
            return this.c.get(str);
        }
        d a2 = this.a.a(str);
        if (a2 == null) {
            return null;
        }
        i iVar = this.b;
        m create = a2.create(new c(iVar.a, iVar.b, iVar.c, str));
        this.c.put(str, create);
        return create;
    }
}
