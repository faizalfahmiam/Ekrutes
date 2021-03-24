package u0.o;

import android.app.Activity;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;

public class g {
    public static AtomicBoolean a = new AtomicBoolean(false);

    public static class a extends b {
        @Override // u0.o.b
        public void onActivityCreated(Activity activity, Bundle bundle) {
            t.c(activity);
        }

        @Override // u0.o.b
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // u0.o.b
        public void onActivityStopped(Activity activity) {
        }
    }
}
