package s0.b0.c;

import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.List;

public final class c extends ViewPager2.e {
    public final List<ViewPager2.e> a;

    public c(int i) {
        this.a = new ArrayList(i);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public void a(int i) {
        try {
            for (ViewPager2.e eVar : this.a) {
                eVar.a(i);
            }
        } catch (ConcurrentModificationException e) {
            d(e);
            throw null;
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public void b(int i, float f, int i2) {
        try {
            for (ViewPager2.e eVar : this.a) {
                eVar.b(i, f, i2);
            }
        } catch (ConcurrentModificationException e) {
            d(e);
            throw null;
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public void c(int i) {
        try {
            for (ViewPager2.e eVar : this.a) {
                eVar.c(i);
            }
        } catch (ConcurrentModificationException e) {
            d(e);
            throw null;
        }
    }

    public final void d(ConcurrentModificationException concurrentModificationException) {
        throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", concurrentModificationException);
    }
}
