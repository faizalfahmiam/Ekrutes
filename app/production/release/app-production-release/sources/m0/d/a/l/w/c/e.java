package m0.d.a.l.w.c;

import android.graphics.Bitmap;
import java.util.Objects;
import m0.d.a.l.u.c0.d;
import m0.d.a.l.u.s;
import m0.d.a.l.u.w;
import m0.d.a.r.j;

public class e implements w<Bitmap>, s {
    public final Bitmap f;
    public final d g;

    public e(Bitmap bitmap, d dVar) {
        Objects.requireNonNull(bitmap, "Bitmap must not be null");
        this.f = bitmap;
        Objects.requireNonNull(dVar, "BitmapPool must not be null");
        this.g = dVar;
    }

    public static e e(Bitmap bitmap, d dVar) {
        if (bitmap == null) {
            return null;
        }
        return new e(bitmap, dVar);
    }

    @Override // m0.d.a.l.u.s
    public void a() {
        this.f.prepareToDraw();
    }

    @Override // m0.d.a.l.u.w
    public int b() {
        return j.d(this.f);
    }

    @Override // m0.d.a.l.u.w
    public Class<Bitmap> c() {
        return Bitmap.class;
    }

    @Override // m0.d.a.l.u.w
    public void d() {
        this.g.e(this.f);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // m0.d.a.l.u.w
    public Bitmap get() {
        return this.f;
    }
}
