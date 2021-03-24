package o0.a.a.d.f.u0;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.BahasaUser;
import com.csdev.ekrutes.industriui.editprofiletalent.bahasa.ProfileBahasaActivity;
import com.karumi.dexter.R;
import java.util.List;
import java.util.Objects;
import p0.z.c.i;
import u0.o.p;

public final class f<T> implements p<List<? extends BahasaUser>> {
    public final /* synthetic */ ProfileBahasaActivity a;

    public f(ProfileBahasaActivity profileBahasaActivity) {
        this.a = profileBahasaActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(List<? extends BahasaUser> list) {
        List<? extends BahasaUser> list2 = list;
        i.b(list2, "it");
        if (!list2.isEmpty()) {
            View y = this.a.y(R.id.inc_nodata);
            i.b(y, "inc_nodata");
            y.setVisibility(8);
            ProfileBahasaActivity profileBahasaActivity = this.a;
            Objects.requireNonNull(profileBahasaActivity);
            profileBahasaActivity.v = new a(new i(profileBahasaActivity), new j(profileBahasaActivity));
            RecyclerView recyclerView = (RecyclerView) profileBahasaActivity.y(R.id.rv_bahasa);
            i.b(recyclerView, "rv_bahasa");
            recyclerView.setLayoutManager(new LinearLayoutManager(1, false));
            a aVar = profileBahasaActivity.v;
            if (aVar != null) {
                aVar.c.clear();
                aVar.c.addAll(list2);
                RecyclerView recyclerView2 = (RecyclerView) profileBahasaActivity.y(R.id.rv_bahasa);
                i.b(recyclerView2, "rv_bahasa");
                a aVar2 = profileBahasaActivity.v;
                if (aVar2 != null) {
                    recyclerView2.setAdapter(aVar2);
                } else {
                    i.g("adapter");
                    throw null;
                }
            } else {
                i.g("adapter");
                throw null;
            }
        } else {
            View y2 = this.a.y(R.id.inc_nodata);
            i.b(y2, "inc_nodata");
            y2.setVisibility(0);
        }
    }
}
