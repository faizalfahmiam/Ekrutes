package u0.v;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.savedstate.Recreator;

@SuppressLint({"RestrictedApi"})
public final class a {
    public u0.c.a.b.b<String, b> a = new u0.c.a.b.b<>();
    public Bundle b;
    public boolean c;
    public Recreator.a d;
    public boolean e = true;

    /* renamed from: u0.v.a$a  reason: collision with other inner class name */
    public interface AbstractC0249a {
        void a(c cVar);
    }

    public interface b {
        Bundle a();
    }

    public Bundle a(String str) {
        if (this.c) {
            Bundle bundle = this.b;
            if (bundle == null) {
                return null;
            }
            Bundle bundle2 = bundle.getBundle(str);
            this.b.remove(str);
            if (this.b.isEmpty()) {
                this.b = null;
            }
            return bundle2;
        }
        throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
    }

    public void b(Class<? extends AbstractC0249a> cls) {
        if (this.e) {
            if (this.d == null) {
                this.d = new Recreator.a(this);
            }
            try {
                cls.getDeclaredConstructor(new Class[0]);
                Recreator.a aVar = this.d;
                aVar.a.add(cls.getName());
            } catch (NoSuchMethodException e2) {
                StringBuilder s = o0.b.a.a.a.s("Class");
                s.append(cls.getSimpleName());
                s.append(" must have default constructor in order to be automatically recreated");
                throw new IllegalArgumentException(s.toString(), e2);
            }
        } else {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }
}
