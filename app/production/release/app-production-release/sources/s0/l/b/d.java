package s0.l.b;

import android.view.View;
import androidx.fragment.app.Fragment;

public class d extends k {
    public final /* synthetic */ Fragment a;

    public d(Fragment fragment) {
        this.a = fragment;
    }

    @Override // s0.l.b.k
    public View b(int i) {
        View view = this.a.I;
        if (view != null) {
            return view.findViewById(i);
        }
        throw new IllegalStateException("Fragment " + this + " does not have a view");
    }

    @Override // s0.l.b.k
    public boolean e() {
        return this.a.I != null;
    }
}
