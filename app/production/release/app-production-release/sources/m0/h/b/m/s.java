package m0.h.b.m;

import android.os.Bundle;

public final class s extends q<Bundle> {
    public s(int i, Bundle bundle) {
        super(i, 1, bundle);
    }

    @Override // m0.h.b.m.q
    public final void a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("data");
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        c(bundle2);
    }

    @Override // m0.h.b.m.q
    public final boolean d() {
        return false;
    }
}
