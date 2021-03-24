package p0.a.a.a.u0.d.a.b0;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.r0;
import p0.a.a.a.u0.d.a.b0.n.s;
import p0.a.a.a.u0.d.a.d0.w;
import p0.a.a.a.u0.d.a.d0.x;
import p0.a.a.a.u0.l.e;
import p0.z.b.l;
import p0.z.c.j;

public final class i implements m {
    public final Map<w, Integer> a;
    public final e<w, s> b;
    public final h c;
    public final k d;
    public final int e;

    public static final class a extends j implements l<w, s> {
        public final /* synthetic */ i g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(i iVar) {
            super(1);
            this.g = iVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public s i(w wVar) {
            w wVar2 = wVar;
            if (wVar2 != null) {
                Integer num = this.g.a.get(wVar2);
                if (num == null) {
                    return null;
                }
                int intValue = num.intValue();
                i iVar = this.g;
                h hVar = iVar.c;
                if (hVar != null) {
                    h hVar2 = new h(hVar.c, iVar, hVar.e);
                    i iVar2 = this.g;
                    return new s(hVar2, wVar2, iVar2.e + intValue, iVar2.d);
                }
                p0.z.c.i.f("$this$child");
                throw null;
            }
            p0.z.c.i.f("typeParameter");
            throw null;
        }
    }

    public i(h hVar, k kVar, x xVar, int i) {
        if (kVar == null) {
            p0.z.c.i.f("containingDeclaration");
            throw null;
        } else if (xVar != null) {
            this.c = hVar;
            this.d = kVar;
            this.e = i;
            List<w> A = xVar.A();
            if (A != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int i2 = 0;
                Iterator<T> it = A.iterator();
                while (it.hasNext()) {
                    linkedHashMap.put(it.next(), Integer.valueOf(i2));
                    i2++;
                }
                this.a = linkedHashMap;
                this.b = this.c.c.a.h(new a(this));
                return;
            }
            p0.z.c.i.f("$this$mapToIndex");
            throw null;
        } else {
            p0.z.c.i.f("typeParameterOwner");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.d.a.b0.m
    public r0 a(w wVar) {
        if (wVar != null) {
            s i = this.b.i(wVar);
            return i != null ? i : this.c.d.a(wVar);
        }
        p0.z.c.i.f("javaTypeParameter");
        throw null;
    }
}
