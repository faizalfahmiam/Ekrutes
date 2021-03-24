package s0.s;

import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import s0.o.v;
import s0.o.w;
import s0.o.x;

public class g extends v {
    public static final w.a d = new a();
    public final HashMap<UUID, x> c = new HashMap<>();

    public class a implements w.a {
        @Override // s0.o.w.a
        public <T extends v> T a(Class<T> cls) {
            return new g();
        }
    }

    @Override // s0.o.v
    public void g() {
        for (x xVar : this.c.values()) {
            xVar.a();
        }
        this.c.clear();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NavControllerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} ViewModelStores (");
        Iterator<UUID> it = this.c.keySet().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
