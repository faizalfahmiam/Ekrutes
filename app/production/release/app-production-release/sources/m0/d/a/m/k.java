package m0.d.a.m;

import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import m0.d.a.b;
import m0.d.a.h;

@Deprecated
public class k extends Fragment {
    public final a f;
    public final m g = new a();
    public final Set<k> h = new HashSet();
    public h i;
    public k j;
    public Fragment k;

    public class a implements m {
        public a() {
        }

        public String toString() {
            return super.toString() + "{fragment=" + k.this + "}";
        }
    }

    public k() {
        a aVar = new a();
        this.f = aVar;
    }

    public final void a(Activity activity) {
        b();
        l lVar = b.b(activity).k;
        Objects.requireNonNull(lVar);
        k i2 = lVar.i(activity.getFragmentManager(), null, l.k(activity));
        this.j = i2;
        if (!equals(i2)) {
            this.j.h.add(this);
        }
    }

    public final void b() {
        k kVar = this.j;
        if (kVar != null) {
            kVar.h.remove(this);
            this.j = null;
        }
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            a(activity);
        } catch (IllegalStateException e) {
            if (Log.isLoggable("RMFragment", 5)) {
                Log.w("RMFragment", "Unable to register fragment with root", e);
            }
        }
    }

    public void onDestroy() {
        super.onDestroy();
        this.f.c();
        b();
    }

    public void onDetach() {
        super.onDetach();
        b();
    }

    public void onStart() {
        super.onStart();
        this.f.d();
    }

    public void onStop() {
        super.onStop();
        this.f.e();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{parent=");
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null) {
            parentFragment = this.k;
        }
        sb.append(parentFragment);
        sb.append("}");
        return sb.toString();
    }
}
