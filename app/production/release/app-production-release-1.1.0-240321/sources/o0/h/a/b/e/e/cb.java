package o0.h.a.b.e.e;

public final class cb implements za {
    public static final z1<Boolean> a;
    public static final z1<Double> b;
    public static final z1<Long> c;
    public static final z1<Long> d;
    public static final z1<String> e;

    static {
        g2 g2Var = new g2(a2.a("com.google.android.gms.measurement"));
        a = g2Var.c("measurement.test.boolean_flag", false);
        Object obj = z1.f;
        b = new d2(g2Var, "measurement.test.double_flag", Double.valueOf(-3.0d), true);
        c = g2Var.a("measurement.test.int_flag", -2);
        d = g2Var.a("measurement.test.long_flag", -1);
        e = g2Var.b("measurement.test.string_flag", "---");
    }

    @Override // o0.h.a.b.e.e.za
    public final boolean a() {
        return a.d().booleanValue();
    }

    @Override // o0.h.a.b.e.e.za
    public final double b() {
        return b.d().doubleValue();
    }

    @Override // o0.h.a.b.e.e.za
    public final long c() {
        return c.d().longValue();
    }

    @Override // o0.h.a.b.e.e.za
    public final long d() {
        return d.d().longValue();
    }

    @Override // o0.h.a.b.e.e.za
    public final String e() {
        return e.d();
    }
}
