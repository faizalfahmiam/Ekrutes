package m0.h.a.c.x;

import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.BaseTransientBottomBar;

public class l implements SwipeDismissBehavior.b {
    public final /* synthetic */ BaseTransientBottomBar a;

    public l(BaseTransientBottomBar baseTransientBottomBar) {
        this.a = baseTransientBottomBar;
    }

    public void a(View view) {
        view.setVisibility(8);
        this.a.b(0);
    }
}
