package m0.h.c.a0.z;

import m0.h.c.c0.c;
import m0.h.c.i;
import m0.h.c.l;
import m0.h.c.t;
import m0.h.c.u;
import m0.h.c.x;
import m0.h.c.y;

public final class m<T> extends x<T> {
    public final u<T> a;
    public final m0.h.c.m<T> b;
    public final i c;
    public final m0.h.c.b0.a<T> d;
    public final m<T>.b e = new b(this, null);
    public x<T> f;

    public final class b implements t, l {
        public b(m mVar, a aVar) {
        }
    }

    public m(u<T> uVar, m0.h.c.m<T> mVar, i iVar, m0.h.c.b0.a<T> aVar, y yVar) {
        this.a = uVar;
        this.b = mVar;
        this.c = iVar;
        this.d = aVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0028, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002e, code lost:
        throw new m0.h.c.v(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002f, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0035, code lost:
        throw new m0.h.c.o(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0036, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x003c, code lost:
        throw new m0.h.c.v(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x003d, code lost:
        r4 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x003e, code lost:
        r0 = true;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0028 A[ExcHandler: NumberFormatException (r4v8 'e' java.lang.NumberFormatException A[CUSTOM_DECLARE]), Splitter:B:7:0x0019] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x002f A[ExcHandler: IOException (r4v7 'e' java.io.IOException A[CUSTOM_DECLARE]), Splitter:B:7:0x0019] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0036 A[ExcHandler: d (r4v6 'e' m0.h.c.c0.d A[CUSTOM_DECLARE]), Splitter:B:7:0x0019] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x004a A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x004b  */
    @Override // m0.h.c.x
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public T a(m0.h.c.c0.a r4) {
        /*
            r3 = this;
            m0.h.c.m<T> r0 = r3.b
            r1 = 0
            if (r0 != 0) goto L_0x0019
            m0.h.c.x<T> r0 = r3.f
            if (r0 == 0) goto L_0x000a
            goto L_0x0014
        L_0x000a:
            m0.h.c.i r0 = r3.c
            m0.h.c.b0.a<T> r2 = r3.d
            m0.h.c.x r0 = r0.c(r1, r2)
            r3.f = r0
        L_0x0014:
            java.lang.Object r4 = r0.a(r4)
            return r4
        L_0x0019:
            r4.g0()     // Catch:{ EOFException -> 0x003d, d -> 0x0036, IOException -> 0x002f, NumberFormatException -> 0x0028 }
            r0 = 0
            m0.h.c.x<m0.h.c.n> r2 = m0.h.c.a0.z.o.X     // Catch:{ EOFException -> 0x0026, d -> 0x0036, IOException -> 0x002f, NumberFormatException -> 0x0028 }
            java.lang.Object r4 = r2.a(r4)     // Catch:{ EOFException -> 0x0026, d -> 0x0036, IOException -> 0x002f, NumberFormatException -> 0x0028 }
            m0.h.c.n r4 = (m0.h.c.n) r4     // Catch:{ EOFException -> 0x0026, d -> 0x0036, IOException -> 0x002f, NumberFormatException -> 0x0028 }
            goto L_0x0043
        L_0x0026:
            r4 = move-exception
            goto L_0x003f
        L_0x0028:
            r4 = move-exception
            m0.h.c.v r0 = new m0.h.c.v
            r0.<init>(r4)
            throw r0
        L_0x002f:
            r4 = move-exception
            m0.h.c.o r0 = new m0.h.c.o
            r0.<init>(r4)
            throw r0
        L_0x0036:
            r4 = move-exception
            m0.h.c.v r0 = new m0.h.c.v
            r0.<init>(r4)
            throw r0
        L_0x003d:
            r4 = move-exception
            r0 = 1
        L_0x003f:
            if (r0 == 0) goto L_0x0058
            m0.h.c.p r4 = m0.h.c.p.a
        L_0x0043:
            java.util.Objects.requireNonNull(r4)
            boolean r0 = r4 instanceof m0.h.c.p
            if (r0 == 0) goto L_0x004b
            return r1
        L_0x004b:
            m0.h.c.m<T> r0 = r3.b
            m0.h.c.b0.a<T> r1 = r3.d
            java.lang.reflect.Type r1 = r1.b
            m0.h.c.a0.z.m<T>$b r2 = r3.e
            java.lang.Object r4 = r0.a(r4, r1, r2)
            return r4
        L_0x0058:
            m0.h.c.v r0 = new m0.h.c.v
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.c.a0.z.m.a(m0.h.c.c0.a):java.lang.Object");
    }

    @Override // m0.h.c.x
    public void b(c cVar, T t) {
        u<T> uVar = this.a;
        if (uVar == null) {
            x<T> xVar = this.f;
            if (xVar == null) {
                xVar = this.c.c(null, this.d);
                this.f = xVar;
            }
            xVar.b(cVar, t);
        } else if (t == null) {
            cVar.N();
        } else {
            o.X.b(cVar, uVar.a(t, this.d.b, this.e));
        }
    }
}
