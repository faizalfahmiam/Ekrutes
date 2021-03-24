package n0.a.a.a.u0.m;

import com.karumi.dexter.R;
import java.util.Iterator;
import n0.a.a.a.u0.i.c;
import n0.a.a.a.u0.m.n1.g;
import n0.a.a.a.u0.m.n1.h;
import n0.v.f;
import n0.z.c.i;

public abstract class k0 extends i1 implements g, h {
    public k0() {
        super(null);
    }

    /* renamed from: d1 */
    public abstract k0 a1(boolean z);

    public abstract k0 e1(n0.a.a.a.u0.b.a1.h hVar);

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator it = r().iterator();
        while (it.hasNext()) {
            String[] strArr = {"[", c.s(c.b, (n0.a.a.a.u0.b.a1.c) it.next(), null, 2, null), "] "};
            for (int i = 0; i < 3; i++) {
                sb.append(strArr[i]);
            }
        }
        sb.append(W0());
        if (!V0().isEmpty()) {
            f.v(V0(), sb, ", ", "<", ">", 0, null, null, R.styleable.AppCompatTheme_tooltipForegroundColor);
        }
        if (X0()) {
            sb.append("?");
        }
        String sb2 = sb.toString();
        i.b(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
