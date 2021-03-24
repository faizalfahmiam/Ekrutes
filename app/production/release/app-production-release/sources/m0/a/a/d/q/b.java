package m0.a.a.d.q;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.ListWawancara;
import java.util.ArrayList;
import n0.t;
import n0.z.b.p;
import n0.z.c.i;

public final class b extends RecyclerView.g<a> {
    public ArrayList<ListWawancara> c = new ArrayList<>();
    public final p<ListWawancara, Integer, t> d;

    public static final class a extends RecyclerView.d0 {
        public a(View view) {
            super(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: n0.z.b.p<? super com.csdev.ekrutes.data.model.ListWawancara, ? super java.lang.Integer, n0.t> */
    /* JADX WARN: Multi-variable type inference failed */
    public b(p<? super ListWawancara, ? super Integer, t> pVar) {
        this.d = pVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int c() {
        return this.c.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$d0, int] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0096 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00b9  */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void f(m0.a.a.d.q.b.a r14, int r15) {
        /*
        // Method dump skipped, instructions count: 516
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.a.a.d.q.b.f(androidx.recyclerview.widget.RecyclerView$d0, int):void");
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$d0' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public a g(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            View m = m0.b.a.a.a.m(viewGroup, 2131558480, viewGroup, false);
            i.b(m, "view");
            return new a(m);
        }
        i.f("parent");
        throw null;
    }
}
