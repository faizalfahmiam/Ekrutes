package x0.a.j;

import java.util.ArrayList;
import x0.a.m.g.g;
import x0.a.m.h.b;
import x0.a.m.h.d;

public final class a implements b, x0.a.m.a.a {
    public d<b> f;
    public volatile boolean g;

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0046 A[DONT_GENERATE] */
    @Override // x0.a.m.a.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean a(x0.a.j.b r8) {
        /*
            r7 = this;
            java.lang.String r0 = "disposables is null"
            java.util.Objects.requireNonNull(r8, r0)
            boolean r0 = r7.g
            r1 = 0
            if (r0 == 0) goto L_0x000b
            return r1
        L_0x000b:
            monitor-enter(r7)
            boolean r0 = r7.g     // Catch:{ all -> 0x004a }
            if (r0 == 0) goto L_0x0012
            monitor-exit(r7)     // Catch:{ all -> 0x004a }
            return r1
        L_0x0012:
            x0.a.m.h.d<x0.a.j.b> r0 = r7.f     // Catch:{ all -> 0x004a }
            if (r0 == 0) goto L_0x0048
            T[] r2 = r0.d     // Catch:{ all -> 0x004a }
            int r3 = r0.a     // Catch:{ all -> 0x004a }
            int r4 = r8.hashCode()     // Catch:{ all -> 0x004a }
            int r4 = x0.a.m.h.d.b(r4)     // Catch:{ all -> 0x004a }
            r4 = r4 & r3
            r5 = r2[r4]     // Catch:{ all -> 0x004a }
            r6 = 1
            if (r5 != 0) goto L_0x002a
        L_0x0028:
            r8 = 0
            goto L_0x0043
        L_0x002a:
            boolean r5 = r5.equals(r8)     // Catch:{ all -> 0x004a }
            if (r5 == 0) goto L_0x0035
        L_0x0030:
            r0.c(r4, r2, r3)     // Catch:{ all -> 0x004a }
            r8 = 1
            goto L_0x0043
        L_0x0035:
            int r4 = r4 + r6
            r4 = r4 & r3
            r5 = r2[r4]     // Catch:{ all -> 0x004a }
            if (r5 != 0) goto L_0x003c
            goto L_0x0028
        L_0x003c:
            boolean r5 = r5.equals(r8)     // Catch:{ all -> 0x004a }
            if (r5 == 0) goto L_0x0035
            goto L_0x0030
        L_0x0043:
            if (r8 != 0) goto L_0x0046
            goto L_0x0048
        L_0x0046:
            monitor-exit(r7)     // Catch:{ all -> 0x004a }
            return r6
        L_0x0048:
            monitor-exit(r7)     // Catch:{ all -> 0x004a }
            return r1
        L_0x004a:
            r8 = move-exception
            monitor-exit(r7)     // Catch:{ all -> 0x004a }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.a.j.a.a(x0.a.j.b):boolean");
    }

    @Override // x0.a.m.a.a
    public boolean b(b bVar) {
        if (!a(bVar)) {
            return false;
        }
        ((g) bVar).f();
        return true;
    }

    @Override // x0.a.m.a.a
    public boolean c(b bVar) {
        if (!this.g) {
            synchronized (this) {
                if (!this.g) {
                    d<b> dVar = this.f;
                    if (dVar == null) {
                        dVar = new d<>();
                        this.f = dVar;
                    }
                    dVar.a(bVar);
                    return true;
                }
            }
        }
        bVar.f();
        return false;
    }

    public void d(d<b> dVar) {
        if (dVar != null) {
            ArrayList arrayList = null;
            T[] tArr = dVar.d;
            for (T t : tArr) {
                if (t instanceof b) {
                    try {
                        t.f();
                    } catch (Throwable th) {
                        o0.k.a.a.U2(th);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(th);
                    }
                }
            }
            if (arrayList == null) {
                return;
            }
            if (arrayList.size() == 1) {
                throw b.a((Throwable) arrayList.get(0));
            }
            throw new x0.a.k.a(arrayList);
        }
    }

    @Override // x0.a.j.b
    public void f() {
        if (!this.g) {
            synchronized (this) {
                if (!this.g) {
                    this.g = true;
                    d<b> dVar = this.f;
                    this.f = null;
                    d(dVar);
                }
            }
        }
    }
}
