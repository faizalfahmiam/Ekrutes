package o0.a.a.d.k;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.KotaEvent;
import com.csdev.ekrutes.data.model.ListEvent;
import com.karumi.dexter.R;
import java.util.ArrayList;
import java.util.List;
import o0.d.a.b;
import p0.t;
import p0.v.f;
import p0.z.b.p;
import p0.z.c.i;

public final class g extends RecyclerView.g<a> {
    public ArrayList<ListEvent> c = new ArrayList<>();
    public final p<ListEvent, Integer, t> d;

    public static final class a extends RecyclerView.d0 {
        public a(View view) {
            super(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: p0.z.b.p<? super com.csdev.ekrutes.data.model.ListEvent, ? super java.lang.Integer, p0.t> */
    /* JADX WARN: Multi-variable type inference failed */
    public g(p<? super ListEvent, ? super Integer, t> pVar) {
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
            ListEvent listEvent = this.c.get(i);
            i.b(listEvent, "listData[position]");
            ListEvent listEvent2 = listEvent;
            p<ListEvent, Integer, t> pVar = this.d;
            if (pVar != null) {
                View view = aVar2.a;
                ((o0.d.a.g) b.e(view.getContext()).p(listEvent2.getGambarHeader()).o(R.color.colorPrimary)).B((ImageView) view.findViewById(R.id.iv_event));
                TextView textView = (TextView) view.findViewById(R.id.tv_nama_event);
                i.b(textView, "tv_nama_event");
                textView.setText(listEvent2.getJudul());
                TextView textView2 = (TextView) view.findViewById(R.id.tv_waktu_event);
                StringBuilder r = o0.b.a.a.a.r(textView2, "tv_waktu_event");
                r.append(listEvent2.getWaktuBuka());
                r.append(" - ");
                r.append(listEvent2.getWaktuTutup());
                textView2.setText(r.toString());
                ArrayList arrayList = new ArrayList();
                if (listEvent2.getKotaEvent() != null) {
                    List<KotaEvent> kotaEvent = listEvent2.getKotaEvent();
                    if (kotaEvent != null) {
                        int size = kotaEvent.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            List<KotaEvent> kotaEvent2 = listEvent2.getKotaEvent();
                            if (kotaEvent2 != null) {
                                String namaKota = kotaEvent2.get(i2).getNamaKota();
                                if (namaKota != null) {
                                    arrayList.add(namaKota);
                                }
                            } else {
                                i.e();
                                throw null;
                            }
                        }
                        String x = arrayList.size() > 0 ? f.x(arrayList, "\n", null, null, 0, null, null, 62) : "-";
                        TextView textView3 = (TextView) view.findViewById(R.id.tv_lokasi_event);
                        i.b(textView3, "tv_lokasi_event");
                        textView3.setText(x);
                    } else {
                        i.e();
                        throw null;
                    }
                }
                ((ConstraintLayout) view.findViewById(R.id.cl_event)).setOnClickListener(new f(listEvent2, pVar, i));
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
            View m = o0.b.a.a.a.m(viewGroup, R.layout.item_event, viewGroup, false);
            i.b(m, "view");
            return new a(m);
        }
        i.f("parent");
        throw null;
    }
}
