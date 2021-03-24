package o0.h.a.b.e.e;

import java.util.Collections;
import java.util.List;
import java.util.Map;

public final class i6 extends g6<FieldDescriptorType, Object> {
    public i6(int i) {
        super(i, null);
    }

    @Override // o0.h.a.b.e.e.g6
    public final void c() {
        if (!this.i) {
            for (int i = 0; i < e(); i++) {
                Map.Entry d = d(i);
                if (((y3) d.getKey()).d()) {
                    d.setValue(Collections.unmodifiableList((List) d.getValue()));
                }
            }
            for (Map.Entry entry : g()) {
                if (((y3) entry.getKey()).d()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.c();
    }
}
