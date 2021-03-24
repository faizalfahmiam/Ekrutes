package z0.a.a.a;

import android.os.HandlerThread;

public class c extends HandlerThread {
    public a f;

    public c(a aVar) {
        super("CameraHandlerThread");
        this.f = aVar;
        start();
    }
}
