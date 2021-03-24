package androidx.lifecycle;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import u0.o.e;
import u0.o.h;
import u0.o.j;
import u0.o.k;
import u0.o.u;
import u0.o.v;
import u0.o.x;
import u0.o.y;
import u0.v.a;
import u0.v.c;

public final class SavedStateHandleController implements h {
    public final String a;
    public boolean b;
    public final u c;

    public static final class a implements a.AbstractC0249a {
        @Override // u0.v.a.AbstractC0249a
        public void a(c cVar) {
            if (cVar instanceof y) {
                x i = ((y) cVar).i();
                u0.v.a d = cVar.d();
                Objects.requireNonNull(i);
                Iterator it = new HashSet(i.a.keySet()).iterator();
                while (it.hasNext()) {
                    SavedStateHandleController.g(i.a.get((String) it.next()), d, cVar.a());
                }
                if (!new HashSet(i.a.keySet()).isEmpty()) {
                    d.b(a.class);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error: OnRecreation should be registered only on componentsthat implement ViewModelStoreOwner");
        }
    }

    public static void g(v vVar, u0.v.a aVar, e eVar) {
        Object obj;
        Map<String, Object> map = vVar.a;
        if (map == null) {
            obj = null;
        } else {
            synchronized (map) {
                obj = vVar.a.get("androidx.lifecycle.savedstate.vm.tag");
            }
        }
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) obj;
        if (savedStateHandleController != null && !savedStateHandleController.b) {
            savedStateHandleController.i(aVar, eVar);
            j(aVar, eVar);
        }
    }

    public static void j(final u0.v.a aVar, final e eVar) {
        e.b bVar = ((k) eVar).b;
        if (bVar != e.b.INITIALIZED) {
            if (!(bVar.compareTo(e.b.STARTED) >= 0)) {
                eVar.a(new h() {
                    /* class androidx.lifecycle.SavedStateHandleController.AnonymousClass1 */

                    @Override // u0.o.h
                    public void d(j jVar, e.a aVar) {
                        if (aVar == e.a.ON_START) {
                            ((k) eVar).a.j(this);
                            aVar.b(a.class);
                        }
                    }
                });
                return;
            }
        }
        aVar.b(a.class);
    }

    @Override // u0.o.h
    public void d(j jVar, e.a aVar) {
        if (aVar == e.a.ON_DESTROY) {
            this.b = false;
            ((k) jVar.a()).a.j(this);
        }
    }

    public void i(u0.v.a aVar, e eVar) {
        if (!this.b) {
            this.b = true;
            eVar.a(this);
            if (aVar.a.i(this.a, this.c.a) != null) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            return;
        }
        throw new IllegalStateException("Already attached to lifecycleOwner");
    }
}
