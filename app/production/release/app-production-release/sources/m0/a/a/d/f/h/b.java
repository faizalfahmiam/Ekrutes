package m0.a.a.d.f.h;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.Skor;
import java.util.ArrayList;
import n0.z.c.i;

public final class b extends RecyclerView.g<a> {
    public ArrayList<Skor> c = new ArrayList<>();
    public a d = new a();

    public static final class a extends RecyclerView.d0 {
        public a(View view) {
            super(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int c() {
        return this.c.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$d0, int] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0145  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0292  */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void f(m0.a.a.d.f.h.b.a r13, int r14) {
        /*
        // Method dump skipped, instructions count: 682
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.a.a.d.f.h.b.f(androidx.recyclerview.widget.RecyclerView$d0, int):void");
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$d0' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public a g(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            View m = m0.b.a.a.a.m(viewGroup, 2131558477, viewGroup, false);
            i.b(m, "view");
            return new a(m);
        }
        i.f("parent");
        throw null;
    }
}
