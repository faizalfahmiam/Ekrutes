package o0.i.a;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import o0.i.a.e0;
import o0.i.a.t;

public class v extends ThreadPoolExecutor {

    public static final class a extends FutureTask<c> implements Comparable<a> {
        public final c f;

        public a(c cVar) {
            super(cVar, null);
            this.f = cVar;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // java.lang.Comparable
        public int compareTo(a aVar) {
            c cVar = this.f;
            t.e eVar = cVar.x;
            c cVar2 = aVar.f;
            t.e eVar2 = cVar2.x;
            return eVar == eVar2 ? cVar.f - cVar2.f : eVar2.ordinal() - eVar.ordinal();
        }
    }

    public v() {
        super(3, 3, 0, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new e0.b());
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        a aVar = new a((c) runnable);
        execute(aVar);
        return aVar;
    }
}
