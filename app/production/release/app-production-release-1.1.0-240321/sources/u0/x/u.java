package u0.x;

import android.annotation.SuppressLint;
import android.view.View;

public class u extends z {
    public static boolean e = true;

    @Override // u0.x.z
    public void a(View view) {
    }

    @Override // u0.x.z
    @SuppressLint({"NewApi"})
    public float b(View view) {
        if (e) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                e = false;
            }
        }
        return view.getAlpha();
    }

    @Override // u0.x.z
    public void c(View view) {
    }

    @Override // u0.x.z
    @SuppressLint({"NewApi"})
    public void e(View view, float f) {
        if (e) {
            try {
                view.setTransitionAlpha(f);
                return;
            } catch (NoSuchMethodError unused) {
                e = false;
            }
        }
        view.setAlpha(f);
    }
}
