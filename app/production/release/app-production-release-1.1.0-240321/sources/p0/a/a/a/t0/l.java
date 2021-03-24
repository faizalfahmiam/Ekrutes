package p0.a.a.a.t0;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import p0.z.c.i;

public final class l implements h {
    public static final l a = new l();

    @Override // p0.a.a.a.t0.h
    public Object e(Object[] objArr) {
        if (objArr != null) {
            throw new UnsupportedOperationException("call/callBy are not supported for this declaration.");
        }
        i.f("args");
        throw null;
    }

    @Override // p0.a.a.a.t0.h
    public Type i() {
        Class cls = Void.TYPE;
        i.b(cls, "Void.TYPE");
        return cls;
    }

    @Override // p0.a.a.a.t0.h
    public List<Type> j() {
        return p0.v.l.f;
    }

    @Override // p0.a.a.a.t0.h
    public /* bridge */ /* synthetic */ Member k() {
        return null;
    }
}
