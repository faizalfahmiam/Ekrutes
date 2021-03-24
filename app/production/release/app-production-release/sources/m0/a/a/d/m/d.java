package m0.a.a.d.m;

import com.csdev.ekrutes.data.model.PendidikanProfile;
import n0.t;
import n0.z.b.p;
import n0.z.c.i;
import n0.z.c.j;

public final class d extends j implements p<PendidikanProfile, Integer, t> {
    public static final d g = new d();

    public d() {
        super(2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // n0.z.b.p
    public t h(PendidikanProfile pendidikanProfile, Integer num) {
        PendidikanProfile pendidikanProfile2 = pendidikanProfile;
        num.intValue();
        if (pendidikanProfile2 != null) {
            return t.a;
        }
        i.f("<anonymous parameter 0>");
        throw null;
    }
}
