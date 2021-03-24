package m0.d.a.l.w.c;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.Log;
import java.security.MessageDigest;
import m0.d.a.l.m;
import m0.d.a.l.u.c0.d;

public class j extends f {
    public static final byte[] b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(m.a);

    @Override // m0.d.a.l.m
    public void b(MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    @Override // m0.d.a.l.w.c.f
    public Bitmap c(d dVar, Bitmap bitmap, int i, int i2) {
        Paint paint = z.a;
        if (bitmap.getWidth() > i || bitmap.getHeight() > i2) {
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "requested target size too big for input, fit centering instead");
            }
            return z.b(dVar, bitmap, i, i2);
        } else if (!Log.isLoggable("TransformationUtils", 2)) {
            return bitmap;
        } else {
            Log.v("TransformationUtils", "requested target size larger or equal to input, returning input");
            return bitmap;
        }
    }

    @Override // m0.d.a.l.m
    public boolean equals(Object obj) {
        return obj instanceof j;
    }

    @Override // m0.d.a.l.m
    public int hashCode() {
        return -670243078;
    }
}
