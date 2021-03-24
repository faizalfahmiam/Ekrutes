package m0.a.a.d.m;

import com.csdev.ekrutes.data.model.KeahlianProfile;
import n0.t;
import n0.z.b.p;
import n0.z.c.i;
import n0.z.c.j;

public final class c extends j implements p<KeahlianProfile, Integer, t> {
    public static final c g = new c();

    public c() {
        super(2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // n0.z.b.p
    public t h(KeahlianProfile keahlianProfile, Integer num) {
        KeahlianProfile keahlianProfile2 = keahlianProfile;
        num.intValue();
        if (keahlianProfile2 != null) {
            return t.a;
        }
        i.f("<anonymous parameter 0>");
        throw null;
    }
}
