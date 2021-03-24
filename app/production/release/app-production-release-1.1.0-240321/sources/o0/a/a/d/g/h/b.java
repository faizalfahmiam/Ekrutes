package o0.a.a.d.g.h;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.Facet;
import com.csdev.ekrutes.data.model.Skor;
import com.karumi.dexter.R;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;
import java.util.List;
import o0.d.a.g;
import p0.z.c.i;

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
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void f(a aVar, int i) {
        ConstraintLayout constraintLayout;
        a aVar2 = aVar;
        Integer num = null;
        if (aVar2 != null) {
            Skor skor = this.c.get(i);
            i.b(skor, "listData[position]");
            Skor skor2 = skor;
            a aVar3 = this.d;
            if (aVar3 != null) {
                View view = aVar2.a;
                ((g) ((g) o0.d.a.b.f(view).p(skor2.getUrlIcon()).j(R.drawable.work_aptitude_rev)).o(R.drawable.work_aptitude_rev)).B((CircleImageView) view.findViewById(R.id.civ_skor));
                TextView textView = (TextView) view.findViewById(R.id.tv_skor);
                i.b(textView, "tv_skor");
                textView.setText(skor2.getNamaKategori());
                List<Facet> facet = skor2.getFacet();
                if (facet != null) {
                    if (!facet.isEmpty()) {
                        List<Facet> facet2 = skor2.getFacet();
                        if (facet2 != null) {
                            aVar3.c.clear();
                            aVar3.c.addAll(facet2);
                        }
                        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.rv_skor);
                        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
                        recyclerView.setHasFixedSize(true);
                        recyclerView.setAdapter(aVar3);
                        RecyclerView recyclerView2 = (RecyclerView) view.findViewById(R.id.rv_skor);
                        i.b(recyclerView2, "rv_skor");
                        recyclerView2.setVisibility(0);
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(R.id.cl_nodata);
                        i.b(constraintLayout2, "cl_nodata");
                        constraintLayout2.setVisibility(8);
                        constraintLayout = (ConstraintLayout) view.findViewById(R.id.cl_kategori);
                        i.b(constraintLayout, "cl_kategori");
                    } else {
                        Double skor3 = skor2.getSkor();
                        if (skor3 != null) {
                            num = Integer.valueOf((int) skor3.doubleValue());
                        }
                        if (num != null && num.intValue() == 0) {
                            RecyclerView recyclerView3 = (RecyclerView) view.findViewById(R.id.rv_skor);
                            i.b(recyclerView3, "rv_skor");
                            recyclerView3.setVisibility(8);
                            ConstraintLayout constraintLayout3 = (ConstraintLayout) view.findViewById(R.id.cl_kategori);
                            i.b(constraintLayout3, "cl_kategori");
                            constraintLayout3.setVisibility(8);
                            ConstraintLayout constraintLayout4 = (ConstraintLayout) view.findViewById(R.id.cl_nodata);
                            i.b(constraintLayout4, "cl_nodata");
                            constraintLayout4.setVisibility(0);
                            return;
                        }
                        if (skor2.getHasil() != null) {
                            TextView textView2 = (TextView) view.findViewById(R.id.tv_kategori);
                            i.b(textView2, "tv_kategori");
                            textView2.setText("Hasil : " + skor2.getHasil());
                        } else {
                            TextView textView3 = (TextView) view.findViewById(R.id.tv_kategori);
                            i.b(textView3, "tv_kategori");
                            textView3.setText("Hasil");
                        }
                        TextView textView4 = (TextView) view.findViewById(R.id.tv_score_kategori);
                        StringBuilder r = o0.b.a.a.a.r(textView4, "tv_score_kategori");
                        r.append(String.valueOf(num));
                        r.append(" / 100");
                        textView4.setText(r.toString());
                        ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.pb_kategori);
                        i.b(progressBar, "pb_kategori");
                        progressBar.setMax(100);
                        ProgressBar progressBar2 = (ProgressBar) view.findViewById(R.id.pb_kategori);
                        i.b(progressBar2, "pb_kategori");
                        progressBar2.setProgress(num != null ? num.intValue() : 0);
                        ConstraintLayout constraintLayout5 = (ConstraintLayout) view.findViewById(R.id.cl_kategori);
                        i.b(constraintLayout5, "cl_kategori");
                        constraintLayout5.setVisibility(0);
                        RecyclerView recyclerView4 = (RecyclerView) view.findViewById(R.id.rv_skor);
                        i.b(recyclerView4, "rv_skor");
                        recyclerView4.setVisibility(8);
                        constraintLayout = (ConstraintLayout) view.findViewById(R.id.cl_nodata);
                        i.b(constraintLayout, "cl_nodata");
                    }
                    constraintLayout.setVisibility(8);
                    return;
                }
                i.e();
                throw null;
            }
            i.f("facetAdapter");
            throw null;
        }
        i.f("holder");
        throw null;
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$d0' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public a g(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            View m = o0.b.a.a.a.m(viewGroup, R.layout.item_skor, viewGroup, false);
            i.b(m, "view");
            return new a(m);
        }
        i.f("parent");
        throw null;
    }
}
