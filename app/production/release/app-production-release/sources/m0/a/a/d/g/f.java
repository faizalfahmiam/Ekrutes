package m0.a.a.d.g;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.Job;
import com.csdev.ekrutes.data.model.Lowongan;
import java.util.List;
import java.util.Objects;
import n0.z.c.i;
import s0.o.p;

public final class f<T> implements p<Job> {
    public final /* synthetic */ a a;

    public f(a aVar) {
        this.a = aVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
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
                    a aVar = this.a;
                    Objects.requireNonNull(aVar);
                    q qVar = new q(new c(aVar), new d(aVar));
                    qVar.c.clear();
                    qVar.c.addAll(result2);
                    aVar.d0 = new LinearLayoutManager(aVar.h());
                    RecyclerView recyclerView = (RecyclerView) aVar.v0(2131362358);
                    LinearLayoutManager linearLayoutManager = aVar.d0;
                    if (linearLayoutManager != null) {
                        recyclerView.setLayoutManager(linearLayoutManager);
                        recyclerView.setHasFixedSize(true);
                        recyclerView.setAdapter(qVar);
                        recyclerView.addOnScrollListener(new b(aVar, qVar));
                        qVar.a.b();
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
