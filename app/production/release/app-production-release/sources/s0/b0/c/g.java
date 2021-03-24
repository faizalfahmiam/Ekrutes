package s0.b0.c;

import androidx.viewpager2.widget.ViewPager2;

public class g extends ViewPager2.e {
    public final /* synthetic */ ViewPager2 a;

    public g(ViewPager2 viewPager2) {
        this.a = viewPager2;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public void a(int i) {
        if (i == 0) {
            this.a.e();
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public void c(int i) {
        ViewPager2 viewPager2 = this.a;
        if (viewPager2.i != i) {
            viewPager2.i = i;
            ((ViewPager2.f) viewPager2.y).c();
        }
    }
}
