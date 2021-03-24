package m0.a.a.d.g;

import com.csdev.ekrutes.data.model.Lowongan;
import com.csdev.ekrutes.industriui.jobtalent.JobTalentViewModel;
import java.util.Objects;
import m0.a.a.b.c.a;
import m0.a.a.e.f;
import n0.t;
import n0.z.b.p;
import n0.z.c.i;
import n0.z.c.j;

public final class d extends j implements p<Lowongan, Boolean, t> {
    public final /* synthetic */ a g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(a aVar) {
        super(2);
        this.g = aVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // n0.z.b.p
    public t h(Lowongan lowongan, Boolean bool) {
        Lowongan lowongan2 = lowongan;
        boolean booleanValue = bool.booleanValue();
        a aVar = a.f;
        if (lowongan2 != null) {
            if (booleanValue) {
                a aVar2 = this.g;
                int i = a.f20m0;
                JobTalentViewModel x02 = aVar2.x0();
                String valueOf = String.valueOf(lowongan2.getIdLowongan());
                Objects.requireNonNull(x02);
                String J = m0.b.a.a.a.J(x02.h, m0.b.a.a.a.s("Bearer "));
                x02.e.i(aVar);
                f.e(x02.i(), x02.h.a(J, valueOf), new k(x02), null, new l(x02), 4);
            } else {
                a aVar3 = this.g;
                int i2 = a.f20m0;
                JobTalentViewModel x03 = aVar3.x0();
                String valueOf2 = String.valueOf(lowongan2.getIdLowongan());
                Objects.requireNonNull(x03);
                String J2 = m0.b.a.a.a.J(x03.h, m0.b.a.a.a.s("Bearer "));
                x03.e.i(aVar);
                f.e(x03.i(), x03.h.b(J2, valueOf2), new m(x03), null, new n(x03), 4);
            }
            return t.a;
        }
        i.f("lowongan");
        throw null;
    }
}
