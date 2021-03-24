package o0.h.d.s.k;

import o0.h.d.j;
import o0.h.d.p;
import o0.h.d.s.b;

public final class a {
    public final b a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    public a(b bVar, int i, int i2, int i3) {
        this.a = bVar;
        int i4 = bVar.g;
        this.b = i4;
        int i5 = bVar.f;
        this.c = i5;
        int i6 = i / 2;
        int i7 = i2 - i6;
        this.d = i7;
        int i8 = i2 + i6;
        this.e = i8;
        int i9 = i3 - i6;
        this.g = i9;
        int i10 = i3 + i6;
        this.f = i10;
        if (i9 < 0 || i7 < 0 || i10 >= i4 || i8 >= i5) {
            throw j.h;
        }
    }

    public final boolean a(int i, int i2, int i3, boolean z) {
        if (z) {
            while (i <= i2) {
                if (this.a.c(i, i3)) {
                    return true;
                }
                i++;
            }
            return false;
        }
        while (i <= i2) {
            if (this.a.c(i3, i)) {
                return true;
            }
            i++;
        }
        return false;
    }

    public p[] b() {
        boolean z;
        int i = this.d;
        int i2 = this.e;
        int i3 = this.g;
        int i4 = this.f;
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        while (true) {
            if (!z2) {
                z = false;
                break;
            }
            boolean z8 = true;
            boolean z9 = false;
            while (true) {
                if ((z8 || !z3) && i2 < this.c) {
                    z8 = a(i3, i4, i2, false);
                    if (z8) {
                        i2++;
                        z3 = true;
                        z9 = true;
                    } else if (!z3) {
                        i2++;
                    }
                }
            }
            if (i2 >= this.c) {
                break;
            }
            boolean z10 = true;
            while (true) {
                if ((z10 || !z4) && i4 < this.b) {
                    z10 = a(i, i2, i4, true);
                    if (z10) {
                        i4++;
                        z4 = true;
                        z9 = true;
                    } else if (!z4) {
                        i4++;
                    }
                }
            }
            if (i4 >= this.b) {
                break;
            }
            boolean z11 = true;
            while (true) {
                if ((z11 || !z5) && i >= 0) {
                    z11 = a(i3, i4, i, false);
                    if (z11) {
                        i--;
                        z5 = true;
                        z9 = true;
                    } else if (!z5) {
                        i--;
                    }
                }
            }
            if (i < 0) {
                break;
            }
            z2 = z9;
            boolean z12 = true;
            while (true) {
                if ((z12 || !z7) && i3 >= 0) {
                    z12 = a(i, i2, i3, true);
                    if (z12) {
                        i3--;
                        z2 = true;
                        z7 = true;
                    } else if (!z7) {
                        i3--;
                    }
                }
            }
            if (i3 < 0) {
                break;
            } else if (z2) {
                z6 = true;
            }
        }
        z = true;
        if (z || !z6) {
            throw j.h;
        }
        int i5 = i2 - i;
        p pVar = null;
        p pVar2 = null;
        int i6 = 1;
        while (pVar2 == null && i6 < i5) {
            pVar2 = c((float) i, (float) (i4 - i6), (float) (i + i6), (float) i4);
            i6++;
        }
        if (pVar2 != null) {
            p pVar3 = null;
            int i7 = 1;
            while (pVar3 == null && i7 < i5) {
                pVar3 = c((float) i, (float) (i3 + i7), (float) (i + i7), (float) i3);
                i7++;
            }
            if (pVar3 != null) {
                p pVar4 = null;
                int i8 = 1;
                while (pVar4 == null && i8 < i5) {
                    pVar4 = c((float) i2, (float) (i3 + i8), (float) (i2 - i8), (float) i3);
                    i8++;
                }
                if (pVar4 != null) {
                    int i9 = 1;
                    while (pVar == null && i9 < i5) {
                        pVar = c((float) i2, (float) (i4 - i9), (float) (i2 - i9), (float) i4);
                        i9++;
                    }
                    if (pVar != null) {
                        float f2 = pVar.a;
                        float f3 = pVar.b;
                        float f4 = pVar2.a;
                        float f5 = pVar2.b;
                        float f6 = pVar4.a;
                        float f7 = pVar4.b;
                        float f8 = pVar3.a;
                        float f9 = pVar3.b;
                        if (f2 < ((float) this.c) / 2.0f) {
                            return new p[]{new p(f8 - 1.0f, f9 + 1.0f), new p(f4 + 1.0f, f5 + 1.0f), new p(f6 - 1.0f, f7 - 1.0f), new p(f2 + 1.0f, f3 - 1.0f)};
                        }
                        return new p[]{new p(f8 + 1.0f, f9 + 1.0f), new p(f4 + 1.0f, f5 - 1.0f), new p(f6 - 1.0f, f7 + 1.0f), new p(f2 - 1.0f, f3 - 1.0f)};
                    }
                    throw j.h;
                }
                throw j.h;
            }
            throw j.h;
        }
        throw j.h;
    }

    public final p c(float f2, float f3, float f4, float f5) {
        int y = o0.h.a.c.a.y(o0.h.a.c.a.h(f2, f3, f4, f5));
        float f6 = (float) y;
        float f7 = (f4 - f2) / f6;
        float f8 = (f5 - f3) / f6;
        for (int i = 0; i < y; i++) {
            float f9 = (float) i;
            int y2 = o0.h.a.c.a.y((f9 * f7) + f2);
            int y3 = o0.h.a.c.a.y((f9 * f8) + f3);
            if (this.a.c(y2, y3)) {
                return new p((float) y2, (float) y3);
            }
        }
        return null;
    }
}
