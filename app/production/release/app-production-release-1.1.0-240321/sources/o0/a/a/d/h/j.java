package o0.a.a.d.h;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.Job;
import com.csdev.ekrutes.data.model.Lowongan;
import com.karumi.dexter.R;
import java.util.List;
import java.util.Objects;
import p0.z.c.i;
import u0.o.p;

public final class j<T> implements p<Job> {
    public final /* synthetic */ c a;

    public j(c cVar) {
        this.a = cVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(Job job) {
        Job job2 = job;
        this.a.f0 = false;
        if (job2.getResult() != null) {
            List<Lowongan> result = job2.getResult();
            if (result == null) {
                i.e();
                throw null;
            } else if (!result.isEmpty()) {
                List<Lowongan> result2 = job2.getResult();
                if (result2 != null) {
                    c cVar = this.a;
                    Objects.requireNonNull(cVar);
                    t tVar = new t(new e(cVar), new f(cVar));
                    tVar.c.clear();
                    tVar.c.addAll(result2);
                    cVar.d0 = new LinearLayoutManager(cVar.h());
                    RecyclerView recyclerView = (RecyclerView) cVar.v0(R.id.rv_lowongan);
                    LinearLayoutManager linearLayoutManager = cVar.d0;
                    if (linearLayoutManager != null) {
                        recyclerView.setLayoutManager(linearLayoutManager);
                        recyclerView.setHasFixedSize(true);
                        recyclerView.setAdapter(tVar);
                        recyclerView.addOnScrollListener(new d(cVar, tVar));
                        tVar.a.b();
                        return;
                    }
                    i.g("linearLayoutManager");
                    throw null;
                }
            } else {
                this.a.e0 = true;
            }
        }
    }
}
