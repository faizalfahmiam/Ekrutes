package p0.a.a.a.u0.d.a.z;

import java.util.Collection;
import java.util.Set;
import p0.a.a.a.u0.b.b;
import p0.a.a.a.u0.j.j;
import p0.a.a.a.u0.k.b.p;
import p0.t;
import p0.z.b.l;

public final class a extends j {
    public final /* synthetic */ p a;
    public final /* synthetic */ Set b;
    public final /* synthetic */ boolean c;

    /* renamed from: p0.a.a.a.u0.d.a.z.a$a  reason: collision with other inner class name */
    public class C0154a implements l<b, t> {
        public C0154a() {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public t i(b bVar) {
            b bVar2 = bVar;
            if (bVar2 != null) {
                a.this.a.b(bVar2);
                return t.a;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "descriptor", "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1", "invoke"));
        }
    }

    public a(p pVar, Set set, boolean z) {
        this.a = pVar;
        this.b = set;
        this.c = z;
    }

    public static /* synthetic */ void e(int i) {
        Object[] objArr = new Object[3];
        if (i == 1) {
            objArr[0] = "fromSuper";
        } else if (i == 2) {
            objArr[0] = "fromCurrent";
        } else if (i == 3) {
            objArr[0] = "member";
        } else if (i != 4) {
            objArr[0] = "fakeOverride";
        } else {
            objArr[0] = "overridden";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
        if (i == 1 || i == 2) {
            objArr[2] = "conflict";
        } else if (i == 3 || i == 4) {
            objArr[2] = "setOverriddenDescriptors";
        } else {
            objArr[2] = "addFakeOverride";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // p0.a.a.a.u0.j.k
    public void a(b bVar) {
        if (bVar != null) {
            p0.a.a.a.u0.j.l.r(bVar, new C0154a());
            this.b.add(bVar);
            return;
        }
        e(0);
        throw null;
    }

    @Override // p0.a.a.a.u0.j.k
    public void c(b bVar, Collection<? extends b> collection) {
        if (bVar == null) {
            e(3);
            throw null;
        } else if (!this.c || bVar.o() == b.a.FAKE_OVERRIDE) {
            super.c(bVar, collection);
        }
    }

    @Override // p0.a.a.a.u0.j.j
    public void d(b bVar, b bVar2) {
    }
}
