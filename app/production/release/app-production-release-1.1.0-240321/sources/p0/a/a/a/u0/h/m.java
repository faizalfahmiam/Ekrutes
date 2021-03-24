package p0.a.a.a.u0.h;

import java.io.UnsupportedEncodingException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

public class m extends AbstractList<String> implements RandomAccess, n {
    public static final n g = new w(new m());
    public final List<Object> f;

    public m() {
        this.f = new ArrayList();
    }

    public m(n nVar) {
        this.f = new ArrayList(nVar.size());
        addAll(size(), nVar);
    }

    public static String f(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof c) {
            return ((c) obj).B();
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = i.a;
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UTF-8 not supported?", e);
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [int, java.lang.Object] */
    @Override // java.util.List, java.util.AbstractList
    public void add(int i, String str) {
        this.f.add(i, str);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.List, java.util.AbstractList
    public boolean addAll(int i, Collection<? extends String> collection) {
        if (collection instanceof n) {
            collection = ((n) collection).v();
        }
        boolean addAll = this.f.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // java.util.AbstractCollection, java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    public void clear() {
        this.f.clear();
        ((AbstractList) this).modCount++;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0035, code lost:
        if (o0.k.a.a.T1(r0, 0, r0.length) != false) goto L_0x001d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001b, code lost:
        if (r0.n() != false) goto L_0x001d;
     */
    @Override // java.util.List, java.util.AbstractList
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String get(int r5) {
        /*
            r4 = this;
            java.util.List<java.lang.Object> r0 = r4.f
            java.lang.Object r0 = r0.get(r5)
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L_0x000d
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x0038
        L_0x000d:
            boolean r1 = r0 instanceof p0.a.a.a.u0.h.c
            if (r1 == 0) goto L_0x0024
            p0.a.a.a.u0.h.c r0 = (p0.a.a.a.u0.h.c) r0
            java.lang.String r1 = r0.B()
            boolean r0 = r0.n()
            if (r0 == 0) goto L_0x0022
        L_0x001d:
            java.util.List<java.lang.Object> r0 = r4.f
            r0.set(r5, r1)
        L_0x0022:
            r0 = r1
            goto L_0x0038
        L_0x0024:
            byte[] r0 = (byte[]) r0
            byte[] r1 = p0.a.a.a.u0.h.i.a
            java.lang.String r1 = new java.lang.String     // Catch:{ UnsupportedEncodingException -> 0x0039 }
            java.lang.String r2 = "UTF-8"
            r1.<init>(r0, r2)     // Catch:{ UnsupportedEncodingException -> 0x0039 }
            int r2 = r0.length
            r3 = 0
            boolean r0 = o0.k.a.a.T1(r0, r3, r2)
            if (r0 == 0) goto L_0x0022
            goto L_0x001d
        L_0x0038:
            return r0
        L_0x0039:
            r5 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "UTF-8 not supported?"
            r0.<init>(r1, r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.h.m.get(int):java.lang.Object");
    }

    @Override // p0.a.a.a.u0.h.n
    public c o(int i) {
        c cVar;
        Object obj = this.f.get(i);
        if (obj instanceof c) {
            cVar = (c) obj;
        } else if (obj instanceof String) {
            cVar = c.h((String) obj);
        } else {
            byte[] bArr = (byte[]) obj;
            c cVar2 = c.f;
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            cVar = new o(bArr2);
        }
        if (cVar != obj) {
            this.f.set(i, cVar);
        }
        return cVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.List, java.util.AbstractList
    public String remove(int i) {
        Object remove = this.f.remove(i);
        ((AbstractList) this).modCount++;
        return f(remove);
    }

    @Override // p0.a.a.a.u0.h.n
    public n s() {
        return new w(this);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [int, java.lang.Object] */
    @Override // java.util.List, java.util.AbstractList
    public String set(int i, String str) {
        return f(this.f.set(i, str));
    }

    public int size() {
        return this.f.size();
    }

    @Override // p0.a.a.a.u0.h.n
    public List<?> v() {
        return Collections.unmodifiableList(this.f);
    }

    @Override // p0.a.a.a.u0.h.n
    public void w(c cVar) {
        this.f.add(cVar);
        ((AbstractList) this).modCount++;
    }
}
