package a1.l0.i;

import p0.z.c.f;

/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
public final class b extends Enum<b> {
    public static final b g;
    public static final b h;
    public static final b i;
    public static final b j;
    public static final b k;
    public static final b l;
    public static final /* synthetic */ b[] m;
    public static final a n = new a(null);
    public final int f;

    public static final class a {
        public a(f fVar) {
        }
    }

    static {
        b bVar = new b("NO_ERROR", 0, 0);
        g = bVar;
        b bVar2 = new b("PROTOCOL_ERROR", 1, 1);
        h = bVar2;
        b bVar3 = new b("INTERNAL_ERROR", 2, 2);
        i = bVar3;
        b bVar4 = new b("FLOW_CONTROL_ERROR", 3, 3);
        j = bVar4;
        b bVar5 = new b("REFUSED_STREAM", 7, 7);
        k = bVar5;
        b bVar6 = new b("CANCEL", 8, 8);
        l = bVar6;
        m = new b[]{bVar, bVar2, bVar3, bVar4, new b("SETTINGS_TIMEOUT", 4, 4), new b("STREAM_CLOSED", 5, 5), new b("FRAME_SIZE_ERROR", 6, 6), bVar5, bVar6, new b("COMPRESSION_ERROR", 9, 9), new b("CONNECT_ERROR", 10, 10), new b("ENHANCE_YOUR_CALM", 11, 11), new b("INADEQUATE_SECURITY", 12, 12), new b("HTTP_1_1_REQUIRED", 13, 13)};
    }

    public b(String str, int i2, int i3) {
        this.f = i3;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) m.clone();
    }
}
