package m0.a.a.d.m;

import com.csdev.ekrutes.data.model.PengalamanProfile;
import n0.t;
import n0.z.b.p;
import n0.z.c.i;
import n0.z.c.j;

public final class e extends j implements p<PengalamanProfile, Integer, t> {
    public static final e g = new e();

    public e() {
        super(2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // n0.z.b.p
    public t h(PengalamanProfile pengalamanProfile, Integer num) {
        PengalamanProfile pengalamanProfile2 = pengalamanProfile;
        num.intValue();
        if (pengalamanProfile2 != null) {
            return t.a;
        }
        i.f("<anonymous parameter 0>");
        throw null;
    }
}
