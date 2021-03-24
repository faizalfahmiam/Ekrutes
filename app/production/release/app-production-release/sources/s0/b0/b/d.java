package s0.b0.b;

import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

public class d extends ViewPager2.e {
    public final /* synthetic */ FragmentStateAdapter.b a;

    public d(FragmentStateAdapter.b bVar) {
        this.a = bVar;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public void a(int i) {
        this.a.b(false);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public void c(int i) {
        this.a.b(false);
    }
}
