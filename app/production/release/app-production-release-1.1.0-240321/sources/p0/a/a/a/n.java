package p0.a.a.a;

import p0.a.a.a.u0.b.s;
import p0.a.a.a.u0.i.c;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class n extends j implements l<s, String> {
    public static final n g = new n();

    public n() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public String i(s sVar) {
        s sVar2 = sVar;
        if (sVar2 != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(c.b.q(sVar2));
            sb.append(" | ");
            p0 p0Var = p0.b;
            sb.append(p0.d(sVar2).a());
            return sb.toString();
        }
        i.f("descriptor");
        throw null;
    }
}
