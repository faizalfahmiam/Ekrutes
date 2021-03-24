package p0.a.a.a;

import java.util.List;
import p0.a.a.a.u0.b.f0;
import p0.a.a.a.u0.b.i0;
import p0.a.a.a.u0.b.s;
import p0.a.a.a.u0.b.w0;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.i.c;
import p0.a.a.a.u0.m.d0;
import p0.v.f;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class n0 {
    public static final c a = c.a;
    public static final n0 b = null;

    public static final class a extends j implements l<w0, String> {
        public static final a g = new a();

        public a() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public String i(w0 w0Var) {
            w0 w0Var2 = w0Var;
            n0 n0Var = n0.b;
            i.b(w0Var2, "it");
            d0 b = w0Var2.b();
            i.b(b, "it.type");
            return n0.e(b);
        }
    }

    public static final void a(StringBuilder sb, i0 i0Var) {
        if (i0Var != null) {
            d0 b2 = i0Var.b();
            i.b(b2, "receiver.type");
            sb.append(e(b2));
            sb.append(".");
        }
    }

    public static final void b(StringBuilder sb, p0.a.a.a.u0.b.a aVar) {
        i0 d = r0.d(aVar);
        i0 S = aVar.S();
        a(sb, d);
        boolean z = (d == null || S == null) ? false : true;
        if (z) {
            sb.append("(");
        }
        a(sb, S);
        if (z) {
            sb.append(")");
        }
    }

    public static final String c(s sVar) {
        if (sVar != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("fun ");
            b(sb, sVar);
            c cVar = a;
            d d = sVar.d();
            i.b(d, "descriptor.name");
            sb.append(cVar.v(d, true));
            List<w0> j = sVar.j();
            i.b(j, "descriptor.valueParameters");
            f.v(j, sb, ", ", "(", ")", 0, null, a.g, 48);
            sb.append(": ");
            d0 i = sVar.i();
            if (i != null) {
                i.b(i, "descriptor.returnType!!");
                sb.append(e(i));
                String sb2 = sb.toString();
                i.b(sb2, "StringBuilder().apply(builderAction).toString()");
                return sb2;
            }
            i.e();
            throw null;
        }
        i.f("descriptor");
        throw null;
    }

    public static final String d(f0 f0Var) {
        if (f0Var != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(f0Var.O() ? "var " : "val ");
            b(sb, f0Var);
            c cVar = a;
            d d = f0Var.d();
            i.b(d, "descriptor.name");
            sb.append(cVar.v(d, true));
            sb.append(": ");
            d0 b2 = f0Var.b();
            i.b(b2, "descriptor.type");
            sb.append(e(b2));
            String sb2 = sb.toString();
            i.b(sb2, "StringBuilder().apply(builderAction).toString()");
            return sb2;
        }
        i.f("descriptor");
        throw null;
    }

    public static final String e(d0 d0Var) {
        if (d0Var != null) {
            return a.w(d0Var);
        }
        i.f("type");
        throw null;
    }
}
