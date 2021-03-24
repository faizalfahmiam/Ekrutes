package o0.d.a.l.u.d0;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

public final class j {
    public final int a;
    public final int b;
    public final Context c;
    public final int d;

    public static final class a {
        public static final int e = (Build.VERSION.SDK_INT < 26 ? 4 : 1);
        public final Context a;
        public ActivityManager b;
        public c c;
        public float d = ((float) e);

        public a(Context context) {
            this.a = context;
            this.b = (ActivityManager) context.getSystemService("activity");
            this.c = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT >= 26 && this.b.isLowRamDevice()) {
                this.d = 0.0f;
            }
        }
    }

    public static final class b implements c {
        public final DisplayMetrics a;

        public b(DisplayMetrics displayMetrics) {
            this.a = displayMetrics;
        }
    }

    public interface c {
    }

    public j(a aVar) {
        this.c = aVar.a;
        int i = aVar.b.isLowRamDevice() ? 2097152 : 4194304;
        this.d = i;
        ActivityManager activityManager = aVar.b;
        int round = Math.round(((float) (activityManager.getMemoryClass() * 1024 * 1024)) * (activityManager.isLowRamDevice() ? 0.33f : 0.4f));
        DisplayMetrics displayMetrics = ((b) aVar.c).a;
        float f = (float) (displayMetrics.widthPixels * displayMetrics.heightPixels * 4);
        int round2 = Math.round(aVar.d * f);
        int round3 = Math.round(f * 2.0f);
        int i2 = round - i;
        int i3 = round3 + round2;
        if (i3 <= i2) {
            this.b = round3;
            this.a = round2;
        } else {
            float f2 = ((float) i2) / (aVar.d + 2.0f);
            this.b = Math.round(2.0f * f2);
            this.a = Math.round(f2 * aVar.d);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder s = o0.b.a.a.a.s("Calculation complete, Calculated memory cache size: ");
            s.append(a(this.b));
            s.append(", pool size: ");
            s.append(a(this.a));
            s.append(", byte array size: ");
            s.append(a(i));
            s.append(", memory class limited? ");
            s.append(i3 > round);
            s.append(", max size: ");
            s.append(a(round));
            s.append(", memoryClass: ");
            s.append(aVar.b.getMemoryClass());
            s.append(", isLowMemoryDevice: ");
            s.append(aVar.b.isLowRamDevice());
            Log.d("MemorySizeCalculator", s.toString());
        }
    }

    public final String a(int i) {
        return Formatter.formatFileSize(this.c, (long) i);
    }
}
