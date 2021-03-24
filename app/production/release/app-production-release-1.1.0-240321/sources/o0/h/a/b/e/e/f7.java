package o0.h.a.b.e.e;

/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
public class f7 extends Enum<f7> {
    public static final f7 h;
    public static final f7 i;
    public static final f7 j;
    public static final f7 k;
    public static final f7 l;
    public static final f7 m;
    public static final f7 n;
    public static final f7 o;
    public static final f7 p;
    public static final f7 q;
    public static final f7 r;
    public static final f7 s;
    public static final f7 t;
    public static final f7 u;
    public static final f7 v;
    public static final f7 w;
    public static final f7 x;
    public static final f7 y;
    public static final /* synthetic */ f7[] z;
    public final m7 f;
    public final int g;

    static {
        f7 f7Var = new f7("DOUBLE", 0, m7.DOUBLE, 1);
        h = f7Var;
        f7 f7Var2 = new f7("FLOAT", 1, m7.FLOAT, 5);
        i = f7Var2;
        m7 m7Var = m7.LONG;
        f7 f7Var3 = new f7("INT64", 2, m7Var, 0);
        j = f7Var3;
        f7 f7Var4 = new f7("UINT64", 3, m7Var, 0);
        k = f7Var4;
        m7 m7Var2 = m7.INT;
        f7 f7Var5 = new f7("INT32", 4, m7Var2, 0);
        l = f7Var5;
        f7 f7Var6 = new f7("FIXED64", 5, m7Var, 1);
        m = f7Var6;
        f7 f7Var7 = new f7("FIXED32", 6, m7Var2, 5);
        n = f7Var7;
        f7 f7Var8 = new f7("BOOL", 7, m7.BOOLEAN, 0);
        o = f7Var8;
        i7 i7Var = new i7("STRING", m7.STRING);
        p = i7Var;
        m7 m7Var3 = m7.MESSAGE;
        h7 h7Var = new h7("GROUP", m7Var3);
        q = h7Var;
        k7 k7Var = new k7("MESSAGE", m7Var3);
        r = k7Var;
        j7 j7Var = new j7("BYTES", m7.BYTE_STRING);
        s = j7Var;
        f7 f7Var9 = new f7("UINT32", 12, m7Var2, 0);
        t = f7Var9;
        f7 f7Var10 = new f7("ENUM", 13, m7.ENUM, 0);
        u = f7Var10;
        f7 f7Var11 = new f7("SFIXED32", 14, m7Var2, 5);
        v = f7Var11;
        f7 f7Var12 = new f7("SFIXED64", 15, m7Var, 1);
        w = f7Var12;
        f7 f7Var13 = new f7("SINT32", 16, m7Var2, 0);
        x = f7Var13;
        f7 f7Var14 = new f7("SINT64", 17, m7Var, 0);
        y = f7Var14;
        z = new f7[]{f7Var, f7Var2, f7Var3, f7Var4, f7Var5, f7Var6, f7Var7, f7Var8, i7Var, h7Var, k7Var, j7Var, f7Var9, f7Var10, f7Var11, f7Var12, f7Var13, f7Var14};
    }

    public f7(String str, int i2, m7 m7Var, int i3) {
        this.f = m7Var;
        this.g = i3;
    }

    public f7(String str, int i2, m7 m7Var, int i3, g7 g7Var) {
        this.f = m7Var;
        this.g = i3;
    }

    public static f7[] values() {
        return (f7[]) z.clone();
    }
}
