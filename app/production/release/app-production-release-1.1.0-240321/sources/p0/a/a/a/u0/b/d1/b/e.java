package p0.a.a.a.u0.b.d1.b;

import java.lang.annotation.Annotation;
import p0.a.a.a.u0.d.a.d0.a;
import p0.a.a.a.u0.d.a.d0.c;
import p0.a.a.a.u0.f.d;

public final class e extends d implements c {
    public final Annotation b;

    public e(d dVar, Annotation annotation) {
        super(dVar);
        this.b = annotation;
    }

    @Override // p0.a.a.a.u0.d.a.d0.c
    public a b() {
        return new c(this.b);
    }
}
