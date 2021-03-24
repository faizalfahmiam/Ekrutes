package n0.a.a.a.u0.d.b;

import n0.a.a.a.u0.b.n0;
import n0.a.a.a.u0.e.a0.a;
import n0.a.a.a.u0.e.l;
import n0.a.a.a.u0.e.z.c;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.h.h;
import n0.a.a.a.u0.j.v.b;
import n0.a.a.a.u0.k.b.g0.f;
import n0.a.a.a.u0.k.b.r;
import n0.z.c.i;

public final class g implements f {
    public final b b;
    public final b c;
    public final l d;

    public g(l lVar, l lVar2, c cVar, r<n0.a.a.a.u0.e.a0.b.f> rVar, boolean z) {
        b bVar = null;
        if (lVar2 == null) {
            i.f("packageProto");
            throw null;
        } else if (cVar != null) {
            b b2 = b.b(lVar.c());
            i.b(b2, "JvmClassName.byClassId(kotlinClass.classId)");
            String a = lVar.a().a();
            if (a != null) {
                if (a.length() > 0) {
                    bVar = b.d(a);
                }
            }
            this.b = b2;
            this.c = bVar;
            this.d = lVar;
            h.f<l, Integer> fVar = a.l;
            i.b(fVar, "JvmProtoBuf.packageModuleName");
            Integer num = (Integer) m0.k.a.a.E0(lVar2, fVar);
            if (num != null) {
                ((n0.a.a.a.u0.e.a0.b.g) cVar).a(num.intValue());
            }
        } else {
            i.f("nameResolver");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.b.m0
    public n0 a() {
        n0 n0Var = n0.a;
        i.b(n0Var, "SourceFile.NO_SOURCE_FILE");
        return n0Var;
    }

    @Override // n0.a.a.a.u0.k.b.g0.f
    public String c() {
        StringBuilder s = m0.b.a.a.a.s("Class '");
        s.append(d().b().b());
        s.append('\'');
        return s.toString();
    }

    public final n0.a.a.a.u0.f.a d() {
        n0.a.a.a.u0.f.b bVar;
        b bVar2 = this.b;
        int lastIndexOf = bVar2.a.lastIndexOf("/");
        if (lastIndexOf == -1) {
            bVar = n0.a.a.a.u0.f.b.c;
            if (bVar == null) {
                b.a(7);
                throw null;
            }
        } else {
            bVar = new n0.a.a.a.u0.f.b(bVar2.a.substring(0, lastIndexOf).replace('/', '.'));
        }
        return new n0.a.a.a.u0.f.a(bVar, e());
    }

    public final d e() {
        String e = this.b.e();
        i.b(e, "className.internalName");
        d n = d.n(n0.d0.g.F(e, '/', e));
        i.b(n, "Name.identifier(classNam….substringAfterLast('/'))");
        return n;
    }

    public String toString() {
        return g.class.getSimpleName() + ": " + this.b;
    }
}
