package m0.h.a.b.e.e;

public final class d6 implements m5 {
    public final o5 a;
    public final String b;
    public final Object[] c;
    public final int d;

    public d6(o5 o5Var, String str, Object[] objArr) {
        this.a = o5Var;
        this.b = str;
        this.c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.d = charAt;
            return;
        }
        int i = charAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char charAt2 = str.charAt(i3);
            if (charAt2 >= 55296) {
                i |= (charAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            } else {
                this.d = i | (charAt2 << i2);
                return;
            }
        }
    }

    @Override // m0.h.a.b.e.e.m5
    public final int a() {
        return (this.d & 1) == 1 ? 1 : 2;
    }

    @Override // m0.h.a.b.e.e.m5
    public final boolean b() {
        return (this.d & 2) == 2;
    }

    @Override // m0.h.a.b.e.e.m5
    public final o5 c() {
        return this.a;
    }
}
