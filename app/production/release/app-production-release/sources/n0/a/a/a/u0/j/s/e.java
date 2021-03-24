package n0.a.a.a.u0.j.s;

import java.util.Arrays;
import java.util.Objects;
import n0.a.a.a.u0.a.g;
import n0.a.a.a.u0.a.i;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.k0;

public final class e extends q<Character> {
    public e(char c) {
        super(Character.valueOf(c));
    }

    @Override // n0.a.a.a.u0.j.s.g
    public d0 a(w wVar) {
        if (wVar != null) {
            g t = wVar.t();
            Objects.requireNonNull(t);
            k0 u = t.u(i.CHAR);
            if (u != null) {
                n0.z.c.i.b(u, "module.builtIns.charType");
                return u;
            }
            g.a(61);
            throw null;
        }
        n0.z.c.i.f("module");
        throw null;
    }

    @Override // n0.a.a.a.u0.j.s.g
    public String toString() {
        String str;
        Object[] objArr = new Object[2];
        boolean z = false;
        objArr[0] = Integer.valueOf(this.a.charValue());
        char charValue = this.a.charValue();
        switch (charValue) {
            case '\b':
                str = "\\b";
                break;
            case '\t':
                str = "\\t";
                break;
            case '\n':
                str = "\\n";
                break;
            case 11:
            default:
                byte type = (byte) Character.getType(charValue);
                if (!(type == 0 || type == 13 || type == 14 || type == 15 || type == 16 || type == 18 || type == 19)) {
                    z = true;
                }
                if (!z) {
                    str = "?";
                    break;
                } else {
                    str = String.valueOf(charValue);
                    break;
                }
            case '\f':
                str = "\\f";
                break;
            case '\r':
                str = "\\r";
                break;
        }
        objArr[1] = str;
        String format = String.format("\\u%04X ('%s')", Arrays.copyOf(objArr, 2));
        n0.z.c.i.b(format, "java.lang.String.format(this, *args)");
        return format;
    }
}
