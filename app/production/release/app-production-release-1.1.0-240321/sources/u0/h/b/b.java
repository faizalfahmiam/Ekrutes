package u0.h.b;

import android.app.Activity;

public class b implements Runnable {
    public final /* synthetic */ Activity f;

    public b(Activity activity) {
        this.f = activity;
    }

    public void run() {
        if (!this.f.isFinishing() && !d.b(this.f)) {
            this.f.recreate();
        }
    }
}
