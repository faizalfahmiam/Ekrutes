package n0.a.a.a.u0.o;

import java.util.ArrayList;
import java.util.Map;
import n0.q;
import n0.z.b.a;
import n0.z.c.j;

public final class h extends j implements a<String[]> {
    public final /* synthetic */ i g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(i iVar) {
        super(0);
        this.g = iVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // n0.z.b.a
    public String[] invoke() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.g.b.f);
        k kVar = this.g.c;
        if (kVar != null) {
            StringBuilder s = m0.b.a.a.a.s("under-migration:");
            s.append(kVar.f);
            arrayList.add(s.toString());
        }
        for (Map.Entry<String, k> entry : this.g.d.entrySet()) {
            StringBuilder q = m0.b.a.a.a.q('@');
            q.append(entry.getKey());
            q.append(':');
            q.append(entry.getValue().f);
            arrayList.add(q.toString());
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new q("null cannot be cast to non-null type kotlin.Array<T>");
    }
}
