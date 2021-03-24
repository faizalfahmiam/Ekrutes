package p0.a.a.a.u0.m.l1;

import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class v extends j implements l<String, StringBuilder> {
    public final /* synthetic */ StringBuilder g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public v(StringBuilder sb) {
        super(1);
        this.g = sb;
    }

    /* renamed from: a */
    public final StringBuilder i(String str) {
        if (str != null) {
            StringBuilder sb = this.g;
            sb.append(str);
            i.b(sb, "append(value)");
            sb.append(p0.d0.l.a);
            i.b(sb, "append(SystemProperties.LINE_SEPARATOR)");
            return sb;
        }
        i.f("$this$unaryPlus");
        throw null;
    }
}
