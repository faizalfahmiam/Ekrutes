package m0.h.a.c.w;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.List;
import m0.h.a.c.v.a;
import m0.h.a.c.w.m;

public class l extends m.f {
    public final /* synthetic */ List b;
    public final /* synthetic */ Matrix c;

    public l(m mVar, List list, Matrix matrix) {
        this.b = list;
        this.c = matrix;
    }

    @Override // m0.h.a.c.w.m.f
    public void a(Matrix matrix, a aVar, int i, Canvas canvas) {
        for (m.f fVar : this.b) {
            fVar.a(this.c, aVar, i, canvas);
        }
    }
}
