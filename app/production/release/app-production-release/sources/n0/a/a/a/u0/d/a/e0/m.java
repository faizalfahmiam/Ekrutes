package n0.a.a.a.u0.d.a.e0;

import m0.k.a.a;
import n0.z.b.l;
import n0.z.c.j;

public final class m extends j implements l<Integer, d> {
    public final /* synthetic */ d[] g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m(d[] dVarArr) {
        super(1);
        this.g = dVarArr;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public d i(Integer num) {
        int intValue = num.intValue();
        d[] dVarArr = this.g;
        if (intValue >= 0 && intValue <= a.N0(dVarArr)) {
            return dVarArr[intValue];
        }
        d dVar = d.f;
        d dVar2 = d.e;
        return d.e;
    }
}
