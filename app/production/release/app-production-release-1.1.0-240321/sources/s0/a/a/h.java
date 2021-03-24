package s0.a.a;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p0.q;
import p0.z.c.i;

public class h {
    public static final AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_next");
    public static final AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_prev");
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_removedRef");
    public volatile Object _next = this;
    public volatile Object _prev = this;
    private volatile Object _removedRef = null;

    public static abstract class a extends c<h> {
        public h b;
        public final h c;

        public a(h hVar) {
            this.c = hVar;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // s0.a.a.c
        public void b(h hVar, Object obj) {
            h hVar2 = hVar;
            boolean z = obj == null;
            h hVar3 = z ? this.c : this.b;
            if (hVar3 != null && h.f.compareAndSet(hVar2, this, hVar3) && z) {
                h hVar4 = this.c;
                h hVar5 = this.b;
                if (hVar5 != null) {
                    hVar4.e(hVar5);
                } else {
                    i.e();
                    throw null;
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x003c, code lost:
        if (s0.a.a.h.f.compareAndSet(r2, r1, ((s0.a.a.j) r3).a) != false) goto L_0x003f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final s0.a.a.h d(s0.a.a.i r7) {
        /*
            r6 = this;
        L_0x0000:
            java.lang.Object r7 = r6._prev
            s0.a.a.h r7 = (s0.a.a.h) r7
            r0 = 0
            r1 = r7
        L_0x0006:
            r2 = r0
        L_0x0007:
            java.lang.Object r3 = r1._next
            if (r3 != r6) goto L_0x0018
            if (r7 != r1) goto L_0x000e
            return r1
        L_0x000e:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = s0.a.a.h.g
            boolean r7 = r0.compareAndSet(r6, r7, r1)
            if (r7 != 0) goto L_0x0017
            goto L_0x0000
        L_0x0017:
            return r1
        L_0x0018:
            boolean r4 = r6.m()
            if (r4 == 0) goto L_0x001f
            return r0
        L_0x001f:
            if (r3 != 0) goto L_0x0022
            return r1
        L_0x0022:
            boolean r4 = r3 instanceof s0.a.a.i
            if (r4 == 0) goto L_0x002c
            s0.a.a.i r3 = (s0.a.a.i) r3
            r3.a(r1)
            goto L_0x0000
        L_0x002c:
            boolean r4 = r3 instanceof s0.a.a.j
            if (r4 == 0) goto L_0x0046
            if (r2 == 0) goto L_0x0041
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = s0.a.a.h.f
            s0.a.a.j r3 = (s0.a.a.j) r3
            s0.a.a.h r3 = r3.a
            boolean r1 = r4.compareAndSet(r2, r1, r3)
            if (r1 != 0) goto L_0x003f
            goto L_0x0000
        L_0x003f:
            r1 = r2
            goto L_0x0006
        L_0x0041:
            java.lang.Object r1 = r1._prev
            s0.a.a.h r1 = (s0.a.a.h) r1
            goto L_0x0007
        L_0x0046:
            if (r3 == 0) goto L_0x004f
            r2 = r3
            s0.a.a.h r2 = (s0.a.a.h) r2
            r5 = r2
            r2 = r1
            r1 = r5
            goto L_0x0007
        L_0x004f:
            p0.q r7 = new p0.q
        */
        //  java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
        /*
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.a.a.h.d(s0.a.a.i):s0.a.a.h");
    }

    public final void e(h hVar) {
        h hVar2;
        do {
            hVar2 = (h) hVar._prev;
            if (j() != hVar) {
                return;
            }
        } while (!g.compareAndSet(hVar, hVar2, this));
        if (m()) {
            hVar.d(null);
        }
    }

    public final Object j() {
        while (true) {
            Object obj = this._next;
            if (!(obj instanceof i)) {
                return obj;
            }
            ((i) obj).a(this);
        }
    }

    public final h k() {
        h hVar;
        Object j = j();
        j jVar = (j) (!(j instanceof j) ? null : j);
        if (jVar != null && (hVar = jVar.a) != null) {
            return hVar;
        }
        if (j != null) {
            return (h) j;
        }
        throw new q("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }

    public final h l() {
        h d = d(null);
        if (d == null) {
            Object obj = this._prev;
            while (true) {
                d = (h) obj;
                if (!d.m()) {
                    break;
                }
                obj = d._prev;
            }
        }
        return d;
    }

    public boolean m() {
        return j() instanceof j;
    }

    public boolean n() {
        h hVar;
        while (true) {
            Object j = j();
            if (j instanceof j) {
                hVar = ((j) j).a;
                break;
            } else if (j == this) {
                hVar = (h) j;
                break;
            } else if (j != null) {
                h hVar2 = (h) j;
                j jVar = (j) hVar2._removedRef;
                if (jVar == null) {
                    jVar = new j(hVar2);
                    h.lazySet(hVar2, jVar);
                }
                if (f.compareAndSet(this, j, jVar)) {
                    hVar = null;
                    hVar2.d(null);
                    break;
                }
            } else {
                throw new q("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        }
        return hVar == null;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + Integer.toHexString(System.identityHashCode(this));
    }
}
