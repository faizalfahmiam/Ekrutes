package s0.o;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import s0.o.e;

public class s extends b {
    public final /* synthetic */ r this$0;

    public class a extends b {
        public a() {
        }

        public void onActivityPostResumed(Activity activity) {
            s.this.this$0.b();
        }

        public void onActivityPostStarted(Activity activity) {
            s.this.this$0.e();
        }
    }

    public s(r rVar) {
        this.this$0 = rVar;
    }

    @Override // s0.o.b
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (Build.VERSION.SDK_INT < 29) {
            int i = t.g;
            ((t) activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag")).f = this.this$0.m;
        }
    }

    @Override // s0.o.b
    public void onActivityPaused(Activity activity) {
        r rVar = this.this$0;
        int i = rVar.g - 1;
        rVar.g = i;
        if (i == 0) {
            rVar.j.postDelayed(rVar.l, 700);
        }
    }

    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.registerActivityLifecycleCallbacks(new a());
    }

    @Override // s0.o.b
    public void onActivityStopped(Activity activity) {
        r rVar = this.this$0;
        int i = rVar.f - 1;
        rVar.f = i;
        if (i == 0 && rVar.h) {
            rVar.k.d(e.a.ON_STOP);
            rVar.i = true;
        }
    }
}
