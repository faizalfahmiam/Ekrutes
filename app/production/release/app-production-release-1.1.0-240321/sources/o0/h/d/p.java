package o0.h.d;

import o0.h.a.c.a;

public class p {
    public final float a;
    public final float b;

    public p(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(p pVar, p pVar2) {
        return a.h(pVar.a, pVar.b, pVar2.a, pVar2.b);
    }

    public static void b(p[] pVarArr) {
        p pVar;
        p pVar2;
        p pVar3;
        float a2 = a(pVarArr[0], pVarArr[1]);
        float a3 = a(pVarArr[1], pVarArr[2]);
        float a4 = a(pVarArr[0], pVarArr[2]);
        if (a3 >= a2 && a3 >= a4) {
            pVar3 = pVarArr[0];
            pVar2 = pVarArr[1];
            pVar = pVarArr[2];
        } else if (a4 < a3 || a4 < a2) {
            pVar3 = pVarArr[2];
            pVar2 = pVarArr[0];
            pVar = pVarArr[1];
        } else {
            pVar3 = pVarArr[1];
            pVar2 = pVarArr[0];
            pVar = pVarArr[2];
        }
        float f = pVar3.a;
        float f2 = pVar3.b;
        if (((pVar2.b - f2) * (pVar.a - f)) - ((pVar2.a - f) * (pVar.b - f2)) < 0.0f) {
            pVar = pVar2;
            pVar2 = pVar;
        }
        pVarArr[0] = pVar2;
        pVarArr[1] = pVar3;
        pVarArr[2] = pVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            p pVar = (p) obj;
            return this.a == pVar.a && this.b == pVar.b;
        }
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.b) + (Float.floatToIntBits(this.a) * 31);
    }

    public final String toString() {
        return "(" + this.a + ',' + this.b + ')';
    }
}
