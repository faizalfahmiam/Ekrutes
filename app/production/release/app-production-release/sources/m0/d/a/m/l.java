package m0.d.a.m;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import m0.d.a.h;
import m0.d.a.r.j;
import s0.l.b.e;
import s0.l.b.q;

public class l implements Handler.Callback {
    public static final b i = new a();
    public volatile h a;
    public final Map<FragmentManager, k> b = new HashMap();
    public final Map<q, o> c = new HashMap();
    public final Handler d;
    public final b e;
    public final s0.e.a<View, Fragment> f = new s0.e.a<>();
    public final s0.e.a<View, android.app.Fragment> g = new s0.e.a<>();
    public final Bundle h = new Bundle();

    public class a implements b {
    }

    public interface b {
    }

    public l(b bVar) {
        this.e = bVar == null ? i : bVar;
        this.d = new Handler(Looper.getMainLooper(), this);
    }

    public static Activity a(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static void c(Collection<Fragment> collection, Map<View, Fragment> map) {
        View view;
        if (collection != null) {
            for (Fragment fragment : collection) {
                if (!(fragment == null || (view = fragment.I) == null)) {
                    map.put(view, fragment);
                    c(fragment.g().L(), map);
                }
            }
        }
    }

    public static boolean k(Context context) {
        Activity a2 = a(context);
        return a2 == null || !a2.isFinishing();
    }

    @TargetApi(26)
    @Deprecated
    public final void b(FragmentManager fragmentManager, s0.e.a<View, android.app.Fragment> aVar) {
        if (Build.VERSION.SDK_INT >= 26) {
            for (android.app.Fragment fragment : fragmentManager.getFragments()) {
                if (fragment.getView() != null) {
                    aVar.put(fragment.getView(), fragment);
                    b(fragment.getChildFragmentManager(), aVar);
                }
            }
            return;
        }
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            this.h.putInt("key", i2);
            android.app.Fragment fragment2 = null;
            try {
                fragment2 = fragmentManager.getFragment(this.h, "key");
            } catch (Exception unused) {
            }
            if (fragment2 != null) {
                if (fragment2.getView() != null) {
                    aVar.put(fragment2.getView(), fragment2);
                    b(fragment2.getChildFragmentManager(), aVar);
                }
                i2 = i3;
            } else {
                return;
            }
        }
    }

    @Deprecated
    public final h d(Context context, FragmentManager fragmentManager, android.app.Fragment fragment, boolean z) {
        k i2 = i(fragmentManager, fragment, z);
        h hVar = i2.i;
        if (hVar != null) {
            return hVar;
        }
        m0.d.a.b b2 = m0.d.a.b.b(context);
        b bVar = this.e;
        a aVar = i2.f;
        m mVar = i2.g;
        Objects.requireNonNull((a) bVar);
        h hVar2 = new h(b2, aVar, mVar, context);
        i2.i = hVar2;
        return hVar2;
    }

    public h e(Activity activity) {
        if (j.g()) {
            return f(activity.getApplicationContext());
        }
        if (!activity.isDestroyed()) {
            return d(activity, activity.getFragmentManager(), null, k(activity));
        }
        throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
    }

    public h f(Context context) {
        if (context != null) {
            if (j.h() && !(context instanceof Application)) {
                if (context instanceof e) {
                    return h((e) context);
                }
                if (context instanceof Activity) {
                    return e((Activity) context);
                }
                if (context instanceof ContextWrapper) {
                    ContextWrapper contextWrapper = (ContextWrapper) context;
                    if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                        return f(contextWrapper.getBaseContext());
                    }
                }
            }
            if (this.a == null) {
                synchronized (this) {
                    if (this.a == null) {
                        m0.d.a.b b2 = m0.d.a.b.b(context.getApplicationContext());
                        b bVar = this.e;
                        b bVar2 = new b();
                        g gVar = new g();
                        Context applicationContext = context.getApplicationContext();
                        Objects.requireNonNull((a) bVar);
                        this.a = new h(b2, bVar2, gVar, applicationContext);
                    }
                }
            }
            return this.a;
        }
        throw new IllegalArgumentException("You cannot start a load on a null Context");
    }

    public h g(Fragment fragment) {
        View view;
        Objects.requireNonNull(fragment.h(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (j.g()) {
            return f(fragment.h().getApplicationContext());
        }
        return l(fragment.h(), fragment.g(), fragment, fragment.y() && !fragment.C && (view = fragment.I) != null && view.getWindowToken() != null && fragment.I.getVisibility() == 0);
    }

    public h h(e eVar) {
        if (j.g()) {
            return f(eVar.getApplicationContext());
        }
        if (!eVar.isDestroyed()) {
            return l(eVar, eVar.n(), null, k(eVar));
        }
        throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
    }

    public boolean handleMessage(Message message) {
        Object obj;
        Map map;
        Object obj2;
        int i2 = message.what;
        Object obj3 = null;
        boolean z = true;
        if (i2 == 1) {
            obj2 = (FragmentManager) message.obj;
            map = this.b;
        } else if (i2 != 2) {
            z = false;
            obj = null;
            if (z && obj3 == null && Log.isLoggable("RMRetriever", 5)) {
                Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj);
            }
            return z;
        } else {
            obj2 = (q) message.obj;
            map = this.c;
        }
        obj3 = map.remove(obj2);
        obj = obj2;
        Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj);
        return z;
    }

    public final k i(FragmentManager fragmentManager, android.app.Fragment fragment, boolean z) {
        k kVar = (k) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (kVar == null && (kVar = this.b.get(fragmentManager)) == null) {
            kVar = new k();
            kVar.k = fragment;
            if (!(fragment == null || fragment.getActivity() == null)) {
                kVar.a(fragment.getActivity());
            }
            if (z) {
                kVar.f.d();
            }
            this.b.put(fragmentManager, kVar);
            fragmentManager.beginTransaction().add(kVar, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.d.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return kVar;
    }

    public final o j(q qVar, Fragment fragment, boolean z) {
        o oVar = (o) qVar.H("com.bumptech.glide.manager");
        if (oVar == null && (oVar = this.c.get(qVar)) == null) {
            oVar = new o();
            oVar.d0 = fragment;
            if (!(fragment == null || fragment.h() == null)) {
                Fragment fragment2 = fragment;
                while (true) {
                    Fragment fragment3 = fragment2.y;
                    if (fragment3 == null) {
                        break;
                    }
                    fragment2 = fragment3;
                }
                q qVar2 = fragment2.v;
                if (qVar2 != null) {
                    oVar.u0(fragment.h(), qVar2);
                }
            }
            if (z) {
                oVar.Y.d();
            }
            this.c.put(qVar, oVar);
            s0.l.b.a aVar = new s0.l.b.a(qVar);
            aVar.g(0, oVar, "com.bumptech.glide.manager", 1);
            aVar.f(true);
            this.d.obtainMessage(2, qVar).sendToTarget();
        }
        return oVar;
    }

    public final h l(Context context, q qVar, Fragment fragment, boolean z) {
        o j = j(qVar, fragment, z);
        h hVar = j.c0;
        if (hVar != null) {
            return hVar;
        }
        m0.d.a.b b2 = m0.d.a.b.b(context);
        b bVar = this.e;
        a aVar = j.Y;
        m mVar = j.Z;
        Objects.requireNonNull((a) bVar);
        h hVar2 = new h(b2, aVar, mVar, context);
        j.c0 = hVar2;
        return hVar2;
    }
}
