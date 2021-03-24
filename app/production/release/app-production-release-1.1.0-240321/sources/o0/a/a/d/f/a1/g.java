package o0.a.a.d.f.a1;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.Pengalaman;
import com.csdev.ekrutes.industriui.editprofiletalent.pengalaman.ProfilePengalamanActivity;
import com.karumi.dexter.R;
import java.util.List;
import java.util.Objects;
import p0.z.c.i;
import u0.o.p;

public final class g<T> implements p<List<? extends Pengalaman>> {
    public final /* synthetic */ ProfilePengalamanActivity a;

    public g(ProfilePengalamanActivity profilePengalamanActivity) {
        this.a = profilePengalamanActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(List<? extends Pengalaman> list) {
        List<? extends Pengalaman> list2 = list;
        i.b(list2, "it");
        if (!list2.isEmpty()) {
            View y = this.a.y(R.id.inc_nodata);
            i.b(y, "inc_nodata");
            y.setVisibility(8);
            ProfilePengalamanActivity profilePengalamanActivity = this.a;
            Objects.requireNonNull(profilePengalamanActivity);
            f fVar = new f(new j(profilePengalamanActivity), new k(profilePengalamanActivity));
            profilePengalamanActivity.v = fVar;
            fVar.c.clear();
            fVar.c.addAll(list2);
            RecyclerView recyclerView = (RecyclerView) profilePengalamanActivity.y(R.id.rv_pengalaman);
            i.b(recyclerView, "rv_pengalaman");
            recyclerView.setLayoutManager(new LinearLayoutManager(1, false));
            RecyclerView recyclerView2 = (RecyclerView) profilePengalamanActivity.y(R.id.rv_pengalaman);
            i.b(recyclerView2, "rv_pengalaman");
            f fVar2 = profilePengalamanActivity.v;
            if (fVar2 != null) {
                recyclerView2.setAdapter(fVar2);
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
