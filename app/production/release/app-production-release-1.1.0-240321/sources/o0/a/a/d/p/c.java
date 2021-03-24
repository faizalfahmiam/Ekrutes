package o0.a.a.d.p;

import com.csdev.ekrutes.data.model.KeahlianProfile;
import p0.t;
import p0.z.b.p;
import p0.z.c.i;
import p0.z.c.j;

public final class c extends j implements p<KeahlianProfile, Integer, t> {
    public static final c g = new c();

    public c() {
        super(2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // p0.z.b.p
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
