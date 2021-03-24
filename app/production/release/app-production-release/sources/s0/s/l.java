package s0.s;

import android.os.Bundle;
import m0.b.a.a.a;
import s0.s.q;

@q.b("navigation")
public class l extends q<k> {
    public final r a;

    public l(r rVar) {
        this.a = rVar;
    }

    /* Return type fixed from 's0.s.j' to match base method */
    @Override // s0.s.q
    public k a() {
        return new k(this);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [s0.s.j, android.os.Bundle, s0.s.o, s0.s.q$a] */
    @Override // s0.s.q
    public j b(k kVar, Bundle bundle, o oVar, q.a aVar) {
        String str;
        k kVar2 = kVar;
        int i = kVar2.o;
        if (i == 0) {
            StringBuilder s = a.s("no start destination defined via app:startDestination for ");
            int i2 = kVar2.h;
            if (i2 != 0) {
                if (kVar2.i == null) {
                    kVar2.i = Integer.toString(i2);
                }
                str = kVar2.i;
            } else {
                str = "the root navigation";
            }
            s.append(str);
            throw new IllegalStateException(s.toString());
        }
        j t = kVar2.t(i, false);
        if (t != null) {
            return this.a.c(t.f).b(t, t.f(bundle), oVar, aVar);
        }
        if (kVar2.p == null) {
            kVar2.p = Integer.toString(kVar2.o);
        }
        throw new IllegalArgumentException(a.i("navigation destination ", kVar2.p, " is not a direct child of this NavGraph"));
    }

    @Override // s0.s.q
    public boolean e() {
        return true;
    }
}
