package u0.x;

import android.graphics.Matrix;
import android.view.View;

public class y extends x {
    @Override // u0.x.z, u0.x.u
    public float b(View view) {
        return view.getTransitionAlpha();
    }

    @Override // u0.x.z, u0.x.w
    public void d(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // u0.x.z, u0.x.u
    public void e(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // u0.x.z, u0.x.x
    public void f(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // u0.x.z, u0.x.v
    public void g(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // u0.x.z, u0.x.v
    public void h(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
