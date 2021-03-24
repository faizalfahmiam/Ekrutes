package m0.h.a.b.e.e;

public final class d5 extends y4 {
    public d5(b5 b5Var) {
        super(null);
    }

    public static <E> o4<E> c(Object obj, long j) {
        return (o4) z6.r(obj, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    @Override // m0.h.a.b.e.e.y4
    public final <E> void a(Object obj, Object obj2, long j) {
        o4<E> c = c(obj, j);
        o4<E> c2 = c(obj2, j);
        int size = c.size();
        int size2 = c2.size();
        o4<E> o4Var = c;
        o4Var = c;
        if (size > 0 && size2 > 0) {
            boolean a = c.a();
            o4<E> o4Var2 = c;
            if (!a) {
                o4Var2 = c.c(size2 + size);
            }
            o4Var2.addAll(c2);
            o4Var = o4Var2;
        }
        if (size > 0) {
            c2 = o4Var;
        }
        z6.f(obj, j, c2);
    }

    @Override // m0.h.a.b.e.e.y4
    public final void b(Object obj, long j) {
        c(obj, j).b();
    }
}
