package m0.a.a.d.m.k;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.KeahlianProfile;
import java.util.ArrayList;
import n0.t;
import n0.z.b.p;
import n0.z.c.i;

public final class b extends RecyclerView.g<a> {
    public ArrayList<KeahlianProfile> c = new ArrayList<>();
    public final p<KeahlianProfile, Integer, t> d;

    public static final class a extends RecyclerView.d0 {
        public a(View view) {
            super(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: n0.z.b.p<? super com.csdev.ekrutes.data.model.KeahlianProfile, ? super java.lang.Integer, n0.t> */
    /* JADX WARN: Multi-variable type inference failed */
    public b(p<? super KeahlianProfile, ? super Integer, t> pVar) {
        this.d = pVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int c() {
        return this.c.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$d0, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void f(a aVar, int i) {
        a aVar2 = aVar;
        if (aVar2 != null) {
            KeahlianProfile keahlianProfile = this.c.get(i);
            i.b(keahlianProfile, "listKeahlian[position]");
            KeahlianProfile keahlianProfile2 = keahlianProfile;
            if (this.d != null) {
                View view = aVar2.a;
                TextView textView = (TextView) view.findViewById(2131362501);
                i.b(textView, "tv_hapus");
                textView.setVisibility(8);
                TextView textView2 = (TextView) view.findViewById(2131362534);
                i.b(textView2, "tv_keahlian");
                textView2.setText(keahlianProfile2.getNamaKeahlian());
                ProgressBar progressBar = (ProgressBar) view.findViewById(2131362320);
                i.b(progressBar, "pb_keahlian");
                progressBar.setProgress(Integer.parseInt(keahlianProfile2.getScoreKeahlian()));
                TextView textView3 = (TextView) view.findViewById(2131362576);
                i.b(textView3, "tv_score_keahlian");
                textView3.setText(keahlianProfile2.getScoreKeahlian());
                return;
            }
            i.f("onItemClicked");
            throw null;
        }
        i.f("holder");
        throw null;
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$d0' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public a g(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            View m = m0.b.a.a.a.m(viewGroup, 2131558468, viewGroup, false);
            i.b(m, "view");
            return new a(m);
        }
        i.f("parent");
        throw null;
    }
}
