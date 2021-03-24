package m0.d.a.l.w.c;

import m0.d.a.l.n;

public abstract class l {
    public static final l a = new c();
    public static final l b = new a();
    public static final l c;
    public static final l d = new d();
    public static final l e;
    public static final n<l> f;
    public static final boolean g = true;

    public static class a extends l {
        @Override // m0.d.a.l.w.c.l
        public e a(int i, int i2, int i3, int i4) {
            e eVar = e.QUALITY;
            return (b(i, i2, i3, i4) != 1.0f && !l.g) ? e.MEMORY : eVar;
        }

        @Override // m0.d.a.l.w.c.l
        public float b(int i, int i2, int i3, int i4) {
            return Math.min(1.0f, l.a.b(i, i2, i3, i4));
        }
    }

    public static class b extends l {
        @Override // m0.d.a.l.w.c.l
        public e a(int i, int i2, int i3, int i4) {
            return e.QUALITY;
        }

        @Override // m0.d.a.l.w.c.l
        public float b(int i, int i2, int i3, int i4) {
            return Math.max(((float) i3) / ((float) i), ((float) i4) / ((float) i2));
        }
    }

    public static class c extends l {
        @Override // m0.d.a.l.w.c.l
        public e a(int i, int i2, int i3, int i4) {
            return l.g ? e.QUALITY : e.MEMORY;
        }

        @Override // m0.d.a.l.w.c.l
        public float b(int i, int i2, int i3, int i4) {
            if (l.g) {
                return Math.min(((float) i3) / ((float) i), ((float) i4) / ((float) i2));
            }
            int max = Math.max(i2 / i4, i / i3);
            if (max == 0) {
                return 1.0f;
            }
            return 1.0f / ((float) Integer.highestOneBit(max));
        }
    }

    public static class d extends l {
        @Override // m0.d.a.l.w.c.l
        public e a(int i, int i2, int i3, int i4) {
            return e.QUALITY;
        }

        @Override // m0.d.a.l.w.c.l
        public float b(int i, int i2, int i3, int i4) {
            return 1.0f;
        }
    }

    public enum e {
        MEMORY,
        QUALITY
    }

    static {
        b bVar = new b();
        c = bVar;
        e = bVar;
        f = n.a("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", bVar);
    }

    public abstract e a(int i, int i2, int i3, int i4);

    public abstract float b(int i, int i2, int i3, int i4);
}
