package m0.i.a;

import android.util.LruCache;
import m0.i.a.n;

public class m extends LruCache<String, n.a> {
    public m(n nVar, int i) {
        super(i);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // android.util.LruCache
    public int sizeOf(String str, n.a aVar) {
        return aVar.b;
    }
}
