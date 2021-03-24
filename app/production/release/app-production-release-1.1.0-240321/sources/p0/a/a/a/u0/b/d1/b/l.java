package p0.a.a.a.u0.b.d1.b;

import java.lang.reflect.Field;
import p0.a.e;
import p0.z.c.h;
import p0.z.c.i;
import p0.z.c.u;

public final /* synthetic */ class l extends h implements p0.z.b.l<Field, w> {
    public static final l j = new l();

    public l() {
        super(1);
    }

    @Override // p0.z.c.b, p0.a.b
    public final String d() {
        return "<init>";
    }

    @Override // p0.z.c.b
    public final e f() {
        return u.a(w.class);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public w i(Field field) {
        Field field2 = field;
        if (field2 != null) {
            return new w(field2);
        }
        i.f("p1");
        throw null;
    }

    @Override // p0.z.c.b
    public final String j() {
        return "<init>(Ljava/lang/reflect/Field;)V";
    }
}
