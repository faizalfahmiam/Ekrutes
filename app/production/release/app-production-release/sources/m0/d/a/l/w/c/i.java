package m0.d.a.l.w.c;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.security.MessageDigest;
import m0.d.a.l.m;
import m0.d.a.l.u.c0.d;

public class i extends f {
    public static final byte[] b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(m.a);

    @Override // m0.d.a.l.m
    public void b(MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    @Override // m0.d.a.l.w.c.f
    public Bitmap c(d dVar, Bitmap bitmap, int i, int i2) {
        float f;
        float f2;
        Paint paint = z.a;
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float f3 = 0.0f;
        if (bitmap.getWidth() * i2 > bitmap.getHeight() * i) {
            f2 = ((float) i2) / ((float) bitmap.getHeight());
            f3 = (((float) i) - (((float) bitmap.getWidth()) * f2)) * 0.5f;
            f = 0.0f;
        } else {
            f2 = ((float) i) / ((float) bitmap.getWidth());
            f = (((float) i2) - (((float) bitmap.getHeight()) * f2)) * 0.5f;
        }
        matrix.setScale(f2, f2);
        matrix.postTranslate((float) ((int) (f3 + 0.5f)), (float) ((int) (f + 0.5f)));
        Bitmap d = dVar.d(i, i2, z.c(bitmap));
        d.setHasAlpha(bitmap.hasAlpha());
        z.a(bitmap, d, matrix);
        return d;
    }

    @Override // m0.d.a.l.m
    public boolean equals(Object obj) {
        return obj instanceof i;
    }

    @Override // m0.d.a.l.m
    public int hashCode() {
        return -599754482;
    }
}
