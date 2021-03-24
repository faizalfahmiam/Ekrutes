package m0.a.a.d.i;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.ListLamaran;
import java.util.ArrayList;
import n0.t;
import n0.z.b.p;
import n0.z.c.i;

public final class c extends RecyclerView.g<a> {
    public ArrayList<ListLamaran> c = new ArrayList<>();
    public final p<ListLamaran, Integer, t> d;

    public static final class a extends RecyclerView.d0 {
        public a(View view) {
            super(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: n0.z.b.p<? super com.csdev.ekrutes.data.model.ListLamaran, ? super java.lang.Integer, n0.t> */
    /* JADX WARN: Multi-variable type inference failed */
    public c(p<? super ListLamaran, ? super Integer, t> pVar) {
        this.d = pVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int c() {
        return this.c.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$d0, int] */
    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0116  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0121  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x013b  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0185  */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void f(m0.a.a.d.i.c.a r17, int r18) {
        /*
        // Method dump skipped, instructions count: 500
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.a.a.d.i.c.f(androidx.recyclerview.widget.RecyclerView$d0, int):void");
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$d0' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public a g(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            View m = m0.b.a.a.a.m(viewGroup, 2131558469, viewGroup, false);
            i.b(m, "view");
            return new a(m);
        }
        i.f("parent");
        throw null;
    }
}
