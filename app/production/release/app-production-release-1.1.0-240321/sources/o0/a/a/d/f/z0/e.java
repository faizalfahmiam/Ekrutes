package o0.a.a.d.f.z0;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.Pendidikan;
import com.csdev.ekrutes.industriui.editprofiletalent.pendidikan.ProfilePendidikanActivity;
import com.karumi.dexter.R;
import java.util.List;
import java.util.Objects;
import p0.z.c.i;
import u0.o.p;

public final class e<T> implements p<List<? extends Pendidikan>> {
    public final /* synthetic */ ProfilePendidikanActivity a;

    public e(ProfilePendidikanActivity profilePendidikanActivity) {
        this.a = profilePendidikanActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(List<? extends Pendidikan> list) {
        List<? extends Pendidikan> list2 = list;
        i.b(list2, "it");
        if (!list2.isEmpty()) {
            View y = this.a.y(R.id.inc_nodata);
            i.b(y, "inc_nodata");
            y.setVisibility(8);
            ProfilePendidikanActivity profilePendidikanActivity = this.a;
            Objects.requireNonNull(profilePendidikanActivity);
            d dVar = new d(new h(profilePendidikanActivity), new i(profilePendidikanActivity));
            profilePendidikanActivity.v = dVar;
            dVar.c.clear();
            dVar.c.addAll(list2);
            dVar.d = true;
            RecyclerView recyclerView = (RecyclerView) profilePendidikanActivity.y(R.id.rv_pendidikan);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.setHasFixedSize(true);
            d dVar2 = profilePendidikanActivity.v;
            if (dVar2 != null) {
                recyclerView.setAdapter(dVar2);
            } else {
                i.g("pendidikanAdapter");
                throw null;
            }
        } else {
            View y2 = this.a.y(R.id.inc_nodata);
            i.b(y2, "inc_nodata");
            y2.setVisibility(0);
        }
    }
}
