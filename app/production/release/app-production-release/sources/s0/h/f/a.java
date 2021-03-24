package s0.h.f;

public final class a {
    public boolean a;
    public AbstractC0214a b;
    public boolean c;

    /* renamed from: s0.h.f.a$a  reason: collision with other inner class name */
    public interface AbstractC0214a {
        void a();
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:1:0x0001 */
    /* JADX WARNING: Removed duplicated region for block: B:1:0x0001 A[LOOP:0: B:1:0x0001->B:20:0x0001, LOOP_START, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(s0.h.f.a.AbstractC0214a r2) {
        /*
            r1 = this;
            monitor-enter(r1)
        L_0x0001:
            boolean r0 = r1.c     // Catch:{ all -> 0x001c }
            if (r0 == 0) goto L_0x0009
            r1.wait()     // Catch:{ InterruptedException -> 0x0001 }
            goto L_0x0001
        L_0x0009:
            s0.h.f.a$a r0 = r1.b
            if (r0 != r2) goto L_0x000f
            monitor-exit(r1)
            return
        L_0x000f:
            r1.b = r2
            boolean r0 = r1.a
            if (r0 == 0) goto L_0x001a
            monitor-exit(r1)
            r2.a()
            return
        L_0x001a:
            monitor-exit(r1)
            return
        L_0x001c:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.h.f.a.a(s0.h.f.a$a):void");
    }
}
