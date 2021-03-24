package o0.g.b.a.c;

public class i extends a {
    public boolean q = true;
    public boolean r = true;
    public float s = 10.0f;
    public float t = 10.0f;

    public enum a {
        LEFT,
        RIGHT
    }

    public i(a aVar) {
        this.b = 0.0f;
    }

    public void c(float f, float f2) {
        if (Math.abs(f2 - f) == 0.0f) {
            f2 += 1.0f;
            f -= 1.0f;
        }
        float abs = Math.abs(f2 - f);
        float f3 = f - ((abs / 100.0f) * this.t);
        this.o = f3;
        float f4 = ((abs / 100.0f) * this.s) + f2;
        this.n = f4;
        this.p = Math.abs(f3 - f4);
    }
}
