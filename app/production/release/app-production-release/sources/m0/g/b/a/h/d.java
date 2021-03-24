package m0.g.b.a.h;

import android.view.MotionEvent;
import android.view.animation.AnimationUtils;
import java.util.ArrayList;
import m0.g.b.a.b.c;
import m0.g.b.a.h.a;

public class d extends a<c<?>> {
    public m0.g.b.a.j.c k = m0.g.b.a.j.c.b(0.0f, 0.0f);
    public float l = 0.0f;
    public ArrayList<a> m = new ArrayList<>();
    public long n = 0;
    public float o = 0.0f;

    public class a {
        public long a;
        public float b;

        public a(d dVar, long j, float f) {
            this.a = j;
            this.b = f;
        }
    }

    public d(c<?> cVar) {
        super(cVar);
    }

    public final void a(float f, float f2) {
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.m.add(new a(this, currentAnimationTimeMillis, ((c) this.j).l(f, f2)));
        for (int size = this.m.size(); size - 2 > 0 && currentAnimationTimeMillis - this.m.get(0).a > 1000; size--) {
            this.m.remove(0);
        }
    }

    public void onLongPress(MotionEvent motionEvent) {
        this.f = a.EnumC0051a.LONG_PRESS;
        b onChartGestureListener = ((c) this.j).getOnChartGestureListener();
        if (onChartGestureListener != null) {
            onChartGestureListener.d(motionEvent);
        }
    }

    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0082  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onSingleTapUp(android.view.MotionEvent r8) {
        /*
        // Method dump skipped, instructions count: 169
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.g.b.a.h.d.onSingleTapUp(android.view.MotionEvent):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x008e, code lost:
        if (r2 == null) goto L_0x01a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0165, code lost:
        if (r2 != null) goto L_0x0167;
     */
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouch(android.view.View r19, android.view.MotionEvent r20) {
        /*
        // Method dump skipped, instructions count: 422
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.g.b.a.h.d.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
