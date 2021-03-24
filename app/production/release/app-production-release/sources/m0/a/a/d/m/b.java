package m0.a.a.d.m;

import com.csdev.ekrutes.data.model.BahasaProfile;
import n0.t;
import n0.z.b.p;
import n0.z.c.i;
import n0.z.c.j;

public final class b extends j implements p<BahasaProfile, Integer, t> {
    public static final b g = new b();

    public b() {
        super(2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // n0.z.b.p
    public t h(BahasaProfile bahasaProfile, Integer num) {
        BahasaProfile bahasaProfile2 = bahasaProfile;
        num.intValue();
        if (bahasaProfile2 != null) {
            return t.a;
        }
        i.f("<anonymous parameter 0>");
        throw null;
    }
}
