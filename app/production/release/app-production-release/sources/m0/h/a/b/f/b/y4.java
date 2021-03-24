package m0.h.a.b.f.b;

import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

public final class y4<V> extends FutureTask<V> implements Comparable<y4<V>> {
    public final long f;
    public final boolean g;
    public final String h;
    public final /* synthetic */ x4 i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public y4(x4 x4Var, Runnable runnable, String str) {
        super(runnable, null);
        this.i = x4Var;
        long andIncrement = x4.k.getAndIncrement();
        this.f = andIncrement;
        this.h = str;
        this.g = false;
        if (andIncrement == RecyclerView.FOREVER_NS) {
            x4Var.j().f.a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        y4 y4Var = (y4) obj;
        boolean z = this.g;
        if (z != y4Var.g) {
            return z ? -1 : 1;
        }
        long j = this.f;
        long j2 = y4Var.f;
        if (j < j2) {
            return -1;
        }
        if (j > j2) {
            return 1;
        }
        this.i.j().g.b("Two tasks share the same index. index", Long.valueOf(this.f));
        return 0;
    }

    public final void setException(Throwable th) {
        this.i.j().f.b(this.h, th);
        super.setException(th);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public y4(x4 x4Var, Callable<V> callable, boolean z, String str) {
        super(callable);
        this.i = x4Var;
        long andIncrement = x4.k.getAndIncrement();
        this.f = andIncrement;
        this.h = str;
        this.g = z;
        if (andIncrement == RecyclerView.FOREVER_NS) {
            x4Var.j().f.a("Tasks index overflow");
        }
    }
}
