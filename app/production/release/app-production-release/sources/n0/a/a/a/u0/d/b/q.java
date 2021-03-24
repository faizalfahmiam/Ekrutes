package n0.a.a.a.u0.d.b;

import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class q extends j implements l<String, String> {
    public static final q g = new q();

    public q() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public String i(String str) {
        String str2 = str;
        if (str2 == null) {
            i.f("it");
            throw null;
        } else if (str2.length() <= 1) {
            return str2;
        } else {
            return 'L' + str2 + ';';
        }
    }
}
