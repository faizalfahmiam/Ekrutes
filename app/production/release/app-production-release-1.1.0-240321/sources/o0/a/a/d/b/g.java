package o0.a.a.d.b;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.BasicTes;
import com.karumi.dexter.R;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;
import o0.d.a.b;
import p0.t;
import p0.z.b.p;
import p0.z.c.i;

public final class g extends RecyclerView.g<a> {
    public ArrayList<BasicTes> c = new ArrayList<>();
    public final p<BasicTes, Integer, t> d;

    public static final class a extends RecyclerView.d0 {
        public a(View view) {
            super(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: p0.z.b.p<? super com.csdev.ekrutes.data.model.BasicTes, ? super java.lang.Integer, p0.t> */
    /* JADX WARN: Multi-variable type inference failed */
    public g(p<? super BasicTes, ? super Integer, t> pVar) {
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
            BasicTes basicTes = this.c.get(i);
            i.b(basicTes, "listTes[position]");
            BasicTes basicTes2 = basicTes;
            p<BasicTes, Integer, t> pVar = this.d;
            if (pVar != null) {
                View view = aVar2.a;
                TextView textView = (TextView) view.findViewById(R.id.tv_test);
                i.b(textView, "tv_test");
                textView.setText(basicTes2.getNama());
                b.e(view.getContext()).p(basicTes2.getUrlIcon()).B((CircleImageView) view.findViewById(R.id.civ_tes));
                if (i.a(basicTes2.getStatusTest(), "0")) {
                    ((ConstraintLayout) view.findViewById(R.id.cl_daftar_test)).setOnClickListener(new f(basicTes2, pVar, i));
                    return;
                }
                ((TextView) view.findViewById(R.id.tv_test)).setTextColor(u0.h.c.a.b(view.getContext(), R.color.colorTextDisabled));
                ((ImageView) view.findViewById(R.id.iv_icontes)).setImageDrawable(view.getContext().getDrawable(R.drawable.icon_check_circle_green));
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
            View m = o0.b.a.a.a.m(viewGroup, R.layout.item_daftar_tes, viewGroup, false);
            i.b(m, "view");
            return new a(m);
        }
        i.f("parent");
        throw null;
    }
}
