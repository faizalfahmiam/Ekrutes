package o0.h.a.b.b.l.c;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.concurrent.GuardedBy;

public final class a implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {
    public static final a j = new a();
    public final AtomicBoolean f = new AtomicBoolean();
    public final AtomicBoolean g = new AtomicBoolean();
    @GuardedBy("sInstance")
    public final ArrayList<AbstractC0073a> h = new ArrayList<>();
    @GuardedBy("sInstance")
    public boolean i = false;

    /* renamed from: o0.h.a.b.b.l.c.a$a  reason: collision with other inner class name */
    public interface AbstractC0073a {
        void a(boolean z);
    }

    public static void a(Application application) {
        a aVar = j;
        synchronized (aVar) {
            if (!aVar.i) {
                application.registerActivityLifecycleCallbacks(aVar);
                application.registerComponentCallbacks(aVar);
                aVar.i = true;
            }
        }
    }

    public final void b(boolean z) {
        synchronized (j) {
            ArrayList<AbstractC0073a> arrayList = this.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                AbstractC0073a aVar = arrayList.get(i2);
                i2++;
                aVar.a(z);
            }
        }
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        boolean compareAndSet = this.f.compareAndSet(true, false);
        this.g.set(true);
        if (compareAndSet) {
            b(false);
        }
    }

    public final void onActivityDestroyed(Activity activity) {
    }

    public final void onActivityPaused(Activity activity) {
    }

    public final void onActivityResumed(Activity activity) {
        boolean compareAndSet = this.f.compareAndSet(true, false);
        this.g.set(true);
        if (compareAndSet) {
            b(false);
        }
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public final void onActivityStarted(Activity activity) {
    }

    public final void onActivityStopped(Activity activity) {
    }

    public final void onConfigurationChanged(Configuration configuration) {
    }

    public final void onLowMemory() {
    }

    public final void onTrimMemory(int i2) {
        if (i2 == 20 && this.f.compareAndSet(false, true)) {
            this.g.set(true);
            b(true);
        }
    }
}
