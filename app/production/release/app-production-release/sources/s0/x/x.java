package s0.x;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;

public class x extends w {
    public static boolean i = true;

    @Override // s0.x.z
    @SuppressLint({"NewApi"})
    public void f(View view, int i2) {
        if (Build.VERSION.SDK_INT == 28) {
            super.f(view, i2);
        } else if (i) {
            try {
                view.setTransitionVisibility(i2);
            } catch (NoSuchMethodError unused) {
                i = false;
            }
        }
    }
}
