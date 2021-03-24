package m0.h.a.b.e.e;

import java.util.Arrays;
import java.util.Objects;

public final class v6 extends t6<s6, s6> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // m0.h.a.b.e.e.t6
    public final /* synthetic */ s6 a() {
        return s6.c();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, long] */
    @Override // m0.h.a.b.e.e.t6
    public final /* synthetic */ void b(s6 s6Var, int i, long j) {
        s6Var.a(i << 3, Long.valueOf(j));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, m0.h.a.b.e.e.l7] */
    @Override // m0.h.a.b.e.e.t6
    public final /* synthetic */ void c(s6 s6Var, l7 l7Var) {
        s6Var.d(l7Var);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // m0.h.a.b.e.e.t6
    public final void d(Object obj, s6 s6Var) {
        ((g4) obj).zzb = s6Var;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // m0.h.a.b.e.e.t6
    public final /* synthetic */ s6 e(Object obj) {
        return ((g4) obj).zzb;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, m0.h.a.b.e.e.l7] */
    @Override // m0.h.a.b.e.e.t6
    public final void f(s6 s6Var, l7 l7Var) {
        s6 s6Var2 = s6Var;
        Objects.requireNonNull(s6Var2);
        Objects.requireNonNull(l7Var);
        for (int i = 0; i < s6Var2.a; i++) {
            ((p3) l7Var).c(s6Var2.b[i] >>> 3, s6Var2.c[i]);
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // m0.h.a.b.e.e.t6
    public final s6 g(s6 s6Var, s6 s6Var2) {
        s6 s6Var3 = s6Var;
        s6 s6Var4 = s6Var2;
        if (s6Var4.equals(s6.f)) {
            return s6Var3;
        }
        int i = s6Var3.a + s6Var4.a;
        int[] copyOf = Arrays.copyOf(s6Var3.b, i);
        System.arraycopy(s6Var4.b, 0, copyOf, s6Var3.a, s6Var4.a);
        Object[] copyOf2 = Arrays.copyOf(s6Var3.c, i);
        System.arraycopy(s6Var4.c, 0, copyOf2, s6Var3.a, s6Var4.a);
        return new s6(i, copyOf, copyOf2, true);
    }

    @Override // m0.h.a.b.e.e.t6
    public final void h(Object obj) {
        ((g4) obj).zzb.e = false;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // m0.h.a.b.e.e.t6
    public final int i(s6 s6Var) {
        s6 s6Var2 = s6Var;
        int i = s6Var2.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < s6Var2.a; i3++) {
            int M = n3.M(2, s6Var2.b[i3] >>> 3);
            i2 += n3.w(3, (g3) s6Var2.c[i3]) + M + (n3.D(1) << 1);
        }
        s6Var2.d = i2;
        return i2;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // m0.h.a.b.e.e.t6
    public final /* synthetic */ int j(s6 s6Var) {
        return s6Var.e();
    }
}
