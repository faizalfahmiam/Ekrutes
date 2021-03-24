package n0.a.a.a.u0.a;

import n0.a.a.a.u0.f.a;
import n0.a.a.a.u0.f.b;
import n0.a.a.a.u0.f.d;
import n0.z.c.i;

/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
public final class m extends Enum<m> {
    public static final /* synthetic */ m[] i;
    public final d f;
    public final a g;
    public final a h;

    static {
        a e = a.e("kotlin/UByte");
        i.b(e, "ClassId.fromString(\"kotlin/UByte\")");
        a e2 = a.e("kotlin/UShort");
        i.b(e2, "ClassId.fromString(\"kotlin/UShort\")");
        a e3 = a.e("kotlin/UInt");
        i.b(e3, "ClassId.fromString(\"kotlin/UInt\")");
        a e4 = a.e("kotlin/ULong");
        i.b(e4, "ClassId.fromString(\"kotlin/ULong\")");
        i = new m[]{new m("UBYTE", 0, e), new m("USHORT", 1, e2), new m("UINT", 2, e3), new m("ULONG", 3, e4)};
    }

    public m(String str, int i2, a aVar) {
        this.h = aVar;
        d j = aVar.j();
        i.b(j, "classId.shortClassName");
        this.f = j;
        b h2 = aVar.h();
        this.g = new a(h2, d.n(j.j() + "Array"));
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) i.clone();
    }
}
