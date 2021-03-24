package q0.a.a;

import n0.q;
import n0.x.e;
import n0.z.b.p;
import n0.z.c.i;
import n0.z.c.j;
import q0.a.l0;

public final class a {
    public static final l a = new l("ZERO");

    /* renamed from: q0.a.a.a$a  reason: collision with other inner class name */
    /* compiled from: kotlin-style lambda group */
    public static final class C0195a extends j implements p<n, e.a, n> {
        public static final C0195a h = new C0195a(0);
        public static final C0195a i = new C0195a(1);
        public final /* synthetic */ int g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0195a(int i2) {
            super(2);
            this.g = i2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // n0.z.b.p
        public final n h(n nVar, e.a aVar) {
            int i2 = this.g;
            if (i2 == 0) {
                n nVar2 = nVar;
                e.a aVar2 = aVar;
                if (aVar2 instanceof l0) {
                    e eVar = nVar2.c;
                    Object[] objArr = nVar2.a;
                    int i3 = nVar2.b;
                    nVar2.b = i3 + 1;
                    ((l0) aVar2).c(eVar, objArr[i3]);
                }
                return nVar2;
            } else if (i2 == 1) {
                n nVar3 = nVar;
                e.a aVar3 = aVar;
                if (aVar3 instanceof l0) {
                    Object f = ((l0) aVar3).f(nVar3.c);
                    Object[] objArr2 = nVar3.a;
                    int i4 = nVar3.b;
                    nVar3.b = i4 + 1;
                    objArr2[i4] = f;
                }
                return nVar3;
            } else {
                throw null;
            }
        }
    }

    public static final class b extends j implements p<Object, e.a, Object> {
        public static final b g = new b();

        public b() {
            super(2);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // n0.z.b.p
        public Object h(Object obj, e.a aVar) {
            e.a aVar2 = aVar;
            if (!(aVar2 instanceof l0)) {
                return obj;
            }
            if (!(obj instanceof Integer)) {
                obj = null;
            }
            Integer num = (Integer) obj;
            int intValue = num != null ? num.intValue() : 1;
            return intValue == 0 ? aVar2 : Integer.valueOf(intValue + 1);
        }
    }

    public static final class c extends j implements p<l0<?>, e.a, l0<?>> {
        public static final c g = new c();

        public c() {
            super(2);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // n0.z.b.p
        public l0<?> h(l0<?> l0Var, e.a aVar) {
            l0<?> l0Var2 = l0Var;
            e.a aVar2 = aVar;
            if (l0Var2 != null) {
                return l0Var2;
            }
            if (!(aVar2 instanceof l0)) {
                aVar2 = null;
            }
            return (l0) aVar2;
        }
    }

    public static final void a(e eVar, Object obj) {
        if (obj != a) {
            if (obj instanceof n) {
                ((n) obj).b = 0;
                eVar.fold(obj, C0195a.h);
                return;
            }
            Object fold = eVar.fold(null, c.g);
            if (fold != null) {
                ((l0) fold).c(eVar, obj);
                return;
            }
            throw new q("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        }
    }

    public static final Object b(e eVar) {
        Object fold = eVar.fold(0, b.g);
        if (fold != null) {
            return fold;
        }
        i.e();
        throw null;
    }

    public static final Object c(e eVar, Object obj) {
        if (obj == null) {
            obj = b(eVar);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return eVar.fold(new n(eVar, ((Number) obj).intValue()), C0195a.i);
        }
        if (obj != null) {
            return ((l0) obj).f(eVar);
        }
        throw new q("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
    }
}
