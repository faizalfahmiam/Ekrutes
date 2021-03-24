package o0.h.a.b.e.e;

public final class e4 implements p5 {
    public static final e4 a = new e4();

    @Override // o0.h.a.b.e.e.p5
    public final boolean a(Class<?> cls) {
        return g4.class.isAssignableFrom(cls);
    }

    @Override // o0.h.a.b.e.e.p5
    public final m5 b(Class<?> cls) {
        if (!g4.class.isAssignableFrom(cls)) {
            String name = cls.getName();
            throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
        }
        try {
            return (m5) g4.l(cls.asSubclass(g4.class)).p(3, null, null);
        } catch (Exception e) {
            String name2 = cls.getName();
            throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
        }
    }
}
