package m0.d.a.l.w.e;

import android.graphics.drawable.Drawable;

public final class c extends b<Drawable> {
    public c(Drawable drawable) {
        super(drawable);
    }

    @Override // m0.d.a.l.u.w
    public int b() {
        return Math.max(1, this.f.getIntrinsicHeight() * this.f.getIntrinsicWidth() * 4);
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: java.lang.Class<?>, java.lang.Class<android.graphics.drawable.Drawable> */
    @Override // m0.d.a.l.u.w
    public Class<Drawable> c() {
        return this.f.getClass();
    }

    @Override // m0.d.a.l.u.w
    public void d() {
    }
}
