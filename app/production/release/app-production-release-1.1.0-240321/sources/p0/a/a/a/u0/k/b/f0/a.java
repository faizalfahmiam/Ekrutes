package p0.a.a.a.u0.k.b.f0;

import p0.a.a.a.u0.f.b;
import p0.d0.g;
import p0.z.c.i;

public final class a extends p0.a.a.a.u0.k.a {
    public static final a m = new a();

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public a() {
        /*
        // Method dump skipped, instructions count: 135
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.k.b.f0.a.<init>():void");
    }

    public final String a(b bVar) {
        String str;
        if (bVar != null) {
            StringBuilder sb = new StringBuilder();
            String b = bVar.b();
            i.b(b, "fqName.asString()");
            sb.append(g.v(b, '.', '/', false, 4));
            sb.append("/");
            StringBuilder sb2 = new StringBuilder();
            if (bVar.d()) {
                str = "default-package";
            } else {
                str = bVar.f().j();
                i.b(str, "fqName.shortName().asString()");
            }
            sb2.append(str);
            sb2.append(".");
            sb2.append("kotlin_builtins");
            sb.append(sb2.toString());
            return sb.toString();
        }
        i.f("fqName");
        throw null;
    }
}
