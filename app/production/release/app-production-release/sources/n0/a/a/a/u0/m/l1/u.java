package n0.a.a.a.u0.m.l1;

import n0.a.a.a.u0.m.d0;
import n0.a.e;
import n0.z.b.p;
import n0.z.c.h;
import n0.z.c.i;

public final /* synthetic */ class u extends h implements p<d0, d0, Boolean> {
    public u(m mVar) {
        super(2, mVar);
    }

    @Override // n0.a.b, n0.z.c.b
    public final String d() {
        return "equalTypes";
    }

    @Override // n0.z.c.b
    public final e f() {
        return n0.z.c.u.a(m.class);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // n0.z.b.p
    public Boolean h(d0 d0Var, d0 d0Var2) {
        d0 d0Var3 = d0Var;
        d0 d0Var4 = d0Var2;
        if (d0Var3 == null) {
            i.f("p1");
            throw null;
        } else if (d0Var4 != null) {
            return Boolean.valueOf(((m) this.g).b(d0Var3, d0Var4));
        } else {
            i.f("p2");
            throw null;
        }
    }

    @Override // n0.z.c.b
    public final String j() {
        return "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
    }
}
