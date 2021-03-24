package o0.i.a;

import android.graphics.Bitmap;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import b1.j;
import com.karumi.dexter.BuildConfig;
import java.util.List;
import java.util.concurrent.ThreadFactory;

public final class e0 {
    public static final StringBuilder a = new StringBuilder();
    public static final j b = j.l("RIFF");
    public static final j c = j.l("WEBP");

    public static class a extends Thread {
        public a(Runnable runnable) {
            super(runnable);
        }

        public void run() {
            Process.setThreadPriority(10);
            super.run();
        }
    }

    public static class b implements ThreadFactory {
        public Thread newThread(Runnable runnable) {
            return new a(runnable);
        }
    }

    public static void a() {
        if (!(Looper.getMainLooper().getThread() == Thread.currentThread())) {
            throw new IllegalStateException("Method call should happen from the main thread.");
        }
    }

    public static int b(Bitmap bitmap) {
        int allocationByteCount = bitmap.getAllocationByteCount();
        if (allocationByteCount >= 0) {
            return allocationByteCount;
        }
        throw new IllegalStateException("Negative size: " + bitmap);
    }

    public static String c(c cVar) {
        return d(cVar, BuildConfig.FLAVOR);
    }

    public static String d(c cVar, String str) {
        StringBuilder sb = new StringBuilder(str);
        a aVar = cVar.p;
        if (aVar != null) {
            sb.append(aVar.b.b());
        }
        List<a> list = cVar.q;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (i > 0 || aVar != null) {
                    sb.append(", ");
                }
                sb.append(list.get(i).b.b());
            }
        }
        return sb.toString();
    }

    public static void e(String str, String str2, String str3, String str4) {
        Log.d("Picasso", String.format("%1$-11s %2$-12s %3$s %4$s", str, str2, str3, str4));
    }
}
