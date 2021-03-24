package o0.a.a.d.o;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import java.util.ArrayList;
import u0.l.b.q;
import u0.o.e;

public final class a extends FragmentStateAdapter {
    public final ArrayList<Fragment> k;

    public a(ArrayList<Fragment> arrayList, q qVar, e eVar) {
        super(qVar, eVar);
        this.k = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int c() {
        return this.k.size();
    }
}
