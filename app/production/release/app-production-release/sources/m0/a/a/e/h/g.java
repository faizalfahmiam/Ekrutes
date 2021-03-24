package m0.a.a.e.h;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import n0.z.c.i;

public abstract class g extends Fragment {
    @Override // androidx.fragment.app.Fragment
    public void N() {
        this.G = true;
        t0();
    }

    @Override // androidx.fragment.app.Fragment
    public void b0(View view, Bundle bundle) {
        if (view != null) {
            u0();
        } else {
            i.f("view");
            throw null;
        }
    }

    public void t0() {
    }

    public abstract void u0();
}
