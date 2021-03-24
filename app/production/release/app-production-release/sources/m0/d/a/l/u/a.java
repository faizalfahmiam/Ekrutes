package m0.d.a.l.u;

import android.os.Process;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import m0.d.a.l.m;
import m0.d.a.l.u.q;

public final class a {
    public final boolean a;
    public final Map<m, b> b = new HashMap();
    public final ReferenceQueue<q<?>> c = new ReferenceQueue<>();
    public q.a d;

    /* renamed from: m0.d.a.l.u.a$a  reason: collision with other inner class name */
    public class ThreadFactoryC0028a implements ThreadFactory {

        /* renamed from: m0.d.a.l.u.a$a$a  reason: collision with other inner class name */
        public class RunnableC0029a implements Runnable {
            public final /* synthetic */ Runnable f;

            public RunnableC0029a(ThreadFactoryC0028a aVar, Runnable runnable) {
                this.f = runnable;
            }

            public void run() {
                Process.setThreadPriority(10);
                this.f.run();
            }
        }

        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC0029a(this, runnable), "glide-active-resources");
        }
    }

    public static final class b extends WeakReference<q<?>> {
        public final m a;
        public final boolean b;
        public w<?> c;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX DEBUG: Type inference failed for r1v4. Raw type applied. Possible types: m0.d.a.l.u.w<Z> */
        public b(m mVar, q<?> qVar, ReferenceQueue<? super q<?>> referenceQueue, boolean z) {
            super(qVar, referenceQueue);
            w wVar;
            Objects.requireNonNull(mVar, "Argument must not be null");
            this.a = mVar;
            if (!qVar.f || !z) {
                wVar = (w<Z>) false;
            } else {
                w wVar2 = (w<Z>) qVar.h;
                Objects.requireNonNull(wVar2, "Argument must not be null");
                wVar = wVar2;
            }
            this.c = wVar;
            this.b = qVar.f;
        }
    }

    public a(boolean z) {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC0028a());
        this.a = z;
        newSingleThreadExecutor.execute(new b(this));
    }

    public synchronized void a(m mVar, q<?> qVar) {
        b put = this.b.put(mVar, new b(mVar, qVar, this.c, this.a));
        if (put != null) {
            put.c = null;
            put.clear();
        }
    }

    public void b(b bVar) {
        synchronized (this) {
            this.b.remove(bVar.a);
            if (bVar.b) {
                w<?> wVar = bVar.c;
                if (wVar != null) {
                    this.d.a(bVar.a, new q<>(wVar, true, false, bVar.a, this.d));
                }
            }
        }
    }
}
