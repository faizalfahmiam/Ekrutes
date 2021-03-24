package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import androidx.fragment.app.Fragment;
import u0.l.b.c;
import u0.o.e;
import u0.o.h;
import u0.o.j;
import u0.o.k;
import u0.s.b;
import u0.s.o;
import u0.s.q;

@q.b("dialog")
public final class DialogFragmentNavigator extends q<a> {
    public final Context a;
    public final u0.l.b.q b;
    public int c = 0;
    public h d = new h(this) {
        /* class androidx.navigation.fragment.DialogFragmentNavigator.AnonymousClass1 */

        @Override // u0.o.h
        public void d(j jVar, e.a aVar) {
            if (aVar == e.a.ON_STOP) {
                c cVar = (c) jVar;
                if (!cVar.v0().isShowing()) {
                    NavHostFragment.t0(cVar).h();
                }
            }
        }
    };

    public static class a extends u0.s.j implements b {
        public String n;

        public a(q<? extends a> qVar) {
            super(qVar);
        }

        @Override // u0.s.j
        public void l(Context context, AttributeSet attributeSet) {
            super.l(context, attributeSet);
            TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, u0.s.u.b.a);
            String string = obtainAttributes.getString(0);
            if (string != null) {
                this.n = string;
            }
            obtainAttributes.recycle();
        }
    }

    public DialogFragmentNavigator(Context context, u0.l.b.q qVar) {
        this.a = context;
        this.b = qVar;
    }

    /* Return type fixed from 'u0.s.j' to match base method */
    @Override // u0.s.q
    public a a() {
        return new a(this);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [u0.s.j, android.os.Bundle, u0.s.o, u0.s.q$a] */
    @Override // u0.s.q
    public u0.s.j b(a aVar, Bundle bundle, o oVar, q.a aVar2) {
        a aVar3 = aVar;
        if (this.b.R()) {
            Log.i("DialogFragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return null;
        }
        String str = aVar3.n;
        if (str != null) {
            if (str.charAt(0) == '.') {
                str = this.a.getPackageName() + str;
            }
            Fragment a2 = this.b.K().a(this.a.getClassLoader(), str);
            if (!c.class.isAssignableFrom(a2.getClass())) {
                StringBuilder s = o0.b.a.a.a.s("Dialog destination ");
                String str2 = aVar3.n;
                if (str2 != null) {
                    throw new IllegalArgumentException(o0.b.a.a.a.l(s, str2, " is not an instance of DialogFragment"));
                }
                throw new IllegalStateException("DialogFragment class was not set");
            }
            c cVar = (c) a2;
            cVar.m0(bundle);
            cVar.S.a(this.d);
            u0.l.b.q qVar = this.b;
            StringBuilder s2 = o0.b.a.a.a.s("androidx-nav-fragment:navigator:dialog:");
            int i = this.c;
            this.c = i + 1;
            s2.append(i);
            cVar.w0(qVar, s2.toString());
            return aVar3;
        }
        throw new IllegalStateException("DialogFragment class was not set");
    }

    @Override // u0.s.q
    public void c(Bundle bundle) {
        this.c = bundle.getInt("androidx-nav-dialogfragment:navigator:count", 0);
        for (int i = 0; i < this.c; i++) {
            u0.l.b.q qVar = this.b;
            c cVar = (c) qVar.H("androidx-nav-fragment:navigator:dialog:" + i);
            if (cVar != null) {
                cVar.S.a(this.d);
            } else {
                throw new IllegalStateException("DialogFragment " + i + " doesn't exist in the FragmentManager");
            }
        }
    }

    @Override // u0.s.q
    public Bundle d() {
        if (this.c == 0) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("androidx-nav-dialogfragment:navigator:count", this.c);
        return bundle;
    }

    @Override // u0.s.q
    public boolean e() {
        if (this.c == 0) {
            return false;
        }
        if (this.b.R()) {
            Log.i("DialogFragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return false;
        }
        u0.l.b.q qVar = this.b;
        StringBuilder s = o0.b.a.a.a.s("androidx-nav-fragment:navigator:dialog:");
        int i = this.c - 1;
        this.c = i;
        s.append(i);
        Fragment H = qVar.H(s.toString());
        if (H != null) {
            k kVar = H.S;
            kVar.a.j(this.d);
            ((c) H).t0(false, false);
        }
        return true;
    }
}
