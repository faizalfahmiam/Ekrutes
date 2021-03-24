package o0.g.b.a.h;

import android.view.GestureDetector;
import android.view.View;
import o0.g.b.a.b.a;
import o0.g.b.a.f.b;

public abstract class a<T extends o0.g.b.a.b.a<?>> extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener {
    public EnumC0065a f = EnumC0065a.NONE;
    public int g = 0;
    public b h;
    public GestureDetector i;
    public T j;

    /* renamed from: o0.g.b.a.h.a$a  reason: collision with other inner class name */
    public enum EnumC0065a {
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
