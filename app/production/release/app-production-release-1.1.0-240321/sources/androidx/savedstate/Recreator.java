package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import u0.o.e;
import u0.o.h;
import u0.o.j;
import u0.o.k;
import u0.v.a;
import u0.v.c;

@SuppressLint({"RestrictedApi"})
public final class Recreator implements h {
    public final c a;

    public static final class a implements a.b {
        public final Set<String> a = new HashSet();

        public a(u0.v.a aVar) {
            if (aVar.a.i("androidx.savedstate.Restarter", this) != null) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
        }

        @Override // u0.v.a.b
        public Bundle a() {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.a));
            return bundle;
        }
    }

    public Recreator(c cVar) {
        this.a = cVar;
    }

    @Override // u0.o.h
    public void d(j jVar, e.a aVar) {
        Class cls;
        if (aVar == e.a.ON_CREATE) {
            ((k) jVar.a()).a.j(this);
            Bundle a2 = this.a.d().a("androidx.savedstate.Restarter");
            if (a2 != null) {
                ArrayList<String> stringArrayList = a2.getStringArrayList("classes_to_restore");
                if (stringArrayList != null) {
                    Iterator<String> it = stringArrayList.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        try {
                            try {
                                Constructor<? extends U> declaredConstructor = Class.forName(next, false, Recreator.class.getClassLoader()).asSubclass(a.AbstractC0249a.class).getDeclaredConstructor(new Class[0]);
                                declaredConstructor.setAccessible(true);
                                try {
                                    ((a.AbstractC0249a) declaredConstructor.newInstance(new Object[0])).a(this.a);
                                } catch (Exception e) {
                                    throw new RuntimeException(o0.b.a.a.a.h("Failed to instantiate ", next), e);
                                }
                            } catch (NoSuchMethodException e2) {
                                StringBuilder s = o0.b.a.a.a.s("Class");
                                s.append(cls.getSimpleName());
                                s.append(" must have default constructor in order to be automatically recreated");
                                throw new IllegalStateException(s.toString(), e2);
                            }
                        } catch (ClassNotFoundException e3) {
                            throw new RuntimeException(o0.b.a.a.a.i("Class ", next, " wasn't found"), e3);
                        }
                    }
                    return;
                }
                throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
            }
            return;
        }
        throw new AssertionError("Next event must be ON_CREATE");
    }
}
