package s0.a;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p0.a.a.a.u0.m.o1.c;
import p0.t;
import p0.x.e;
import p0.z.b.l;
import p0.z.b.p;
import s0.a.a.g;
import s0.a.a.h;
import s0.a.a.i;

public class g0 implements c0 {
    public static final AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(g0.class, Object.class, "_state");
    private volatile Object _state;

    public static final class a implements y {
        public volatile Object _exceptionsHolder;
        public volatile int _isCompleting;
        public volatile Object _rootCause;
        public final i0 f;

        @Override // s0.a.y
        public boolean a() {
            return ((Throwable) this._rootCause) == null;
        }

        public final boolean b() {
            return ((Throwable) this._rootCause) != null;
        }

        @Override // s0.a.y
        public i0 c() {
            return this.f;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: java.lang.StringBuilder */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.String toString() {
            /*
                r2 = this;
                java.lang.String r0 = "Finishing[cancelling="
                java.lang.StringBuilder r0 = o0.b.a.a.a.s(r0)
                boolean r1 = r2.b()
                r0.append(r1)
                java.lang.String r1 = ", completing="
                r0.append(r1)
                int r1 = r2._isCompleting
                r0.append(r1)
                java.lang.String r1 = ", rootCause="
                r0.append(r1)
                java.lang.Object r1 = r2._rootCause
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                r0.append(r1)
                java.lang.String r1 = ", exceptions="
                r0.append(r1)
                java.lang.Object r1 = r2._exceptionsHolder
                r0.append(r1)
                java.lang.String r1 = ", list="
                r0.append(r1)
                s0.a.i0 r1 = r2.f
                r0.append(r1)
                r1 = 93
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: s0.a.g0.a.toString():java.lang.String");
        }
    }

    public static final class b extends h.a {
        public final /* synthetic */ g0 d;
        public final /* synthetic */ Object e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(h hVar, h hVar2, g0 g0Var, Object obj) {
            super(hVar2);
            this.d = g0Var;
            this.e = obj;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // s0.a.a.c
        public Object c(h hVar) {
            if (this.d.g() == this.e) {
                return null;
            }
            return g.a;
        }
    }

    @Override // s0.a.c0
    public boolean a() {
        Object g = g();
        return (g instanceof y) && ((y) g).a();
    }

    public final boolean b(Object obj, i0 i0Var, f0<?> f0Var) {
        char c;
        b bVar = new b(f0Var, f0Var, this, obj);
        do {
            h l = i0Var.l();
            h.g.lazySet(f0Var, l);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h.f;
            atomicReferenceFieldUpdater.lazySet(f0Var, i0Var);
            bVar.b = i0Var;
            c = !atomicReferenceFieldUpdater.compareAndSet(l, i0Var, bVar) ? 0 : bVar.a(l) == null ? (char) 1 : 2;
            if (c == 1) {
                return true;
            }
        } while (c != 2);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [s0.a.x] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // s0.a.c0
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final s0.a.v d(boolean r8, boolean r9, p0.z.b.l<? super java.lang.Throwable, p0.t> r10) {
        /*
        // Method dump skipped, instructions count: 182
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.a.g0.d(boolean, boolean, p0.z.b.l):s0.a.v");
    }

    @Override // s0.a.c0
    public final CancellationException e() {
        Object g = g();
        if (g instanceof a) {
            Throwable th = (Throwable) ((a) g)._rootCause;
            if (th != null) {
                return k(th, g0.class.getSimpleName() + " is cancelling");
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        } else if (g instanceof y) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        } else if (g instanceof i) {
            return k(((i) g).a, null);
        } else {
            return new d0(g0.class.getSimpleName() + " has completed normally", null, this);
        }
    }

    @Override // p0.x.e
    public <R> R fold(R r, p<? super R, ? super e.a, ? extends R> pVar) {
        return (R) e.a.C0207a.a(this, r, pVar);
    }

    public final Object g() {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof i)) {
                return obj;
            }
            ((i) obj).a(this);
        }
    }

    @Override // p0.x.e.a, p0.x.e
    public <E extends e.a> E get(e.b<E> bVar) {
        return (E) e.a.C0207a.b(this, bVar);
    }

    @Override // p0.x.e.a
    public final e.b<?> getKey() {
        return c0.e;
    }

    public final f0<?> h(l<? super Throwable, t> lVar, boolean z) {
        f0<?> f0Var;
        f0<?> f0Var2 = null;
        if (z) {
            if (lVar instanceof e0) {
                f0Var2 = lVar;
            }
            f0Var = (e0) f0Var2;
            if (f0Var == null) {
                return new a0(this, lVar);
            }
        } else {
            if (lVar instanceof f0) {
                f0Var2 = lVar;
            }
            f0Var = f0Var2;
            if (f0Var == null) {
                return new b0(this, lVar);
            }
        }
        boolean z2 = r.a;
        return f0Var;
    }

    public final void i(f0<?> f0Var) {
        i0 i0Var = new i0();
        h.g.lazySet(i0Var, f0Var);
        h.f.lazySet(i0Var, f0Var);
        while (true) {
            if (f0Var.j() == f0Var) {
                if (h.f.compareAndSet(f0Var, f0Var, i0Var)) {
                    i0Var.e(f0Var);
                    break;
                }
            } else {
                break;
            }
        }
        f.compareAndSet(this, f0Var, f0Var.k());
    }

    public final String j(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (aVar.b()) {
                return "Cancelling";
            }
            return aVar._isCompleting != 0 ? "Completing" : "Active";
        } else if (!(obj instanceof y)) {
            return obj instanceof i ? "Cancelled" : "Completed";
        } else {
            if (((y) obj).a()) {
                return "Active";
            }
            return "New";
        }
    }

    public final CancellationException k(Throwable th, String str) {
        CancellationException cancellationException = (CancellationException) (!(th instanceof CancellationException) ? null : th);
        if (cancellationException == null) {
            if (str == null) {
                str = "Job was cancelled";
            }
            cancellationException = new d0(str, th, this);
        }
        return cancellationException;
    }

    @Override // p0.x.e
    public e minusKey(e.b<?> bVar) {
        return e.a.C0207a.c(this, bVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001b, code lost:
        if (s0.a.g0.f.compareAndSet(r6, r0, s0.a.h0.f) == false) goto L_0x0033;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002d, code lost:
        if (s0.a.g0.f.compareAndSet(r6, r0, ((s0.a.x) r0).f) == false) goto L_0x0033;
     */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0035 A[ADDED_TO_REGION, LOOP:0: B:0:0x0000->B:13:0x0035, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0039 A[SYNTHETIC] */
    @Override // s0.a.c0
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean start() {
        /*
            r6 = this;
        L_0x0000:
            java.lang.Object r0 = r6.g()
            boolean r1 = r0 instanceof s0.a.w
            r2 = -1
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L_0x001e
            r1 = r0
            s0.a.w r1 = (s0.a.w) r1
            boolean r1 = r1.f
            if (r1 == 0) goto L_0x0013
            goto L_0x0032
        L_0x0013:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = s0.a.g0.f
            s0.a.w r5 = s0.a.h0.f
            boolean r0 = r1.compareAndSet(r6, r0, r5)
            if (r0 != 0) goto L_0x0030
            goto L_0x0033
        L_0x001e:
            boolean r1 = r0 instanceof s0.a.x
            if (r1 == 0) goto L_0x0032
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = s0.a.g0.f
            r5 = r0
            s0.a.x r5 = (s0.a.x) r5
            s0.a.i0 r5 = r5.f
            boolean r0 = r1.compareAndSet(r6, r0, r5)
            if (r0 != 0) goto L_0x0030
            goto L_0x0033
        L_0x0030:
            r2 = 1
            goto L_0x0033
        L_0x0032:
            r2 = 0
        L_0x0033:
            if (r2 == 0) goto L_0x0039
            if (r2 == r4) goto L_0x0038
            goto L_0x0000
        L_0x0038:
            return r4
        L_0x0039:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.a.g0.start():boolean");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(g0.class.getSimpleName() + '{' + j(g()) + '}');
        sb.append('@');
        sb.append(c.G(this));
        return sb.toString();
    }
}
