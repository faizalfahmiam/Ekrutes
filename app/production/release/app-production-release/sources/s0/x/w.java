package s0.x;

import android.annotation.SuppressLint;
import android.view.View;

public class w extends v {
    public static boolean h = true;

    @Override // s0.x.z
    @SuppressLint({"NewApi"})
    public void d(View view, int i, int i2, int i3, int i4) {
        if (h) {
            try {
                view.setLeftTopRightBottom(i, i2, i3, i4);
            } catch (NoSuchMethodError unused) {
                h = false;
            }
        }
    }
}
