package p0.z.c;

import java.io.Serializable;
import p0.a.e;

public abstract class b implements p0.a.b, Serializable {
    public static final /* synthetic */ int h = 0;
    public transient p0.a.b f;
    public final Object g;

    public static class a implements Serializable {
        public static final a f = new a();
    }

    public b() {
        this.g = a.f;
    }

    public b(Object obj) {
        this.g = obj;
    }

    public p0.a.b a() {
        p0.a.b bVar = this.f;
        if (bVar != null) {
            return bVar;
        }
        p0.a.b c = c();
        this.f = c;
        return c;
    }

    public abstract p0.a.b c();

    @Override // p0.a.b
    public String d() {
        throw new AbstractMethodError();
    }

    public e f() {
        throw new AbstractMethodError();
    }

    public String j() {
        throw new AbstractMethodError();
    }
}
