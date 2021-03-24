package z0.a.a.a;

import android.hardware.Camera;
import android.os.Handler;
import android.os.Looper;

public class b implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ c g;

    public class a implements Runnable {
        public final /* synthetic */ Camera f;

        public a(Camera camera) {
            this.f = camera;
        }

        public void run() {
            e eVar;
            b bVar = b.this;
            a aVar = bVar.g.f;
            Camera camera = this.f;
            int i = bVar.f;
            if (camera == null) {
                eVar = null;
            } else {
                eVar = new e(camera, i);
            }
            aVar.setupCameraPreview(eVar);
        }
    }

    public b(c cVar, int i) {
        this.g = cVar;
        this.f = i;
    }

    public void run() {
        Camera camera;
        int i = this.f;
        if (i == -1) {
            try {
                camera = Camera.open();
            } catch (Exception unused) {
                camera = null;
            }
        } else {
            camera = Camera.open(i);
        }
        new Handler(Looper.getMainLooper()).post(new a(camera));
    }
}
