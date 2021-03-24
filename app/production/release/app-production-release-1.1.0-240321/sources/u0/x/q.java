package u0.x;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import o0.b.a.a.a;

public class q {
    public final Map<String, Object> a = new HashMap();
    public View b;
    public final ArrayList<i> c = new ArrayList<>();

    @Deprecated
    public q() {
    }

    public q(View view) {
        this.b = view;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.b == qVar.b && this.a.equals(qVar.a);
    }

    public int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public String toString() {
        StringBuilder s = a.s("TransitionValues@");
        s.append(Integer.toHexString(hashCode()));
        s.append(":\n");
        StringBuilder v = a.v(s.toString(), "    view = ");
        v.append(this.b);
        v.append("\n");
        String h = a.h(v.toString(), "    values:");
        for (String str : this.a.keySet()) {
            h = h + "    " + str + ": " + this.a.get(str) + "\n";
        }
        return h;
    }
}
