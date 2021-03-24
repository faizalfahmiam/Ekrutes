package m0.h.a.c.w;

public class e extends d {
    @Override // m0.h.a.c.w.d
    public void a(m mVar, float f, float f2, float f3) {
        mVar.e(0.0f, f3 * f2, 180.0f, 180.0f - f);
        double d = (double) f3;
        double d2 = (double) f2;
        mVar.d((float) (Math.sin(Math.toRadians((double) f)) * d * d2), (float) (Math.sin(Math.toRadians((double) (90.0f - f))) * d * d2));
    }
}
