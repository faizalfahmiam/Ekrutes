package s0.x;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;

public class v extends u {
    public static boolean f = true;
    public static boolean g = true;

    @Override // s0.x.z
    @SuppressLint({"NewApi"})
    public void g(View view, Matrix matrix) {
        if (f) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f = false;
            }
        }
    }

    @Override // s0.x.z
    @SuppressLint({"NewApi"})
    public void h(View view, Matrix matrix) {
        if (g) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                g = false;
            }
        }
    }
}
