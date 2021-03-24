package b1;

import javax.annotation.Nullable;
import q0.a.e;
import y0.f;
import y0.h0;

public abstract class m<ResponseT, ReturnT> extends d0<ReturnT> {
    public final z a;
    public final f.a b;
    public final j<h0, ResponseT> c;

    public static final class a<ResponseT, ReturnT> extends m<ResponseT, ReturnT> {
        public final c<ResponseT, ReturnT> d;

        public a(z zVar, f.a aVar, j<h0, ResponseT> jVar, c<ResponseT, ReturnT> cVar) {
            super(zVar, aVar, jVar);
            this.d = cVar;
        }

        @Override // b1.m
        public ReturnT c(b<ResponseT> bVar, Object[] objArr) {
            return this.d.b(bVar);
        }
    }

    public static final class b<ResponseT> extends m<ResponseT, Object> {
        public final c<ResponseT, b<ResponseT>> d;

        public b(z zVar, f.a aVar, j<h0, ResponseT> jVar, c<ResponseT, b<ResponseT>> cVar, boolean z) {
            super(zVar, aVar, jVar);
            this.d = cVar;
        }

        @Override // b1.m
        public Object c(b<ResponseT> bVar, Object[] objArr) {
            b<ResponseT> b = this.d.b(bVar);
            e eVar = new e(m0.k.a.a.s1((n0.x.c) objArr[objArr.length - 1]), 1);
            eVar.n(new o(b));
            b.N(new p(eVar));
            return eVar.m();
        }
    }

    public static final class c<ResponseT> extends m<ResponseT, Object> {
        public final c<ResponseT, b<ResponseT>> d;

        public c(z zVar, f.a aVar, j<h0, ResponseT> jVar, c<ResponseT, b<ResponseT>> cVar) {
            super(zVar, aVar, jVar);
            this.d = cVar;
        }

        @Override // b1.m
        public Object c(b<ResponseT> bVar, Object[] objArr) {
            b<ResponseT> b = this.d.b(bVar);
            e eVar = new e(m0.k.a.a.s1((n0.x.c) objArr[objArr.length - 1]), 1);
            eVar.n(new q(b));
            b.N(new r(eVar));
            return eVar.m();
        }
    }

    public m(z zVar, f.a aVar, j<h0, ResponseT> jVar) {
        this.a = zVar;
        this.b = aVar;
        this.c = jVar;
    }

    @Override // b1.d0
    @Nullable
    public final ReturnT a(Object[] objArr) {
        return c(new s(this.a, objArr, this.b, this.c), objArr);
    }

    @Nullable
    public abstract ReturnT c(b<ResponseT> bVar, Object[] objArr);
}
