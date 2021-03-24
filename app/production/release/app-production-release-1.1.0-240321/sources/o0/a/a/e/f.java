package o0.a.a.e;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import java.io.File;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p0.t;
import p0.z.b.l;
import p0.z.b.q;
import p0.z.c.i;
import x0.a.d;
import x0.a.g;
import x0.a.j.a;
import x0.a.m.e.b.b;
import x0.a.m.e.b.c;
import x0.a.m.e.b.e;

public class f {
    public static long a;
    public static ProgressDialog b;

    public static Bitmap a(File file, int i, int i2) {
        float f;
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i3 = 1;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        int i4 = options.outHeight;
        int i5 = options.outWidth;
        if (i4 > i2 || i5 > i) {
            int i6 = i4 / 2;
            int i7 = i5 / 2;
            while (i6 / i3 >= i2 && i7 / i3 >= i) {
                i3 *= 2;
            }
        }
        options.inSampleSize = i3;
        options.inJustDecodeBounds = false;
        Bitmap decodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        int attributeInt = new ExifInterface(file.getAbsolutePath()).getAttributeInt("Orientation", 0);
        Matrix matrix = new Matrix();
        if (attributeInt == 6) {
            f = 90.0f;
        } else if (attributeInt == 3) {
            f = 180.0f;
        } else {
            if (attributeInt == 8) {
                f = 270.0f;
            }
            return Bitmap.createBitmap(decodeFile, 0, 0, decodeFile.getWidth(), decodeFile.getHeight(), matrix, true);
        }
        matrix.postRotate(f);
        return Bitmap.createBitmap(decodeFile, 0, 0, decodeFile.getWidth(), decodeFile.getHeight(), matrix, true);
    }

    public static final void b(a aVar, long j, p0.z.b.a<t> aVar2) {
        if (aVar != null) {
            Long valueOf = Long.valueOf(j);
            Objects.requireNonNull(valueOf, "item is null");
            d d = new e(valueOf).d(x0.a.o.a.b);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            g gVar = x0.a.o.a.a;
            Objects.requireNonNull(timeUnit, "unit is null");
            Objects.requireNonNull(gVar, "scheduler is null");
            x0.a.m.e.b.f fVar = new x0.a.m.e.b.f(new b(d, j, timeUnit, gVar, false), new o0.a.a.e.i.d(aVar2));
            g gVar2 = x0.a.i.a.a.a;
            Objects.requireNonNull(gVar2, "scheduler == null");
            int i = x0.a.b.a;
            x0.a.m.b.b.a(i, "bufferSize");
            aVar.c(new x0.a.m.e.b.g(fVar, gVar2, false, i).a(o0.a.a.e.i.e.a, x0.a.m.b.a.d, x0.a.m.b.a.b, x0.a.m.b.a.c));
            return;
        }
        i.f("$this$delay");
        throw null;
    }

    public static final void c() {
        ProgressDialog progressDialog = b;
        if (progressDialog == null) {
            return;
        }
        if (progressDialog == null) {
            i.e();
            throw null;
        } else if (progressDialog.isShowing()) {
            ProgressDialog progressDialog2 = b;
            if (progressDialog2 != null) {
                progressDialog2.dismiss();
                b = null;
                return;
            }
            i.e();
            throw null;
        }
    }

    public static final void d(String str) {
        e1.a.a.a("LOGD").a(o0.b.a.a.a.h("Message : ", str), new Object[0]);
    }

    public static void e(a aVar, d dVar, l lVar, l lVar2, q qVar, int i) {
        if ((i & 2) != 0) {
            lVar = null;
        }
        if ((i & 8) != 0) {
            qVar = null;
        }
        if (aVar == null) {
            i.f("$this$route");
            throw null;
        } else if (dVar != null) {
            d d = dVar.d(x0.a.o.a.b);
            g gVar = new g(0, lVar);
            x0.a.l.b<? super x0.a.j.b> bVar = x0.a.m.b.a.c;
            x0.a.l.a aVar2 = x0.a.m.b.a.b;
            c cVar = new c(d, gVar, bVar, aVar2, aVar2);
            g gVar2 = x0.a.i.a.a.a;
            Objects.requireNonNull(gVar2, "scheduler == null");
            int i2 = x0.a.b.a;
            x0.a.m.b.b.a(i2, "bufferSize");
            aVar.c(new x0.a.m.e.b.g(cVar, gVar2, false, i2).a(new g(1, null), new o0.a.a.e.i.c(qVar), aVar2, bVar));
        } else {
            i.f("observable");
            throw null;
        }
    }

    public static final void f(Context context, String str) {
        if (context != null) {
            c();
            ProgressDialog progressDialog = new ProgressDialog(context);
            b = progressDialog;
            progressDialog.setMessage(str);
            ProgressDialog progressDialog2 = b;
            if (progressDialog2 != null) {
                progressDialog2.setCancelable(false);
                if ((context instanceof Activity) && !((Activity) context).isFinishing()) {
                    ProgressDialog progressDialog3 = b;
                    if (progressDialog3 != null) {
                        progressDialog3.show();
                    } else {
                        i.e();
                        throw null;
                    }
                }
            } else {
                i.e();
                throw null;
            }
        } else {
            i.f("context");
            throw null;
        }
    }

    public static final void g(Activity activity, Class<?> cls) {
        if (activity != null) {
            activity.startActivity(new Intent(activity, cls));
            activity.overridePendingTransition(17432576, 17432577);
            return;
        }
        i.f("activity");
        throw null;
    }
}
