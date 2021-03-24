package o0.h.a.b.e.e;

import com.karumi.dexter.BuildConfig;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.RandomAccess;

public final class w4 extends b3<String> implements z4, RandomAccess {
    public static final w4 h;
    public final List<Object> g;

    static {
        w4 w4Var = new w4(10);
        h = w4Var;
        w4Var.f = false;
    }

    public w4(int i) {
        this.g = new ArrayList(i);
    }

    public w4(ArrayList<Object> arrayList) {
        this.g = arrayList;
    }

    public static String g(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof g3) {
            g3 g3Var = (g3) obj;
            Objects.requireNonNull(g3Var);
            return g3Var.g() == 0 ? BuildConfig.FLAVOR : g3Var.l(j4.a);
        }
        Charset charset = j4.a;
        return new String((byte[]) obj, j4.a);
    }

    @Override // java.util.List, java.util.AbstractList
    public final /* synthetic */ void add(int i, Object obj) {
        f();
        this.g.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.List, o0.h.a.b.e.e.b3, java.util.AbstractList
    public final boolean addAll(int i, Collection<? extends String> collection) {
        f();
        if (collection instanceof z4) {
            collection = ((z4) collection).d();
        }
        boolean addAll = this.g.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // java.util.AbstractCollection, java.util.List, o0.h.a.b.e.e.b3, java.util.Collection
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // o0.h.a.b.e.e.o4
    public final /* synthetic */ o4 c(int i) {
        if (i >= size()) {
            ArrayList arrayList = new ArrayList(i);
            arrayList.addAll(this.g);
            return new w4(arrayList);
        }
        throw new IllegalArgumentException();
    }

    @Override // o0.h.a.b.e.e.b3
    public final void clear() {
        f();
        this.g.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // o0.h.a.b.e.e.z4
    public final List<?> d() {
        return Collections.unmodifiableList(this.g);
    }

    @Override // o0.h.a.b.e.e.z4
    public final z4 e() {
        return this.f ? new u6(this) : this;
    }

    @Override // java.util.List, java.util.AbstractList
    public final Object get(int i) {
        Object obj = this.g.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof g3) {
            g3 g3Var = (g3) obj;
            Objects.requireNonNull(g3Var);
            String l = g3Var.g() == 0 ? BuildConfig.FLAVOR : g3Var.l(j4.a);
            if (g3Var.t()) {
                this.g.set(i, l);
            }
            return l;
        }
        byte[] bArr = (byte[]) obj;
        Charset charset = j4.a;
        String str = new String(bArr, j4.a);
        boolean z = false;
        if (a7.a.a(0, bArr, 0, bArr.length) == 0) {
            z = true;
        }
        if (z) {
            this.g.set(i, str);
        }
        return str;
    }

    @Override // o0.h.a.b.e.e.z4
    public final Object r(int i) {
        return this.g.get(i);
    }

    @Override // java.util.List, java.util.AbstractList
    public final /* synthetic */ Object remove(int i) {
        f();
        Object remove = this.g.remove(i);
        ((AbstractList) this).modCount++;
        return g(remove);
    }

    @Override // java.util.List, java.util.AbstractList
    public final /* synthetic */ Object set(int i, Object obj) {
        f();
        return g(this.g.set(i, (String) obj));
    }

    public final int size() {
        return this.g.size();
    }

    @Override // o0.h.a.b.e.e.z4
    public final void y(g3 g3Var) {
        f();
        this.g.add(g3Var);
        ((AbstractList) this).modCount++;
    }
}
