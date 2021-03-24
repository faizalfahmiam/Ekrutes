package u0.f.b;

import com.karumi.dexter.BuildConfig;
import java.util.Arrays;
import java.util.Comparator;
import u0.f.b.b;

public class f extends b {
    public int f = 128;
    public g[] g = new g[128];
    public g[] h = new g[128];
    public int i = 0;
    public b j = new b(this);

    public class a implements Comparator<g> {
        public a(f fVar) {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public int compare(g gVar, g gVar2) {
            return gVar.b - gVar2.b;
        }
    }

    public class b implements Comparable {
        public g f;

        public b(f fVar) {
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            return this.f.b - ((g) obj).b;
        }

        public String toString() {
            String str = "[ ";
            if (this.f != null) {
                for (int i = 0; i < 9; i++) {
                    StringBuilder s = o0.b.a.a.a.s(str);
                    s.append(this.f.h[i]);
                    s.append(" ");
                    str = s.toString();
                }
            }
            StringBuilder v = o0.b.a.a.a.v(str, "] ");
            v.append(this.f);
            return v.toString();
        }
    }

    public f(c cVar) {
        super(cVar);
    }

    @Override // u0.f.b.d.a, u0.f.b.b
    public void a(g gVar) {
        this.j.f = gVar;
        Arrays.fill(gVar.h, 0.0f);
        gVar.h[gVar.d] = 1.0f;
        m(gVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0035, code lost:
        r6 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0053, code lost:
        if (r8 < r7) goto L_0x0057;
     */
    @Override // u0.f.b.d.a, u0.f.b.b
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public u0.f.b.g b(u0.f.b.d r11, boolean[] r12) {
        /*
        // Method dump skipped, instructions count: 102
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.f.b.f.b(u0.f.b.d, boolean[]):u0.f.b.g");
    }

    @Override // u0.f.b.d.a, u0.f.b.b
    public void clear() {
        this.i = 0;
        this.b = 0.0f;
    }

    @Override // u0.f.b.d.a, u0.f.b.b
    public boolean isEmpty() {
        return this.i == 0;
    }

    @Override // u0.f.b.b
    public void l(d dVar, b bVar, boolean z) {
        g gVar = bVar.a;
        if (gVar != null) {
            b.a aVar = bVar.d;
            int e = aVar.e();
            for (int i2 = 0; i2 < e; i2++) {
                g i3 = aVar.i(i2);
                float a2 = aVar.a(i2);
                b bVar2 = this.j;
                bVar2.f = i3;
                boolean z2 = true;
                if (i3.a) {
                    for (int i4 = 0; i4 < 9; i4++) {
                        float[] fArr = bVar2.f.h;
                        fArr[i4] = (gVar.h[i4] * a2) + fArr[i4];
                        if (Math.abs(fArr[i4]) < 1.0E-4f) {
                            bVar2.f.h[i4] = 0.0f;
                        } else {
                            z2 = false;
                        }
                    }
                    if (z2) {
                        f.this.n(bVar2.f);
                    }
                    z2 = false;
                } else {
                    for (int i5 = 0; i5 < 9; i5++) {
                        float f2 = gVar.h[i5];
                        if (f2 != 0.0f) {
                            float f3 = f2 * a2;
                            if (Math.abs(f3) < 1.0E-4f) {
                                f3 = 0.0f;
                            }
                            bVar2.f.h[i5] = f3;
                        } else {
                            bVar2.f.h[i5] = 0.0f;
                        }
                    }
                }
                if (z2) {
                    m(i3);
                }
                this.b = (bVar.b * a2) + this.b;
            }
            n(gVar);
        }
    }

    public final void m(g gVar) {
        int i2;
        int i3 = this.i + 1;
        g[] gVarArr = this.g;
        if (i3 > gVarArr.length) {
            g[] gVarArr2 = (g[]) Arrays.copyOf(gVarArr, gVarArr.length * 2);
            this.g = gVarArr2;
            this.h = (g[]) Arrays.copyOf(gVarArr2, gVarArr2.length * 2);
        }
        g[] gVarArr3 = this.g;
        int i4 = this.i;
        gVarArr3[i4] = gVar;
        int i5 = i4 + 1;
        this.i = i5;
        if (i5 > 1 && gVarArr3[i5 - 1].b > gVar.b) {
            int i6 = 0;
            while (true) {
                i2 = this.i;
                if (i6 >= i2) {
                    break;
                }
                this.h[i6] = this.g[i6];
                i6++;
            }
            Arrays.sort(this.h, 0, i2, new a(this));
            for (int i7 = 0; i7 < this.i; i7++) {
                this.g[i7] = this.h[i7];
            }
        }
        gVar.a = true;
        gVar.a(this);
    }

    public final void n(g gVar) {
        int i2 = 0;
        while (i2 < this.i) {
            if (this.g[i2] == gVar) {
                while (true) {
                    int i3 = this.i;
                    if (i2 < i3 - 1) {
                        g[] gVarArr = this.g;
                        int i4 = i2 + 1;
                        gVarArr[i2] = gVarArr[i4];
                        i2 = i4;
                    } else {
                        this.i = i3 - 1;
                        gVar.a = false;
                        return;
                    }
                }
            } else {
                i2++;
            }
        }
    }

    @Override // u0.f.b.b
    public String toString() {
        StringBuilder v = o0.b.a.a.a.v(BuildConfig.FLAVOR, " goal -> (");
        v.append(this.b);
        v.append(") : ");
        String sb = v.toString();
        for (int i2 = 0; i2 < this.i; i2++) {
            this.j.f = this.g[i2];
            StringBuilder s = o0.b.a.a.a.s(sb);
            s.append(this.j);
            s.append(" ");
            sb = s.toString();
        }
        return sb;
    }
}
