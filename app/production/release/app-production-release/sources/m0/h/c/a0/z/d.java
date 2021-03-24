package m0.h.c.a0.z;

import m0.h.c.a0.g;
import m0.h.c.b0.a;
import m0.h.c.i;
import m0.h.c.m;
import m0.h.c.u;
import m0.h.c.w;
import m0.h.c.x;
import m0.h.c.y;

public final class d implements y {
    public final g f;

    public d(g gVar) {
        this.f = gVar;
    }

    public x<?> a(g gVar, i iVar, a<?> aVar, m0.h.c.z.a aVar2) {
        x<?> xVar;
        Object a = gVar.a(new a(aVar2.value())).a();
        if (a instanceof x) {
            xVar = (x) a;
        } else if (a instanceof y) {
            xVar = ((y) a).b(iVar, aVar);
        } else {
            boolean z = a instanceof u;
            if (z || (a instanceof m)) {
                m mVar = null;
                u uVar = z ? (u) a : null;
                if (a instanceof m) {
                    mVar = (m) a;
                }
                xVar = new m<>(uVar, mVar, iVar, aVar, null);
            } else {
                StringBuilder s = m0.b.a.a.a.s("Invalid attempt to bind an instance of ");
                s.append(a.getClass().getName());
                s.append(" as a @JsonAdapter for ");
                s.append(aVar.toString());
                s.append(". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
                throw new IllegalArgumentException(s.toString());
            }
        }
        return (xVar == null || !aVar2.nullSafe()) ? xVar : new w(xVar);
    }

    @Override // m0.h.c.y
    public <T> x<T> b(i iVar, a<T> aVar) {
        m0.h.c.z.a aVar2 = (m0.h.c.z.a) aVar.a.getAnnotation(m0.h.c.z.a.class);
        if (aVar2 == null) {
            return null;
        }
        return (x<T>) a(this.f, iVar, aVar, aVar2);
    }
}
