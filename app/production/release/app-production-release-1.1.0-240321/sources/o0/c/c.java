package o0.c;

import android.hardware.Camera;
import com.csdev.ekrutes.industriui.webviewtes.WebviewTesActivity;

public class c implements Camera.PictureCallback {
    public final /* synthetic */ d a;

    public class a implements Runnable {
        public final /* synthetic */ byte[] f;

        /* renamed from: o0.c.c$a$a  reason: collision with other inner class name */
        public class RunnableC0038a implements Runnable {
            public RunnableC0038a() {
            }

            /* JADX WARNING: Removed duplicated region for block: B:17:0x0081  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public void run() {
                /*
                // Method dump skipped, instructions count: 273
                */
                throw new UnsupportedOperationException("Method not decompiled: o0.c.c.a.RunnableC0038a.run():void");
            }
        }

        public class b implements Runnable {
            public b() {
            }

            public void run() {
                ((WebviewTesActivity) c.this.a.f).A(9854);
            }
        }

        public a(byte[] bArr) {
            this.f = bArr;
        }

        /* JADX WARNING: Removed duplicated region for block: B:32:0x006e A[SYNTHETIC, Splitter:B:32:0x006e] */
        /* JADX WARNING: Removed duplicated region for block: B:38:0x0081  */
        /* JADX WARNING: Removed duplicated region for block: B:39:0x0087  */
        /* JADX WARNING: Removed duplicated region for block: B:44:0x0099 A[SYNTHETIC, Splitter:B:44:0x0099] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
            // Method dump skipped, instructions count: 162
            */
            throw new UnsupportedOperationException("Method not decompiled: o0.c.c.a.run():void");
        }
    }

    public c(d dVar) {
        this.a = dVar;
    }

    public void onPictureTaken(byte[] bArr, Camera camera) {
        new Thread(new a(bArr)).start();
    }
}
