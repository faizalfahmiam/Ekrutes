package s0.x;

import android.graphics.Matrix;
import android.view.View;

public class y extends x {
    @Override // s0.x.u, s0.x.z
    public float b(View view) {
        return view.getTransitionAlpha();
    }

    @Override // s0.x.w, s0.x.z
    public void d(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // s0.x.u, s0.x.z
    public void e(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // s0.x.x, s0.x.z
    public void f(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // s0.x.v, s0.x.z
    public void g(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // s0.x.v, s0.x.z
    public void h(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
