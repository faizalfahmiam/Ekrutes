package p0.a.a.a.u0.d.b;

import p0.a.a.a.u0.b.n0;
import p0.a.a.a.u0.e.a0.a;
import p0.a.a.a.u0.e.l;
import p0.a.a.a.u0.e.z.c;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.h.h;
import p0.a.a.a.u0.j.v.b;
import p0.a.a.a.u0.k.b.g0.f;
import p0.a.a.a.u0.k.b.r;
import p0.z.c.i;

public final class g implements f {
    public final b b;
    public final b c;
    public final l d;

    public g(l lVar, l lVar2, c cVar, r<p0.a.a.a.u0.e.a0.b.f> rVar, boolean z) {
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
            Integer num = (Integer) o0.k.a.a.E0(lVar2, fVar);
            if (num != null) {
                ((p0.a.a.a.u0.e.a0.b.g) cVar).a(num.intValue());
            }
        } else {
            i.f("nameResolver");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.b.m0
    public n0 a() {
        n0 n0Var = n0.a;
        i.b(n0Var, "SourceFile.NO_SOURCE_FILE");
        return n0Var;
    }

    @Override // p0.a.a.a.u0.k.b.g0.f
    public String c() {
        StringBuilder s = o0.b.a.a.a.s("Class '");
        s.append(d().b().b());
        s.append('\'');
        return s.toString();
    }

    public final p0.a.a.a.u0.f.a d() {
        p0.a.a.a.u0.f.b bVar;
        b bVar2 = this.b;
        int lastIndexOf = bVar2.a.lastIndexOf("/");
        if (lastIndexOf == -1) {
            bVar = p0.a.a.a.u0.f.b.c;
            if (bVar == null) {
                b.a(7);
                throw null;
            }
        } else {
            bVar = new p0.a.a.a.u0.f.b(bVar2.a.substring(0, lastIndexOf).replace('/', '.'));
        }
        return new p0.a.a.a.u0.f.a(bVar, e());
    }

    public final d e() {
        String e = this.b.e();
        i.b(e, "className.internalName");
        d n = d.n(p0.d0.g.F(e, '/', e));
        i.b(n, "Name.identifier(classNam….substringAfterLast('/'))");
        return n;
    }

    public String toString() {
        return g.class.getSimpleName() + ": " + this.b;
    }
}
