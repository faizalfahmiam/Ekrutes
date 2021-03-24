package p0.a.a.a.u0.m;

import p0.a.a.a.u0.a.g;
import p0.a.a.a.u0.f.b;
import p0.z.b.l;

public final class c1 implements l<b, Boolean> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public Boolean i(b bVar) {
        b bVar2 = bVar;
        if (bVar2 != null) {
            return Boolean.valueOf(!bVar2.equals(g.k.F));
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "name", "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1", "invoke"));
    }
}
