package o0.h.b.g;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import o0.h.b.n.a;

public final /* synthetic */ class i implements a {
    public final Set a;

    public i(Set set) {
        this.a = set;
    }

    @Override // o0.h.b.n.a
    public Object get() {
        Set<t> set = this.a;
        int i = k.e;
        HashSet hashSet = new HashSet();
        for (t tVar : set) {
            hashSet.add(tVar.get());
        }
        return Collections.unmodifiableSet(hashSet);
    }
}
