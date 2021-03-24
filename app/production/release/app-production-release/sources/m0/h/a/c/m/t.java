package m0.h.a.c.m;

import android.widget.BaseAdapter;
import java.util.Calendar;

public class t extends BaseAdapter {
    public static final int j = a0.e().getMaximum(4);
    public final s f;
    public final d<?> g;
    public c h;
    public final a i;

    public t(s sVar, d<?> dVar, a aVar) {
        this.f = sVar;
        this.g = dVar;
        this.i = aVar;
    }

    public int a() {
        return this.f.A();
    }

    /* renamed from: b */
    public Long getItem(int i2) {
        if (i2 < this.f.A() || i2 > c()) {
            return null;
        }
        s sVar = this.f;
        Calendar b = a0.b(sVar.f);
        b.set(5, (i2 - sVar.A()) + 1);
        return Long.valueOf(b.getTimeInMillis());
    }

    public int c() {
        return (this.f.A() + this.f.k) - 1;
    }

    public int getCount() {
        return a() + this.f.k;
    }

    public long getItemId(int i2) {
        return (long) (i2 / this.f.j);
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x00e1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.View getView(int r9, android.view.View r10, android.view.ViewGroup r11) {
        /*
        // Method dump skipped, instructions count: 326
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.a.c.m.t.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    public boolean hasStableIds() {
        return true;
    }
}
