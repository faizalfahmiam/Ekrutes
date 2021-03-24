package m0.g.b.a.h;

import android.view.GestureDetector;
import android.view.View;
import m0.g.b.a.b.a;
import m0.g.b.a.f.b;

public abstract class a<T extends m0.g.b.a.b.a<?>> extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener {
    public EnumC0051a f = EnumC0051a.NONE;
    public int g = 0;
    public b h;
    public GestureDetector i;
    public T j;

    /* renamed from: m0.g.b.a.h.a$a  reason: collision with other inner class name */
    public enum EnumC0051a {
        NONE,
        DRAG,
        X_ZOOM,
        Y_ZOOM,
        PINCH_ZOOM,
        ROTATE,
        SINGLE_TAP,
        DOUBLE_TAP,
        LONG_PRESS,
        FLING
    }

    public a(T t) {
        this.j = t;
        this.i = new GestureDetector(t.getContext(), this);
    }
}
