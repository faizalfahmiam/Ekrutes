package p0.x;

import p0.x.d;
import p0.x.e;
import p0.z.b.p;
import p0.z.c.i;
import p0.z.c.j;

public final class f extends j implements p<e, e.a, e> {
    public static final f g = new f();

    public f() {
        super(2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // p0.z.b.p
    public e h(e eVar, e.a aVar) {
        b bVar;
        e eVar2 = eVar;
        e.a aVar2 = aVar;
        if (eVar2 == null) {
            i.f("acc");
            throw null;
        } else if (aVar2 != null) {
            e minusKey = eVar2.minusKey(aVar2.getKey());
            g gVar = g.f;
            if (minusKey == gVar) {
                return aVar2;
            }
            int i = d.b;
            d.a aVar3 = d.a.a;
            d dVar = (d) minusKey.get(aVar3);
            if (dVar == null) {
                bVar = new b(minusKey, aVar2);
            } else {
                e minusKey2 = minusKey.minusKey(aVar3);
                if (minusKey2 == gVar) {
                    return new b(aVar2, dVar);
                }
                bVar = new b(new b(minusKey2, aVar2), dVar);
            }
            return bVar;
        } else {
            i.f("element");
            throw null;
        }
    }
}
