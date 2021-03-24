package n0.a.a.a.u0.d.b.w;

import n0.a.a.a.u0.d.b.w.b;

public class c extends b.AbstractC0147b {
    public final /* synthetic */ b.c b;

    public c(b.c cVar) {
        this.b = cVar;
    }

    @Override // n0.a.a.a.u0.d.b.w.b.AbstractC0147b
    public void e(String[] strArr) {
        if (strArr != null) {
            b.this.f = strArr;
        } else {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1", "visitEnd"));
        }
    }
}
