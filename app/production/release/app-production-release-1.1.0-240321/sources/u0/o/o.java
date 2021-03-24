package u0.o;

import androidx.lifecycle.LiveData;
import u0.c.a.a.a;

public class o<T> extends LiveData<T> {
    @Override // androidx.lifecycle.LiveData
    public void h(T t) {
        LiveData.a("setValue");
        this.f++;
        this.d = t;
        c(null);
    }

    public void i(T t) {
        boolean z;
        synchronized (this.a) {
            z = this.e == LiveData.j;
            this.e = t;
        }
        if (z) {
            a.d().a.c(this.i);
        }
    }
}
