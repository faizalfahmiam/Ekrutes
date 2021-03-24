package m0.h.b.q;

import android.content.Intent;
import m0.h.b.j.d;
import m0.h.b.j.e;

public final class a {
    public final String a;
    public final Intent b;

    /* renamed from: m0.h.b.q.a$a  reason: collision with other inner class name */
    public static final class C0091a {
        public final a a;

        public C0091a(a aVar) {
            this.a = aVar;
        }
    }

    public static class b implements d<a> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x0095, code lost:
            if ("normal".equals(r6) != false) goto L_0x0097;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:52:0x014e, code lost:
            if (r0.isEmpty() != false) goto L_0x0150;
         */
        /* JADX WARNING: Removed duplicated region for block: B:30:0x00d8  */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x00e0  */
        /* JADX WARNING: Removed duplicated region for block: B:35:0x00eb  */
        /* JADX WARNING: Removed duplicated region for block: B:38:0x00f8  */
        /* JADX WARNING: Removed duplicated region for block: B:41:0x0105  */
        /* JADX WARNING: Removed duplicated region for block: B:44:0x0116  */
        /* JADX WARNING: Removed duplicated region for block: B:47:0x012d  */
        /* JADX WARNING: Removed duplicated region for block: B:55:0x0153  */
        /* JADX WARNING: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
        @Override // m0.h.b.j.b
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void a(java.lang.Object r6, m0.h.b.j.e r7) {
            /*
            // Method dump skipped, instructions count: 345
            */
            throw new UnsupportedOperationException("Method not decompiled: m0.h.b.q.a.b.a(java.lang.Object, java.lang.Object):void");
        }
    }

    public static final class c implements d<C0091a> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // m0.h.b.j.b
        public final void a(Object obj, e eVar) {
            eVar.f("messaging_client_event", ((C0091a) obj).a);
        }
    }

    public a(String str, Intent intent) {
        m0.g.a.a.c.f(str, "evenType must be non-null");
        this.a = str;
        m0.g.a.a.c.i(intent, "intent must be non-null");
        this.b = intent;
    }
}
