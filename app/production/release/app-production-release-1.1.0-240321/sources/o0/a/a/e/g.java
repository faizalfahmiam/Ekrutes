package o0.a.a.e;

import java.util.concurrent.atomic.AtomicBoolean;
import u0.o.j;
import u0.o.o;
import u0.o.p;

public final class g<T> extends o<T> {
    public final AtomicBoolean k = new AtomicBoolean(false);

    public static final class a<T> implements p<T> {
        public final /* synthetic */ g a;
        public final /* synthetic */ p b;

        public a(g gVar, p pVar) {
            this.a = gVar;
            this.b = pVar;
        }

        @Override // u0.o.p
        public final void a(T t) {
            if (this.a.k.compareAndSet(true, false)) {
                this.b.a(t);
            }
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void d(j jVar, p<? super T> pVar) {
        if (this.c > 0) {
            e1.a.a.a("LOGW").b(o0.b.a.a.a.h("Message : ", "Multiple observers registered but only one will be notified of changes."), new Object[0]);
        }
        super.d(jVar, new a(this, pVar));
    }

    @Override // androidx.lifecycle.LiveData, u0.o.o
    public void h(T t) {
        this.k.set(true);
        super.h(t);
    }
}
