package s0.o;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Build;
import android.os.Bundle;
import s0.o.e;

public class t extends Fragment {
    public static final /* synthetic */ int g = 0;
    public a f;

    public interface a {
    }

    public static class b implements Application.ActivityLifecycleCallbacks {
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        public void onActivityDestroyed(Activity activity) {
        }

        public void onActivityPaused(Activity activity) {
        }

        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            t.a(activity, e.a.ON_CREATE);
        }

        public void onActivityPostResumed(Activity activity) {
            t.a(activity, e.a.ON_RESUME);
        }

        public void onActivityPostStarted(Activity activity) {
            t.a(activity, e.a.ON_START);
        }

        public void onActivityPreDestroyed(Activity activity) {
            t.a(activity, e.a.ON_DESTROY);
        }

        public void onActivityPrePaused(Activity activity) {
            t.a(activity, e.a.ON_PAUSE);
        }

        public void onActivityPreStopped(Activity activity) {
            t.a(activity, e.a.ON_STOP);
        }

        public void onActivityResumed(Activity activity) {
        }

        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        public void onActivityStarted(Activity activity) {
        }

        public void onActivityStopped(Activity activity) {
        }
    }

    public static void a(Activity activity, e.a aVar) {
        if (activity instanceof l) {
            ((l) activity).a().d(aVar);
        } else if (activity instanceof j) {
            e a2 = ((j) activity).a();
            if (a2 instanceof k) {
                ((k) a2).d(aVar);
            }
        }
    }

    public static void c(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            activity.registerActivityLifecycleCallbacks(new b());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new t(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }

    public final void b(e.a aVar) {
        if (Build.VERSION.SDK_INT < 29) {
            a(getActivity(), aVar);
        }
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        b(e.a.ON_CREATE);
    }

    public void onDestroy() {
        super.onDestroy();
        b(e.a.ON_DESTROY);
        this.f = null;
    }

    public void onPause() {
        super.onPause();
        b(e.a.ON_PAUSE);
    }

    public void onResume() {
        super.onResume();
        a aVar = this.f;
        if (aVar != null) {
            r.this.b();
        }
        b(e.a.ON_RESUME);
    }

    public void onStart() {
        super.onStart();
        a aVar = this.f;
        if (aVar != null) {
            r.this.e();
        }
        b(e.a.ON_START);
    }

    public void onStop() {
        super.onStop();
        b(e.a.ON_STOP);
    }
}
