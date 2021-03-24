package u0.h.b;

import android.util.Log;
import java.lang.reflect.Method;

public class e implements Runnable {
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public e(Object obj, Object obj2) {
        this.f = obj;
        this.g = obj2;
    }

    public void run() {
        Boolean bool = Boolean.FALSE;
        try {
            Method method = d.d;
            if (method != null) {
                method.invoke(this.f, this.g, bool, "AppCompat recreation");
                return;
            }
            d.e.invoke(this.f, this.g, bool);
        } catch (RuntimeException e) {
            if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                throw e;
            }
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
        }
    }
}
