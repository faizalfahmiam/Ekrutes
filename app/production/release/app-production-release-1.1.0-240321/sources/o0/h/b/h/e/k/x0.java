package o0.h.b.h.e.k;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import o0.h.a.a.a;
import o0.h.a.b.b.p.d;
import o0.h.a.b.h.h;
import o0.h.a.b.h.i;
import o0.h.b.h.e.l.b;
import o0.h.b.h.e.m.v;
import o0.h.b.h.e.o.g;
import o0.h.b.h.e.r.c;

public class x0 {
    public final j0 a;
    public final g b;
    public final c c;
    public final b d;
    public final z0 e;
    public String f;

    public x0(j0 j0Var, g gVar, c cVar, b bVar, z0 z0Var) {
        this.a = j0Var;
        this.b = gVar;
        this.c = cVar;
        this.d = bVar;
        this.e = z0Var;
    }

    public h<Void> a(Executor executor, n0 n0Var) {
        v.e eVar = v.e.NATIVE;
        o0.h.b.h.e.b bVar = o0.h.b.h.e.b.a;
        if (n0Var == n0.NONE) {
            bVar.b("Send via DataTransport disabled. Removing DataTransport reports.");
            this.b.b();
            return d.d(null);
        }
        g gVar = this.b;
        List<File> e2 = gVar.e();
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(((ArrayList) e2).size());
        Iterator it = ((ArrayList) gVar.e()).iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            try {
                arrayList.add(new c(g.i.f(g.j(file)), file.getName()));
            } catch (IOException e3) {
                bVar.c("Could not load report file " + file + "; deleting", e3);
                file.delete();
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            k0 k0Var = (k0) it2.next();
            v a2 = k0Var.a();
            if ((a2.h() != null ? v.e.JAVA : a2.e() != null ? eVar : v.e.INCOMPLETE) != eVar || n0Var == n0.ALL) {
                c cVar = this.c;
                Objects.requireNonNull(cVar);
                v a3 = k0Var.a();
                i iVar = new i();
                cVar.a.b(new a(null, a3, o0.h.a.a.d.HIGHEST), new o0.h.b.h.e.r.a(iVar, k0Var));
                arrayList2.add(iVar.a.f(executor, new v0(this)));
            } else {
                bVar.b("Send native reports via DataTransport disabled. Removing DataTransport reports.");
                this.b.c(k0Var.b());
            }
        }
        return d.k(arrayList2);
    }
}
