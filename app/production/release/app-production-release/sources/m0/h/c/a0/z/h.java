package m0.h.c.a0.z;

import java.util.ArrayList;
import java.util.Objects;
import m0.h.c.a0.s;
import m0.h.c.c0.c;
import m0.h.c.i;
import m0.h.c.x;
import m0.h.c.y;

public final class h extends x<Object> {
    public static final y b = new a();
    public final i a;

    public class a implements y {
        @Override // m0.h.c.y
        public <T> x<T> b(i iVar, m0.h.c.b0.a<T> aVar) {
            if (aVar.a == Object.class) {
                return new h(iVar);
            }
            return null;
        }
    }

    public h(i iVar) {
        this.a = iVar;
    }

    @Override // m0.h.c.x
    public Object a(m0.h.c.c0.a aVar) {
        int ordinal = aVar.g0().ordinal();
        if (ordinal == 0) {
            ArrayList arrayList = new ArrayList();
            aVar.a();
            while (aVar.N()) {
                arrayList.add(a(aVar));
            }
            aVar.i();
            return arrayList;
        } else if (ordinal == 2) {
            s sVar = new s();
            aVar.f();
            while (aVar.N()) {
                sVar.put(aVar.a0(), a(aVar));
            }
            aVar.l();
            return sVar;
        } else if (ordinal == 5) {
            return aVar.e0();
        } else {
            if (ordinal == 6) {
                return Double.valueOf(aVar.X());
            }
            if (ordinal == 7) {
                return Boolean.valueOf(aVar.W());
            }
            if (ordinal == 8) {
                aVar.c0();
                return null;
            }
            throw new IllegalStateException();
        }
    }

    @Override // m0.h.c.x
    public void b(c cVar, Object obj) {
        if (obj == null) {
            cVar.N();
            return;
        }
        i iVar = this.a;
        Class<?> cls = obj.getClass();
        Objects.requireNonNull(iVar);
        x b2 = iVar.b(new m0.h.c.b0.a(cls));
        if (b2 instanceof h) {
            cVar.g();
            cVar.l();
            return;
        }
        b2.b(cVar, obj);
    }
}
