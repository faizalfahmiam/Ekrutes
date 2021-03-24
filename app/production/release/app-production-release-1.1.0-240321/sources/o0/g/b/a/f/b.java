package o0.g.b.a.f;

import o0.b.a.a.a;
import o0.g.b.a.c.i;

public class b {
    public float a = Float.NaN;
    public float b = Float.NaN;
    public int c;
    public float d;
    public float e;

    public b(float f, float f2, float f3, float f4, int i, i.a aVar) {
        this.a = f;
        this.b = f2;
        this.c = i;
    }

    public String toString() {
        StringBuilder s = a.s("Highlight, x: ");
        s.append(this.a);
        s.append(", y: ");
        s.append(this.b);
        s.append(", dataSetIndex: ");
        s.append(this.c);
        s.append(", stackIndex (only stacked barentry): ");
        s.append(-1);
        return s.toString();
    }
}
