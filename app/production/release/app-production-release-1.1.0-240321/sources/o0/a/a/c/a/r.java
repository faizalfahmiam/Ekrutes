package o0.a.a.c.a;

import android.widget.EditText;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.ListData;
import com.csdev.ekrutes.data.model.Posisi;
import com.csdev.ekrutes.generalui.list.ListActivity;
import com.karumi.dexter.R;
import java.util.List;
import java.util.Objects;
import p0.z.c.i;
import u0.o.p;

public final class r<T> implements p<List<? extends Posisi>> {
    public final /* synthetic */ ListActivity a;

    public r(ListActivity listActivity) {
        this.a = listActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(List<? extends Posisi> list) {
        List<? extends Posisi> list2 = list;
        i.b(list2, "it");
        if (!list2.isEmpty()) {
            ListActivity listActivity = this.a;
            int i = ListActivity.A;
            Objects.requireNonNull(listActivity);
            listActivity.v = new v(new i(listActivity));
            int size = list2.size();
            for (int i2 = 0; i2 < size; i2++) {
                listActivity.w.add(new ListData(((Posisi) list2.get(i2)).getIdPosisi(), ((Posisi) list2.get(i2)).getPosisi(), false));
            }
            v vVar = listActivity.v;
            if (vVar != null) {
                vVar.l(listActivity.w);
                RecyclerView recyclerView = (RecyclerView) listActivity.y(R.id.rv_search);
                recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
                recyclerView.setHasFixedSize(true);
                v vVar2 = listActivity.v;
                if (vVar2 != null) {
                    recyclerView.setAdapter(vVar2);
                    ((EditText) listActivity.y(R.id.et_search)).addTextChangedListener(new j(listActivity));
                    return;
                }
                i.g("listAdapter");
                throw null;
            }
            i.g("listAdapter");
            throw null;
        }
    }
}
