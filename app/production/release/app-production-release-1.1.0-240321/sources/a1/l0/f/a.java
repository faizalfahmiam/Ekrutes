package a1.l0.f;

import a1.a0;
import a1.d0;
import a1.f;
import a1.g0;
import a1.l0.g.d;
import a1.l0.g.g;
import a1.s;
import a1.x;
import java.io.IOException;
import p0.z.c.i;

public final class a implements x {
    public static final a a = new a();

    @Override // a1.x
    public g0 a(x.a aVar) {
        g gVar = (g) aVar;
        d0 d0Var = gVar.f;
        l lVar = gVar.c;
        boolean z = true;
        boolean z2 = !i.a(d0Var.c, "GET");
        synchronized (lVar.a) {
            if (!lVar.m) {
                if (lVar.h != null) {
                    z = false;
                }
                if (!z) {
                    throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()".toString());
                }
            } else {
                throw new IllegalStateException("released".toString());
            }
        }
        d dVar = lVar.f;
        if (dVar != null) {
            a0 a0Var = lVar.n;
            if (a0Var != null) {
                try {
                    d g = dVar.b(gVar.h, gVar.i, gVar.j, a0Var.G, a0Var.k, z2).g(a0Var, aVar);
                    f fVar = lVar.o;
                    s sVar = lVar.b;
                    d dVar2 = lVar.f;
                    if (dVar2 != null) {
                        c cVar = new c(lVar, fVar, sVar, dVar2, g);
                        synchronized (lVar.a) {
                            lVar.h = cVar;
                            lVar.i = false;
                            lVar.j = false;
                        }
                        return gVar.e(d0Var, lVar, cVar);
                    }
                    i.e();
                    throw null;
                } catch (j e) {
                    dVar.e();
                    throw e;
                } catch (IOException e2) {
                    dVar.e();
                    throw new j(e2);
                }
            } else {
                i.f("client");
                throw null;
            }
        } else {
            i.e();
            throw null;
        }
    }
}
