package o0.a.a.d.f.y0;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.KeahlianUser;
import com.csdev.ekrutes.industriui.editprofiletalent.keahlian.ProfileKeahlianActivity;
import com.karumi.dexter.R;
import java.util.List;
import java.util.Objects;
import p0.z.c.i;
import u0.o.p;

public final class e<T> implements p<List<? extends KeahlianUser>> {
    public final /* synthetic */ ProfileKeahlianActivity a;

    public e(ProfileKeahlianActivity profileKeahlianActivity) {
        this.a = profileKeahlianActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(List<? extends KeahlianUser> list) {
        List<? extends KeahlianUser> list2 = list;
        i.b(list2, "it");
        if (!list2.isEmpty()) {
            ProfileKeahlianActivity profileKeahlianActivity = this.a;
            int i = ProfileKeahlianActivity.x;
            Objects.requireNonNull(profileKeahlianActivity);
            profileKeahlianActivity.v = new a(new h(profileKeahlianActivity), new i(profileKeahlianActivity));
            RecyclerView recyclerView = (RecyclerView) profileKeahlianActivity.y(R.id.rv_keahlian);
            i.b(recyclerView, "rv_keahlian");
            recyclerView.setLayoutManager(new LinearLayoutManager(1, false));
            a aVar = profileKeahlianActivity.v;
            if (aVar != null) {
                aVar.c.clear();
                aVar.c.addAll(list2);
                RecyclerView recyclerView2 = (RecyclerView) profileKeahlianActivity.y(R.id.rv_keahlian);
                i.b(recyclerView2, "rv_keahlian");
                a aVar2 = profileKeahlianActivity.v;
                if (aVar2 != null) {
                    recyclerView2.setAdapter(aVar2);
                    View y = this.a.y(R.id.inc_nodata);
                    i.b(y, "inc_nodata");
                    y.setVisibility(8);
                    return;
                }
                i.g("adapter");
                throw null;
            }
            i.g("adapter");
            throw null;
        }
        View y2 = this.a.y(R.id.inc_nodata);
        i.b(y2, "inc_nodata");
        y2.setVisibility(0);
    }
}
