package m0.g.a.a.g;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.io.File;
import java.io.IOException;
import n0.z.c.i;
import s0.k.a.a;

public final class f {
    public static final Bitmap a(File file, float f, float f2) {
        int i;
        int i2;
        int i3;
        Bitmap bitmap;
        Bitmap bitmap2;
        IOException e;
        int i4;
        int i5;
        float f3 = f2;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        Bitmap decodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        int i6 = options.outHeight;
        int i7 = options.outWidth;
        float f4 = (float) i7;
        float f5 = (float) i6;
        float f6 = f4 / f5;
        float f7 = f / f3;
        if (f5 > f3 || f4 > f) {
            if (f6 < f7) {
                i5 = (int) ((f3 / f5) * f4);
                i4 = (int) f3;
            } else {
                if (f6 > f7) {
                    f3 = (f / f4) * f5;
                }
                i4 = (int) f3;
                i5 = (int) f;
            }
            i = i4;
            i2 = i5;
        } else {
            i = i6;
            i2 = i7;
        }
        if (i6 > i || i7 > i2) {
            int i8 = i6 / 2;
            int i9 = i7 / 2;
            i3 = 2;
            while (i8 / i3 >= i && i9 / i3 >= i2) {
                i3 *= 2;
            }
        } else {
            i3 = 1;
        }
        options.inSampleSize = i3;
        options.inJustDecodeBounds = false;
        if (decodeFile != null) {
            int i10 = (options.outHeight / i3) * (options.outWidth / i3);
            Bitmap.Config config = decodeFile.getConfig();
            i.b(config, "candidate.config");
            int i11 = e.a[config.ordinal()];
            int i12 = 4;
            if (i11 != 1) {
                i12 = (i11 == 2 || i11 == 3) ? 2 : 1;
            }
            if (i10 * i12 <= decodeFile.getAllocationByteCount()) {
                options.inMutable = true;
                options.inBitmap = decodeFile;
            }
        }
        options.inTempStorage = new byte[16384];
        try {
            decodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        } catch (OutOfMemoryError e2) {
            e2.printStackTrace();
        }
        try {
            bitmap = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
        } catch (OutOfMemoryError e3) {
            e3.printStackTrace();
            bitmap = null;
        }
        float f8 = (float) i2;
        float f9 = f8 / ((float) options.outWidth);
        float f10 = (float) i;
        float f11 = f10 / ((float) options.outHeight);
        float f12 = f8 / 2.0f;
        float f13 = f10 / 2.0f;
        Matrix matrix = new Matrix();
        matrix.setScale(f9, f11, f12, f13);
        if (bitmap != null) {
            Canvas canvas = new Canvas(bitmap);
            canvas.setMatrix(matrix);
            if (decodeFile != null) {
                canvas.drawBitmap(decodeFile, f12 - ((float) (decodeFile.getWidth() / 2)), f13 - ((float) (decodeFile.getHeight() / 2)), new Paint(2));
                decodeFile.recycle();
                try {
                    int d = new a(file.getAbsolutePath()).d("Orientation", 0);
                    Matrix matrix2 = new Matrix();
                    if (d == 6) {
                        matrix2.postRotate(90.0f);
                    } else if (d == 3) {
                        matrix2.postRotate(180.0f);
                    } else if (d == 8) {
                        matrix2.postRotate(270.0f);
                    }
                    bitmap2 = bitmap;
                    try {
                        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix2, true);
                    } catch (IOException e4) {
                        e = e4;
                    }
                } catch (IOException e5) {
                    e = e5;
                    bitmap2 = bitmap;
                    e.printStackTrace();
                    return bitmap2;
                }
            } else {
                i.e();
                throw null;
            }
        } else {
            i.e();
            throw null;
        }
    }
}
