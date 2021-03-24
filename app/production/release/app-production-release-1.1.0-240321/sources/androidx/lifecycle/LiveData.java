package androidx.lifecycle;

import java.util.Map;
import u0.o.e;
import u0.o.h;
import u0.o.j;
import u0.o.k;
import u0.o.p;

public abstract class LiveData<T> {
    public static final Object j = new Object();
    public final Object a = new Object();
    public u0.c.a.b.b<p<? super T>, LiveData<T>.b> b = new u0.c.a.b.b<>();
    public int c = 0;
    public volatile Object d;
    public volatile Object e;
    public int f;
    public boolean g;
    public boolean h;
    public final Runnable i;

    public class LifecycleBoundObserver extends LiveData<T>.b implements h {
        public final j e;

        public LifecycleBoundObserver(j jVar, p<? super T> pVar) {
            super(pVar);
            this.e = jVar;
        }

        @Override // u0.o.h
        public void d(j jVar, e.a aVar) {
            if (((k) this.e.a()).b == e.b.DESTROYED) {
                LiveData.this.g(this.a);
            } else {
                g(k());
            }
        }

        @Override // androidx.lifecycle.LiveData.b
        public void i() {
            ((k) this.e.a()).a.j(this);
        }

        @Override // androidx.lifecycle.LiveData.b
        public boolean j(j jVar) {
            return this.e == jVar;
        }

        @Override // androidx.lifecycle.LiveData.b
        public boolean k() {
            return ((k) this.e.a()).b.compareTo(e.b.STARTED) >= 0;
        }
    }

    public class a implements Runnable {
        public a() {
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: androidx.lifecycle.LiveData */
        /* JADX WARN: Multi-variable type inference failed */
        public void run() {
            Object obj;
            synchronized (LiveData.this.a) {
                obj = LiveData.this.e;
                LiveData.this.e = LiveData.j;
            }
            LiveData.this.h(obj);
        }
    }

    public abstract class b {
        public final p<? super T> a;
        public boolean b;
        public int c = -1;

        public b(p<? super T> pVar) {
            this.a = pVar;
        }

        public void g(boolean z) {
            if (z != this.b) {
                this.b = z;
                LiveData liveData = LiveData.this;
                int i = liveData.c;
                int i2 = 1;
                boolean z2 = i == 0;
                if (!z) {
                    i2 = -1;
                }
                liveData.c = i + i2;
                if (z2 && z) {
                    liveData.e();
                }
                LiveData liveData2 = LiveData.this;
                if (liveData2.c == 0 && !this.b) {
                    liveData2.f();
                }
                if (this.b) {
                    LiveData.this.c(this);
                }
            }
        }

        public void i() {
        }

        public boolean j(j jVar) {
            return false;
        }

        public abstract boolean k();
    }

    public LiveData() {
        Object obj = j;
        this.e = obj;
        this.i = new a();
        this.d = obj;
        this.f = -1;
    }

    public static void a(String str) {
        if (!u0.c.a.a.a.d().a.b()) {
            throw new IllegalStateException(o0.b.a.a.a.i("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(LiveData<T>.b bVar) {
        if (bVar.b) {
            if (!bVar.k()) {
                bVar.g(false);
                return;
            }
            int i2 = bVar.c;
            int i3 = this.f;
            if (i2 < i3) {
                bVar.c = i3;
                bVar.a.a((Object) this.d);
            }
        }
    }

    public void c(LiveData<T>.b bVar) {
        if (this.g) {
            this.h = true;
            return;
        }
        this.g = true;
        do {
            this.h = false;
            if (bVar == null) {
                u0.c.a.b.b<K, V>.d g2 = this.b.g();
                while (g2.hasNext()) {
                    b((b) ((Map.Entry) g2.next()).getValue());
                    if (this.h) {
                        break;
                    }
                }
            } else {
                b(bVar);
                bVar = null;
            }
        } while (this.h);
        this.g = false;
    }

    public void d(j jVar, p<? super T> pVar) {
        a("observe");
        if (((k) jVar.a()).b != e.b.DESTROYED) {
            LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(jVar, pVar);
            LiveData<T>.b i2 = this.b.i(pVar, lifecycleBoundObserver);
            if (i2 != null && !i2.j(jVar)) {
                throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
            } else if (i2 == null) {
                jVar.a().a(lifecycleBoundObserver);
            }
        }
    }

    public void e() {
    }

    public void f() {
    }

    public void g(p<? super T> pVar) {
        a("removeObserver");
        LiveData<T>.b j2 = this.b.j(pVar);
        if (j2 != null) {
            j2.i();
            j2.g(false);
        }
    }

    public abstract void h(T t);
}
