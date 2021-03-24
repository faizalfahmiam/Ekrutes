package m0.d.a.l.u.c0;

import android.graphics.Bitmap;

public class e implements d {
    @Override // m0.d.a.l.u.c0.d
    public void a(int i) {
    }

    @Override // m0.d.a.l.u.c0.d
    public void b() {
    }

    @Override // m0.d.a.l.u.c0.d
    public Bitmap c(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // m0.d.a.l.u.c0.d
    public Bitmap d(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // m0.d.a.l.u.c0.d
    public void e(Bitmap bitmap) {
        bitmap.recycle();
    }
}
