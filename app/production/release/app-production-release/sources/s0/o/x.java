package s0.o;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class x {
    public final HashMap<String, v> a = new HashMap<>();

    public final void a() {
        for (v vVar : this.a.values()) {
            vVar.b = true;
            Map<String, Object> map = vVar.a;
            if (map != null) {
                synchronized (map) {
                    for (Object obj : vVar.a.values()) {
                        if (obj instanceof Closeable) {
                            try {
                                ((Closeable) obj).close();
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                        }
                    }
                }
            }
            vVar.g();
        }
        this.a.clear();
    }
}
