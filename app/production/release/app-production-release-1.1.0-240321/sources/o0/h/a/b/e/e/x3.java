package o0.h.a.b.e.e;

public final class x3 {
    public static final v3<?> a = new u3();
    public static final v3<?> b;

    static {
        v3<?> v3Var;
        try {
            v3Var = (v3) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            v3Var = null;
        }
        b = v3Var;
    }
}
