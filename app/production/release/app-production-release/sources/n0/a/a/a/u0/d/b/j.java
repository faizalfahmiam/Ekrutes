package n0.a.a.a.u0.d.b;

import m0.b.a.a.a;
import n0.a.a.a.u0.d.b.h;
import n0.a.a.a.u0.j.v.b;
import n0.a.a.a.u0.j.v.c;
import n0.d0.g;
import n0.z.c.i;

public final class j implements i<h> {
    public static final j a = new j();

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.a.a.a.u0.d.b.i
    public h d(h hVar) {
        c cVar;
        h hVar2 = hVar;
        if (hVar2 == null) {
            i.f("possiblyPrimitiveType");
            throw null;
        } else if (!(hVar2 instanceof h.c) || (cVar = ((h.c) hVar2).a) == null) {
            return hVar2;
        } else {
            b c = b.c(cVar.p());
            i.b(c, "JvmClassName.byFqNameWit…mitiveType.wrapperFqName)");
            String e = c.e();
            i.b(e, "JvmClassName.byFqNameWit…apperFqName).internalName");
            return b(e);
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // n0.a.a.a.u0.d.b.i
    public h e() {
        return b("java/lang/Class");
    }

    /* renamed from: f */
    public h a(String str) {
        c cVar;
        if (str != null) {
            str.length();
            char charAt = str.charAt(0);
            c[] values = c.values();
            int i = 0;
            while (true) {
                if (i >= 8) {
                    cVar = null;
                    break;
                }
                cVar = values[i];
                if (cVar.m().charAt(0) == charAt) {
                    break;
                }
                i++;
            }
            if (cVar != null) {
                return new h.c(cVar);
            }
            if (charAt == 'V') {
                return new h.c(null);
            }
            if (charAt != '[') {
                if (charAt == 'L' && str.length() > 0) {
                    n0.a.a.a.u0.m.o1.c.z(str.charAt(g.g(str)), ';', false);
                }
                String substring = str.substring(1, str.length() - 1);
                i.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                return new h.b(substring);
            }
            String substring2 = str.substring(1);
            i.b(substring2, "(this as java.lang.String).substring(startIndex)");
            return new h.a(a(substring2));
        }
        i.f("representation");
        throw null;
    }

    /* renamed from: g */
    public h.b b(String str) {
        if (str != null) {
            return new h.b(str);
        }
        i.f("internalName");
        throw null;
    }

    /* renamed from: h */
    public String c(h hVar) {
        String str;
        StringBuilder sb;
        String m;
        if (hVar != null) {
            if (hVar instanceof h.a) {
                sb = a.s("[");
                str = c(((h.a) hVar).a);
            } else if (hVar instanceof h.c) {
                c cVar = ((h.c) hVar).a;
                if (cVar == null || (m = cVar.m()) == null) {
                    return "V";
                }
                return m;
            } else if (hVar instanceof h.b) {
                sb = a.s("L");
                sb.append(((h.b) hVar).a);
                str = ";";
            } else {
                throw new n0.j();
            }
            sb.append(str);
            return sb.toString();
        }
        i.f("type");
        throw null;
    }
}
