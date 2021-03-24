package o0.h.a.b.e.e;

public final class x5 {
    public static final v5 a;
    public static final v5 b = new y5();

    static {
        v5 v5Var;
        try {
            v5Var = (v5) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            v5Var = null;
        }
        a = v5Var;
    }
}
