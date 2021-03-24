package z0;

public final class v {
    public static u a;
    public static long b;
    public static final v c = new v();

    public final void a(u uVar) {
        if (!(uVar.f == null && uVar.g == null)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        } else if (!uVar.d) {
            synchronized (this) {
                long j = b + ((long) 8192);
                if (j <= 65536) {
                    b = j;
                    uVar.f = a;
                    uVar.c = 0;
                    uVar.b = 0;
                    a = uVar;
                }
            }
        }
    }

    public final u b() {
        synchronized (this) {
            u uVar = a;
            if (uVar == null) {
                return new u();
            }
            a = uVar.f;
            uVar.f = null;
            b -= (long) 8192;
            return uVar;
        }
    }
}
