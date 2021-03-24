package s0.j.b;

import android.graphics.Rect;
import java.util.Comparator;
import s0.j.b.a;

public class d<T> implements Comparator<T> {
    public final Rect f = new Rect();
    public final Rect g = new Rect();
    public final boolean h;
    public final b<T> i;

    public d(boolean z, b<T> bVar) {
        this.h = z;
        this.i = bVar;
    }

    @Override // java.util.Comparator
    public int compare(T t, T t2) {
        Rect rect = this.f;
        Rect rect2 = this.g;
        ((a.C0222a) this.i).a(t, rect);
        ((a.C0222a) this.i).a(t2, rect2);
        int i2 = rect.top;
        int i3 = rect2.top;
        if (i2 < i3) {
            return -1;
        }
        if (i2 > i3) {
            return 1;
        }
        int i4 = rect.left;
        int i5 = rect2.left;
        if (i4 < i5) {
            return this.h ? 1 : -1;
        }
        if (i4 > i5) {
            return this.h ? -1 : 1;
        }
        int i6 = rect.bottom;
        int i7 = rect2.bottom;
        if (i6 < i7) {
            return -1;
        }
        if (i6 > i7) {
            return 1;
        }
        int i8 = rect.right;
        int i9 = rect2.right;
        if (i8 < i9) {
            return this.h ? 1 : -1;
        }
        if (i8 > i9) {
            return this.h ? -1 : 1;
        }
        return 0;
    }
}
