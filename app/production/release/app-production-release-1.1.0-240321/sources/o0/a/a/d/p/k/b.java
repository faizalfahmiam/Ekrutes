package o0.a.a.d.p.k;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.KeahlianProfile;
import com.karumi.dexter.R;
import java.util.ArrayList;
import p0.t;
import p0.z.b.p;
import p0.z.c.i;

public final class b extends RecyclerView.g<a> {
    public ArrayList<KeahlianProfile> c = new ArrayList<>();
    public final p<KeahlianProfile, Integer, t> d;

    public static final class a extends RecyclerView.d0 {
        public a(View view) {
            super(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: p0.z.b.p<? super com.csdev.ekrutes.data.model.KeahlianProfile, ? super java.lang.Integer, p0.t> */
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
                TextView textView = (TextView) view.findViewById(R.id.tv_hapus);
                i.b(textView, "tv_hapus");
                textView.setVisibility(8);
                TextView textView2 = (TextView) view.findViewById(R.id.tv_keahlian);
                i.b(textView2, "tv_keahlian");
                textView2.setText(keahlianProfile2.getNamaKeahlian());
                ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.pb_keahlian);
                i.b(progressBar, "pb_keahlian");
                progressBar.setProgress(Integer.parseInt(keahlianProfile2.getScoreKeahlian()));
                TextView textView3 = (TextView) view.findViewById(R.id.tv_score_keahlian);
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
            View m = o0.b.a.a.a.m(viewGroup, R.layout.item_keahlian, viewGroup, false);
            i.b(m, "view");
            return new a(m);
        }
        i.f("parent");
        throw null;
    }
}
