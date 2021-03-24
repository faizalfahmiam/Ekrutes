package o0.a.a.d.f.u0;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.BahasaUser;
import com.karumi.dexter.R;
import java.util.ArrayList;
import p0.q;
import p0.t;
import p0.z.b.p;
import p0.z.c.i;

public final class a extends RecyclerView.g<C0029a> {
    public ArrayList<BahasaUser> c = new ArrayList<>();
    public final p<BahasaUser, Integer, t> d;
    public final p<BahasaUser, Integer, t> e;

    /* renamed from: o0.a.a.d.f.u0.a$a  reason: collision with other inner class name */
    public static final class C0029a extends RecyclerView.d0 {
        public C0029a(View view) {
            super(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: p0.z.b.p<? super com.csdev.ekrutes.data.model.BahasaUser, ? super java.lang.Integer, p0.t> */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: p0.z.b.p<? super com.csdev.ekrutes.data.model.BahasaUser, ? super java.lang.Integer, p0.t> */
    /* JADX WARN: Multi-variable type inference failed */
    public a(p<? super BahasaUser, ? super Integer, t> pVar, p<? super BahasaUser, ? super Integer, t> pVar2) {
        this.d = pVar;
        this.e = pVar2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int c() {
        return this.c.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$d0, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void f(C0029a aVar, int i) {
        C0029a aVar2 = aVar;
        if (aVar2 != null) {
            BahasaUser bahasaUser = this.c.get(i);
            i.b(bahasaUser, "listBahasa[position]");
            BahasaUser bahasaUser2 = bahasaUser;
            p<BahasaUser, Integer, t> pVar = this.d;
            p<BahasaUser, Integer, t> pVar2 = this.e;
            if (pVar == null) {
                i.f("onItemClicked");
                throw null;
            } else if (pVar2 != null) {
                View view = aVar2.a;
                TextView textView = (TextView) view.findViewById(R.id.tv_nama_bahasa);
                i.b(textView, "tv_nama_bahasa");
                textView.setText(bahasaUser2.getNamaBahasa());
                ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.pb_lisan);
                i.b(progressBar, "pb_lisan");
                Integer scoreLisan = bahasaUser2.getScoreLisan();
                if (scoreLisan != null) {
                    progressBar.setProgress(scoreLisan.intValue());
                    ProgressBar progressBar2 = (ProgressBar) view.findViewById(R.id.pb_tulisan);
                    i.b(progressBar2, "pb_tulisan");
                    Integer scoreTulisan = bahasaUser2.getScoreTulisan();
                    if (scoreTulisan != null) {
                        progressBar2.setProgress(scoreTulisan.intValue());
                        TextView textView2 = (TextView) view.findViewById(R.id.tv_score_lisan);
                        i.b(textView2, "tv_score_lisan");
                        textView2.setText(String.valueOf(bahasaUser2.getScoreLisan()));
                        TextView textView3 = (TextView) view.findViewById(R.id.tv_score_tulisan);
                        i.b(textView3, "tv_score_tulisan");
                        textView3.setText(String.valueOf(bahasaUser2.getScoreTulisan()));
                        ((ConstraintLayout) view.findViewById(R.id.cl_bahasa)).setOnClickListener(new i(0, i, bahasaUser2, pVar, pVar2));
                        ((TextView) view.findViewById(R.id.tv_hapus)).setOnClickListener(new i(1, i, bahasaUser2, pVar, pVar2));
                        return;
                    }
                    throw new q("null cannot be cast to non-null type kotlin.Int");
                }
                throw new q("null cannot be cast to non-null type kotlin.Int");
            } else {
                i.f("onDeleteClicked");
                throw null;
            }
        } else {
            i.f("holder");
            throw null;
        }
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$d0' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public C0029a g(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            View m = o0.b.a.a.a.m(viewGroup, R.layout.item_bahasa, viewGroup, false);
            i.b(m, "view");
            return new C0029a(m);
        }
        i.f("parent");
        throw null;
    }
}
