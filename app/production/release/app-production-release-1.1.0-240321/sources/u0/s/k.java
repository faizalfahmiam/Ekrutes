package u0.s;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import java.util.Iterator;
import java.util.NoSuchElementException;
import u0.e.i;
import u0.s.j;

public class k extends j implements Iterable<j> {
    public final i<j> n = new i<>(10);
    public int o;
    public String p;

    public class a implements Iterator<j> {
        public int f = -1;
        public boolean g = false;

        public a() {
        }

        public boolean hasNext() {
            return this.f + 1 < k.this.n.o();
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.Iterator
        public j next() {
            if (hasNext()) {
                this.g = true;
                i<j> iVar = k.this.n;
                int i = this.f + 1;
                this.f = i;
                return iVar.p(i);
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            if (this.g) {
                k.this.n.p(this.f).g = null;
                i<j> iVar = k.this.n;
                int i = this.f;
                Object[] objArr = iVar.h;
                Object obj = objArr[i];
                Object obj2 = i.j;
                if (obj != obj2) {
                    objArr[i] = obj2;
                    iVar.f = true;
                }
                this.f = i - 1;
                this.g = false;
                return;
            }
            throw new IllegalStateException("You must call next() before you can remove an element");
        }
    }

    public k(q<? extends k> qVar) {
        super(qVar);
    }

    @Override // java.lang.Iterable
    public final Iterator<j> iterator() {
        return new a();
    }

    @Override // u0.s.j
    public j.a j(i iVar) {
        j.a j = super.j(iVar);
        a aVar = new a();
        while (aVar.hasNext()) {
            j.a j2 = ((j) aVar.next()).j(iVar);
            if (j2 != null && (j == null || j2.compareTo(j) > 0)) {
                j = j2;
            }
        }
        return j;
    }

    @Override // u0.s.j
    public void l(Context context, AttributeSet attributeSet) {
        super.l(context, attributeSet);
        TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, u0.s.t.a.d);
        int resourceId = obtainAttributes.getResourceId(0, 0);
        this.o = resourceId;
        this.p = null;
        this.p = j.i(context, resourceId);
        obtainAttributes.recycle();
    }

    public final void n(j jVar) {
        int i = jVar.h;
        if (i != 0) {
            j e = this.n.e(i);
            if (e != jVar) {
                if (jVar.g == null) {
                    if (e != null) {
                        e.g = null;
                    }
                    jVar.g = this;
                    this.n.m(jVar.h, jVar);
                    return;
                }
                throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
            }
            return;
        }
        throw new IllegalArgumentException("Destinations must have an id. Call setId() or include an android:id in your navigation XML.");
    }

    public final j p(int i) {
        return t(i, true);
    }

    public final j t(int i, boolean z) {
        k kVar;
        j j = this.n.j(i, null);
        if (j != null) {
            return j;
        }
        if (!z || (kVar = this.g) == null) {
            return null;
        }
        return kVar.p(i);
    }

    @Override // u0.s.j
    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" startDestination=");
        j p2 = p(this.o);
        if (p2 == null) {
            str = this.p;
            if (str == null) {
                sb.append("0x");
                str = Integer.toHexString(this.o);
            }
        } else {
            sb.append("{");
            sb.append(p2.toString());
            str = "}";
        }
        sb.append(str);
        return sb.toString();
    }
}
