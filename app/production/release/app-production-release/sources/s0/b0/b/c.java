package s0.b0.b;

import androidx.viewpager2.adapter.FragmentStateAdapter;

public class c implements Runnable {
    public final /* synthetic */ FragmentStateAdapter f;

    public c(FragmentStateAdapter fragmentStateAdapter) {
        this.f = fragmentStateAdapter;
    }

    public void run() {
        FragmentStateAdapter fragmentStateAdapter = this.f;
        fragmentStateAdapter.i = false;
        fragmentStateAdapter.n();
    }
}
