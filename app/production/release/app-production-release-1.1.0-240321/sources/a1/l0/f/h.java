package a1.l0.f;

import a1.j0;
import a1.l0.e.b;
import a1.l0.e.c;
import a1.l0.f.l;
import a1.l0.k.g;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.Proxy;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p0.z.c.i;

public final class h {
    public final long a;
    public final b b;
    public final a c;
    public final ArrayDeque<g> d;
    public final i e;
    public final int f;

    public static final class a extends a1.l0.e.a {
        public final /* synthetic */ h e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(h hVar, String str) {
            super(str, true);
            this.e = hVar;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:25:0x0063, code lost:
            if (r9 == null) goto L_0x006f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x0065, code lost:
            a1.l0.c.e(r9.j());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x006f, code lost:
            p0.z.c.i.e();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x0072, code lost:
            throw null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:37:?, code lost:
            return 0;
         */
        @Override // a1.l0.e.a
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public long a() {
            /*
            // Method dump skipped, instructions count: 118
            */
            throw new UnsupportedOperationException("Method not decompiled: a1.l0.f.h.a.a():long");
        }
    }

    public h(c cVar, int i, long j, TimeUnit timeUnit) {
        if (cVar != null) {
            this.f = i;
            this.a = timeUnit.toNanos(j);
            this.b = cVar.f();
            this.c = new a(this, "OkHttp ConnectionPool");
            this.d = new ArrayDeque<>();
            this.e = new i();
            if (!(j > 0)) {
                throw new IllegalArgumentException(o0.b.a.a.a.e("keepAliveDuration <= 0: ", j).toString());
            }
            return;
        }
        i.f("taskRunner");
        throw null;
    }

    public final void a(j0 j0Var, IOException iOException) {
        if (j0Var != null) {
            if (j0Var.b.type() != Proxy.Type.DIRECT) {
                a1.a aVar = j0Var.a;
                aVar.k.connectFailed(aVar.a.j(), j0Var.b.address(), iOException);
            }
            i iVar = this.e;
            synchronized (iVar) {
                iVar.a.add(j0Var);
            }
            return;
        }
        i.f("failedRoute");
        throw null;
    }

    public final int b(g gVar, long j) {
        List<Reference<l>> list = gVar.n;
        int i = 0;
        while (i < list.size()) {
            Reference<l> reference = list.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                StringBuilder s = o0.b.a.a.a.s("A connection to ");
                s.append(gVar.q.a.a);
                s.append(" was leaked. ");
                s.append("Did you forget to close a response body?");
                String sb = s.toString();
                g.a aVar = g.c;
                g.a.m(sb, ((l.a) reference).a);
                list.remove(i);
                gVar.i = true;
                if (list.isEmpty()) {
                    gVar.o = j - this.a;
                    return 0;
                }
            }
        }
        return list.size();
    }

    /* JADX WARNING: Removed duplicated region for block: B:46:0x00b5 A[Catch:{ SSLPeerUnverifiedException -> 0x00f0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x00ec A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean c(a1.a r10, a1.l0.f.l r11, java.util.List<a1.j0> r12, boolean r13) {
        /*
        // Method dump skipped, instructions count: 266
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.l0.f.h.c(a1.a, a1.l0.f.l, java.util.List, boolean):boolean");
    }
}
