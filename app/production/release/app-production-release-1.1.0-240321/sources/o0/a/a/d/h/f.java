package o0.a.a.d.h;

import com.csdev.ekrutes.data.model.Lowongan;
import com.csdev.ekrutes.industriui.jobtalent.JobTalentViewModel;
import java.util.Objects;
import o0.a.a.b.c.a;
import p0.t;
import p0.z.b.p;
import p0.z.c.i;
import p0.z.c.j;

public final class f extends j implements p<Lowongan, Boolean, t> {
    public final /* synthetic */ c g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(c cVar) {
        super(2);
        this.g = cVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // p0.z.b.p
    public t h(Lowongan lowongan, Boolean bool) {
        Lowongan lowongan2 = lowongan;
        boolean booleanValue = bool.booleanValue();
        a aVar = a.f;
        if (lowongan2 != null) {
            if (booleanValue) {
                c cVar = this.g;
                int i = c.m0;
                JobTalentViewModel x02 = cVar.x0();
                String valueOf = String.valueOf(lowongan2.getIdLowongan());
                Objects.requireNonNull(x02);
                String J = o0.b.a.a.a.J(x02.j, o0.b.a.a.a.s("Bearer "));
                x02.f.i(aVar);
                o0.a.a.e.f.e(x02.i(), x02.j.a(J, valueOf), new n(x02), null, new o(x02), 4);
            } else {
                c cVar2 = this.g;
                int i2 = c.m0;
                JobTalentViewModel x03 = cVar2.x0();
                String valueOf2 = String.valueOf(lowongan2.getIdLowongan());
                Objects.requireNonNull(x03);
                String J2 = o0.b.a.a.a.J(x03.j, o0.b.a.a.a.s("Bearer "));
                x03.f.i(aVar);
                o0.a.a.e.f.e(x03.i(), x03.j.b(J2, valueOf2), new p(x03), null, new q(x03), 4);
            }
            return t.a;
        }
        i.f("lowongan");
        throw null;
    }
}
