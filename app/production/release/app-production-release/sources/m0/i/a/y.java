package m0.i.a;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.NetworkInfo;
import java.util.Objects;
import m0.i.a.t;
import z0.z;

public abstract class y {
    public static void a(int i, int i2, int i3, int i4, BitmapFactory.Options options, w wVar) {
        int i5;
        double d;
        if (i4 > i2 || i3 > i) {
            if (i2 == 0) {
                d = (double) (((float) i3) / ((float) i));
            } else if (i == 0) {
                d = (double) (((float) i4) / ((float) i2));
            } else {
                int floor = (int) Math.floor((double) (((float) i4) / ((float) i2)));
                int floor2 = (int) Math.floor((double) (((float) i3) / ((float) i)));
                i5 = wVar.j ? Math.max(floor, floor2) : Math.min(floor, floor2);
            }
            i5 = (int) Math.floor(d);
        } else {
            i5 = 1;
        }
        options.inSampleSize = i5;
        options.inJustDecodeBounds = false;
    }

    public static void b(int i, int i2, BitmapFactory.Options options, w wVar) {
        a(i, i2, options.outWidth, options.outHeight, options, wVar);
    }

    public static BitmapFactory.Options d(w wVar) {
        boolean a2 = wVar.a();
        boolean z = wVar.q != null;
        BitmapFactory.Options options = null;
        if (a2 || z || wVar.p) {
            options = new BitmapFactory.Options();
            options.inJustDecodeBounds = a2;
            boolean z2 = wVar.p;
            options.inInputShareable = z2;
            options.inPurgeable = z2;
            if (z) {
                options.inPreferredConfig = wVar.q;
            }
        }
        return options;
    }

    public abstract boolean c(w wVar);

    public int e() {
        return 0;
    }

    public abstract a f(w wVar, int i);

    public boolean g(boolean z, NetworkInfo networkInfo) {
        return false;
    }

    public boolean h() {
        return false;
    }

    public static final class a {
        public final t.d a;
        public final Bitmap b;
        public final z c;
        public final int d;

        public a(Bitmap bitmap, z zVar, t.d dVar, int i) {
            if ((bitmap != null) != (zVar == null ? false : true)) {
                this.b = bitmap;
                this.c = zVar;
                StringBuilder sb = e0.a;
                Objects.requireNonNull(dVar, "loadedFrom == null");
                this.a = dVar;
                this.d = i;
                return;
            }
            throw new AssertionError();
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public a(z zVar, t.d dVar) {
            this(null, zVar, dVar, 0);
            StringBuilder sb = e0.a;
            Objects.requireNonNull(zVar, "source == null");
        }
    }
}
