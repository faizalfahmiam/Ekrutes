package p0.a.a.a.u0.b.d1.b;

import com.karumi.dexter.BuildConfig;
import java.lang.annotation.Annotation;
import java.util.Collection;
import p0.a.a.a.u0.d.a.d0.a;
import p0.a.a.a.u0.d.a.d0.v;
import p0.a.a.a.u0.d.a.d0.y;
import p0.a.a.a.u0.f.b;
import p0.a.a.a.u0.f.d;
import p0.z.c.i;

public final class f0 extends u implements y {
    public final d0 a;
    public final Annotation[] b;
    public final String c;
    public final boolean d;

    public f0(d0 d0Var, Annotation[] annotationArr, String str, boolean z) {
        if (annotationArr != null) {
            this.a = d0Var;
            this.b = annotationArr;
            this.c = str;
            this.d = z;
            return;
        }
        i.f("reflectAnnotations");
        throw null;
    }

    @Override // p0.a.a.a.u0.d.a.d0.y
    public boolean K() {
        return this.d;
    }

    @Override // p0.a.a.a.u0.d.a.d0.y
    public v b() {
        return this.a;
    }

    @Override // p0.a.a.a.u0.d.a.d0.y
    public d d() {
        String str = this.c;
        if (str != null) {
            return d.m(str);
        }
        return null;
    }

    @Override // p0.a.a.a.u0.d.a.d0.d
    public a k(b bVar) {
        if (bVar != null) {
            return o0.k.a.a.g0(this.b, bVar);
        }
        i.f("fqName");
        throw null;
    }

    @Override // p0.a.a.a.u0.d.a.d0.d
    public Collection r() {
        return o0.k.a.a.r0(this.b);
    }

    @Override // p0.a.a.a.u0.d.a.d0.d
    public boolean s() {
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(f0.class.getName());
        sb.append(": ");
        sb.append(this.d ? "vararg " : BuildConfig.FLAVOR);
        String str = this.c;
        sb.append(str != null ? d.m(str) : null);
        sb.append(": ");
        sb.append(this.a);
        return sb.toString();
    }
}
