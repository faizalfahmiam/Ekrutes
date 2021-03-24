package s0.h.b;

import android.app.Activity;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;

public class a extends s0.h.c.a {
    public static final /* synthetic */ int b = 0;

    /* renamed from: s0.h.b.a$a  reason: collision with other inner class name */
    public class RunnableC0212a implements Runnable {
        public final /* synthetic */ String[] f;
        public final /* synthetic */ Activity g;
        public final /* synthetic */ int h;

        public RunnableC0212a(String[] strArr, Activity activity, int i) {
            this.f = strArr;
            this.g = activity;
            this.h = i;
        }

        public void run() {
            int[] iArr = new int[this.f.length];
            PackageManager packageManager = this.g.getPackageManager();
            String packageName = this.g.getPackageName();
            int length = this.f.length;
            for (int i = 0; i < length; i++) {
                iArr[i] = packageManager.checkPermission(this.f[i], packageName);
            }
            ((b) this.g).onRequestPermissionsResult(this.h, this.f, iArr);
        }
    }

    public interface b {
        void onRequestPermissionsResult(int i, String[] strArr, int[] iArr);
    }

    public interface c {
        void b(int i);
    }

    public static void c(Activity activity, String[] strArr, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            if (activity instanceof c) {
                ((c) activity).b(i);
            }
            activity.requestPermissions(strArr, i);
        } else if (activity instanceof b) {
            new Handler(Looper.getMainLooper()).post(new RunnableC0212a(strArr, activity, i));
        }
    }
}
