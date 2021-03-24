package m0.a.a.d.m.k;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.PendidikanProfile;
import java.util.ArrayList;
import n0.t;
import n0.z.b.p;
import n0.z.c.i;

public final class d extends RecyclerView.g<a> {
    public ArrayList<PendidikanProfile> c = new ArrayList<>();
    public final p<PendidikanProfile, Integer, t> d;

    public static final class a extends RecyclerView.d0 {
        public a(View view) {
            super(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: n0.z.b.p<? super com.csdev.ekrutes.data.model.PendidikanProfile, ? super java.lang.Integer, n0.t> */
    /* JADX WARN: Multi-variable type inference failed */
    public d(p<? super PendidikanProfile, ? super Integer, t> pVar) {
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
            PendidikanProfile pendidikanProfile = this.c.get(i);
            i.b(pendidikanProfile, "listPendidikan[position]");
            PendidikanProfile pendidikanProfile2 = pendidikanProfile;
            p<PendidikanProfile, Integer, t> pVar = this.d;
            if (pVar != null) {
                View view = aVar2.a;
                TextView textView = (TextView) view.findViewById(2131362501);
                i.b(textView, "tv_hapus");
                textView.setVisibility(8);
                TextView textView2 = (TextView) view.findViewById(2131362532);
                i.b(textView2, "tv_kampus");
                textView2.setText(pendidikanProfile2.getNamaInstitusi());
                TextView textView3 = (TextView) view.findViewById(2131362588);
                i.b(textView3, "tv_tahunlulus");
                textView3.setText(pendidikanProfile2.getTahunKelulusan());
                TextView textView4 = (TextView) view.findViewById(2131362485);
                i.b(textView4, "tv_bidang");
                textView4.setText(pendidikanProfile2.getNamaProgramStudi());
                ((ConstraintLayout) view.findViewById(2131361988)).setOnClickListener(new c(pendidikanProfile2, pVar, i));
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
            View m = m0.b.a.a.a.m(viewGroup, 2131558476, viewGroup, false);
            i.b(m, "view");
            return new a(m);
        }
        i.f("parent");
        throw null;
    }
}
