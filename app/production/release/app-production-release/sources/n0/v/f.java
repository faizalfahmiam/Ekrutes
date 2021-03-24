package n0.v;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import m0.k.a.a;
import n0.b0.c;
import n0.c0.h;
import n0.l;
import n0.z.c.i;

public class f extends d {
    public static final <T> T A(List<? extends T> list) {
        if (list == null) {
            i.f("$this$lastOrNull");
            throw null;
        } else if (list.isEmpty()) {
            return null;
        } else {
            return (T) list.get(list.size() - 1);
        }
    }

    public static final <T> List<T> B(T... tArr) {
        if (tArr != null) {
            return tArr.length > 0 ? c(tArr) : l.f;
        }
        i.f("elements");
        throw null;
    }

    public static final <T> List<T> C(T t) {
        return t != null ? a.c2(t) : l.f;
    }

    public static final <T> List<T> D(T... tArr) {
        ArrayList arrayList = new ArrayList();
        for (T t : tArr) {
            if (t != null) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    public static final <K, V> Map<K, V> E(l<? extends K, ? extends V>... lVarArr) {
        if (lVarArr.length <= 0) {
            return m.f;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(a.h2(lVarArr.length));
        for (l<? extends K, ? extends V> lVar : lVarArr) {
            linkedHashMap.put(lVar.f, lVar.g);
        }
        return linkedHashMap;
    }

    public static final <T> List<T> F(T... tArr) {
        if (tArr != null) {
            return tArr.length == 0 ? new ArrayList() : new ArrayList(new c(tArr, true));
        }
        i.f("elements");
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends T> */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> List<T> G(List<? extends T> list) {
        int size = list.size();
        return size != 0 ? size != 1 ? list : a.c2(list.get(0)) : l.f;
    }

    public static final <T> List<T> H(Iterable<? extends T> iterable, T t) {
        if (iterable == null) {
            i.f("$this$plus");
            throw null;
        } else if (iterable instanceof Collection) {
            return J((Collection) iterable, t);
        } else {
            ArrayList arrayList = new ArrayList();
            b(arrayList, iterable);
            arrayList.add(t);
            return arrayList;
        }
    }

    public static final <T> List<T> I(Collection<? extends T> collection, Iterable<? extends T> iterable) {
        if (collection == null) {
            i.f("$this$plus");
            throw null;
        } else if (iterable == null) {
            i.f("elements");
            throw null;
        } else if (iterable instanceof Collection) {
            Collection collection2 = (Collection) iterable;
            ArrayList arrayList = new ArrayList(collection2.size() + collection.size());
            arrayList.addAll(collection);
            arrayList.addAll(collection2);
            return arrayList;
        } else {
            ArrayList arrayList2 = new ArrayList(collection);
            b(arrayList2, iterable);
            return arrayList2;
        }
    }

    public static final <T> List<T> J(Collection<? extends T> collection, T t) {
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(t);
        return arrayList;
    }

    public static final <T> Set<T> K(Set<? extends T> set, Iterable<? extends T> iterable) {
        int i;
        Integer num = null;
        if (set == null) {
            i.f("$this$plus");
            throw null;
        } else if (iterable != null) {
            if (iterable instanceof Collection) {
                num = Integer.valueOf(((Collection) iterable).size());
            }
            if (num != null) {
                i = set.size() + num.intValue();
            } else {
                i = set.size() * 2;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet(a.h2(i));
            linkedHashSet.addAll(set);
            b(linkedHashSet, iterable);
            return linkedHashSet;
        } else {
            i.f("elements");
            throw null;
        }
    }

    public static final <T> Set<T> L(Set<? extends T> set, T t) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(a.h2(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(t);
        return linkedHashSet;
    }

    public static final <T> Set<T> M(T... tArr) {
        return tArr.length > 0 ? a.a3(tArr) : n.f;
    }

    public static final <T> T N(Iterable<? extends T> iterable) {
        if (iterable == null) {
            i.f("$this$single");
            throw null;
        } else if (iterable instanceof List) {
            return (T) O((List) iterable);
        } else {
            Iterator<? extends T> it = iterable.iterator();
            if (it.hasNext()) {
                T t = (T) it.next();
                if (!it.hasNext()) {
                    return t;
                }
                throw new IllegalArgumentException("Collection has more than one element.");
            }
            throw new NoSuchElementException("Collection is empty.");
        }
    }

    public static final <T> T O(List<? extends T> list) {
        if (list != null) {
            int size = list.size();
            if (size == 0) {
                throw new NoSuchElementException("List is empty.");
            } else if (size == 1) {
                return (T) list.get(0);
            } else {
                throw new IllegalArgumentException("List has more than one element.");
            }
        } else {
            i.f("$this$single");
            throw null;
        }
    }

    public static final <T> T P(Iterable<? extends T> iterable) {
        if (iterable == null) {
            i.f("$this$singleOrNull");
            throw null;
        } else if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.size() == 1) {
                return (T) list.get(0);
            }
            return null;
        } else {
            Iterator<? extends T> it = iterable.iterator();
            if (!it.hasNext()) {
                return null;
            }
            T t = (T) it.next();
            if (it.hasNext()) {
                return null;
            }
            return t;
        }
    }

    public static final <T> T Q(List<? extends T> list) {
        if (list == null) {
            i.f("$this$singleOrNull");
            throw null;
        } else if (list.size() == 1) {
            return (T) list.get(0);
        } else {
            return null;
        }
    }

    public static final <T> void R(T[] tArr, Comparator<? super T> comparator) {
        if (tArr.length > 1) {
            Arrays.sort(tArr, comparator);
        }
    }

    public static final <T> List<T> S(Iterable<? extends T> iterable, int i) {
        int i2 = 0;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        } else if (i == 0) {
            return l.f;
        } else {
            if (i >= ((Collection) iterable).size()) {
                return V(iterable);
            }
            if (i == 1) {
                return a.c2(n(iterable));
            }
            ArrayList arrayList = new ArrayList(i);
            Iterator<? extends T> it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
                i2++;
                if (i2 == i) {
                    break;
                }
            }
            return G(arrayList);
        }
    }

    public static final void T() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    public static final <T, C extends Collection<? super T>> C U(Iterable<? extends T> iterable, C c) {
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            c.add(it.next());
        }
        return c;
    }

    public static final <T> List<T> V(Iterable<? extends T> iterable) {
        if (iterable == null) {
            i.f("$this$toList");
            throw null;
        } else if (!(iterable instanceof Collection)) {
            return G(Y(iterable));
        } else {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                return l.f;
            }
            if (size != 1) {
                return Z(collection);
            }
            return a.c2(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        }
    }

    public static final <K, V> Map<K, V> W(Iterable<? extends l<? extends K, ? extends V>> iterable) {
        m mVar = m.f;
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return mVar;
        }
        if (size == 1) {
            return a.i2((l) ((List) iterable).get(0));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(a.h2(collection.size()));
        X(iterable, linkedHashMap);
        return linkedHashMap;
    }

    public static final <K, V, M extends Map<? super K, ? super V>> M X(Iterable<? extends l<? extends K, ? extends V>> iterable, M m) {
        Iterator<? extends l<? extends K, ? extends V>> it = iterable.iterator();
        while (it.hasNext()) {
            l lVar = (l) it.next();
            m.put(lVar.f, lVar.g);
        }
        return m;
    }

    public static final <T> List<T> Y(Iterable<? extends T> iterable) {
        if (iterable instanceof Collection) {
            return Z((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        U(iterable, arrayList);
        return arrayList;
    }

    public static final <T> List<T> Z(Collection<? extends T> collection) {
        return new ArrayList(collection);
    }

    public static final int a(List list, int i) {
        int s = s(list);
        if (i >= 0 && s >= i) {
            return s(list) - i;
        }
        StringBuilder t = m0.b.a.a.a.t("Element index ", i, " must be in range [");
        t.append(new c(0, s(list)));
        t.append("].");
        throw new IndexOutOfBoundsException(t.toString());
    }

    public static final <T> Set<T> a0(Iterable<? extends T> iterable) {
        if (iterable == null) {
            i.f("$this$toMutableSet");
            throw null;
        } else if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            U(iterable, linkedHashSet);
            return linkedHashSet;
        }
    }

    public static final <T> boolean b(Collection<? super T> collection, Iterable<? extends T> iterable) {
        if (collection == null) {
            i.f("$this$addAll");
            throw null;
        } else if (iterable == null) {
            i.f("elements");
            throw null;
        } else if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        } else {
            boolean z = false;
            Iterator<? extends T> it = iterable.iterator();
            while (it.hasNext()) {
                if (collection.add((Object) it.next())) {
                    z = true;
                }
            }
            return z;
        }
    }

    public static final <T> Set<T> b0(Iterable<? extends T> iterable) {
        n nVar = n.f;
        if (iterable == null) {
            i.f("$this$toSet");
            throw null;
        } else if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                return nVar;
            }
            if (size != 1) {
                LinkedHashSet linkedHashSet = new LinkedHashSet(a.h2(collection.size()));
                U(iterable, linkedHashSet);
                return linkedHashSet;
            }
            return a.J2(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        } else {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            U(iterable, linkedHashSet2);
            LinkedHashSet linkedHashSet3 = linkedHashSet2;
            int size2 = linkedHashSet3.size();
            if (size2 != 0) {
                return size2 != 1 ? linkedHashSet3 : a.J2(linkedHashSet3.iterator().next());
            }
            return nVar;
        }
    }

    public static final <T> List<T> c(T[] tArr) {
        if (tArr != null) {
            List<T> asList = Arrays.asList(tArr);
            i.b(asList, "ArraysUtilJVM.asList(this)");
            return asList;
        }
        i.f("$this$asList");
        throw null;
    }

    public static final <T> Iterable<o<T>> c0(Iterable<? extends T> iterable) {
        if (iterable != null) {
            return new p(new j(iterable));
        }
        i.f("$this$withIndex");
        throw null;
    }

    public static final <T> h<T> d(Iterable<? extends T> iterable) {
        if (iterable != null) {
            return new i(iterable);
        }
        i.f("$this$asSequence");
        throw null;
    }

    public static final <T, R> List<l<T, R>> d0(Iterable<? extends T> iterable, Iterable<? extends R> iterable2) {
        if (iterable != null) {
            Iterator<? extends T> it = iterable.iterator();
            Iterator<? extends R> it2 = iterable2.iterator();
            ArrayList arrayList = new ArrayList(Math.min(a.A(iterable, 10), a.A(iterable2, 10)));
            while (it.hasNext() && it2.hasNext()) {
                arrayList.add(new l(it.next(), it2.next()));
            }
            return arrayList;
        }
        i.f("$this$zip");
        throw null;
    }

    public static final <T> boolean e(Iterable<? extends T> iterable, T t) {
        int i;
        if (iterable == null) {
            i.f("$this$contains");
            throw null;
        } else if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(t);
        } else {
            if (!(iterable instanceof List)) {
                Iterator<? extends T> it = iterable.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    }
                    Object next = it.next();
                    if (i2 < 0) {
                        T();
                        throw null;
                    } else if (i.a(t, next)) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
            } else {
                i = ((List) iterable).indexOf(t);
            }
            return i >= 0;
        }
    }

    public static final byte[] f(byte[] bArr, byte[] bArr2, int i, int i2, int i3) {
        if (bArr == null) {
            i.f("$this$copyInto");
            throw null;
        } else if (bArr2 != null) {
            System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
            return bArr2;
        } else {
            i.f("destination");
            throw null;
        }
    }

    public static /* synthetic */ byte[] g(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = bArr.length;
        }
        f(bArr, bArr2, i, i2, i3);
        return bArr2;
    }

    public static final byte[] h(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            a.K(i2, bArr.length);
            byte[] copyOfRange = Arrays.copyOfRange(bArr, i, i2);
            i.b(copyOfRange, "java.util.Arrays.copyOfR…this, fromIndex, toIndex)");
            return copyOfRange;
        }
        i.f("$this$copyOfRangeImpl");
        throw null;
    }

    public static final <T> T[] i(T[] tArr, int i, int i2) {
        a.K(i2, tArr.length);
        T[] tArr2 = (T[]) Arrays.copyOfRange(tArr, i, i2);
        i.b(tArr2, "java.util.Arrays.copyOfR…this, fromIndex, toIndex)");
        return tArr2;
    }

    public static final <T> List<T> j(Iterable<? extends T> iterable, int i) {
        ArrayList arrayList;
        if (iterable != null) {
            int i2 = 0;
            if (!(i >= 0)) {
                throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
            } else if (i == 0) {
                return V(iterable);
            } else {
                if (iterable instanceof Collection) {
                    Collection collection = (Collection) iterable;
                    int size = collection.size() - i;
                    if (size <= 0) {
                        return l.f;
                    }
                    if (size == 1) {
                        return a.c2(y(iterable));
                    }
                    arrayList = new ArrayList(size);
                    if (iterable instanceof List) {
                        if (iterable instanceof RandomAccess) {
                            int size2 = collection.size();
                            while (i < size2) {
                                arrayList.add(((List) iterable).get(i));
                                i++;
                            }
                        } else {
                            ListIterator listIterator = ((List) iterable).listIterator(i);
                            while (listIterator.hasNext()) {
                                arrayList.add(listIterator.next());
                            }
                        }
                        return arrayList;
                    }
                } else {
                    arrayList = new ArrayList();
                }
                for (Object obj : iterable) {
                    if (i2 >= i) {
                        arrayList.add(obj);
                    } else {
                        i2++;
                    }
                }
                return G(arrayList);
            }
        } else {
            i.f("$this$drop");
            throw null;
        }
    }

    public static final <T> List<T> k(List<? extends T> list, int i) {
        if (list != null) {
            int i2 = 0;
            if (i >= 0) {
                int size = list.size() - i;
                if (size >= 0) {
                    i2 = size;
                }
                return S(list, i2);
            }
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        i.f("$this$dropLast");
        throw null;
    }

    public static void l(Object[] objArr, Object obj, int i, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = objArr.length;
        }
        if (objArr != null) {
            Arrays.fill(objArr, i, i2, (Object) null);
        } else {
            i.f("$this$fill");
            throw null;
        }
    }

    public static final <T> List<T> m(Iterable<? extends T> iterable, n0.z.b.l<? super T, Boolean> lVar) {
        if (iterable != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<? extends T> it = iterable.iterator();
            while (it.hasNext()) {
                Object obj = (Object) it.next();
                if (lVar.i(obj).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        i.f("$this$filter");
        throw null;
    }

    public static final <T> T n(Iterable<? extends T> iterable) {
        if (iterable instanceof List) {
            return (T) o((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return (T) it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static final <T> T o(List<? extends T> list) {
        if (list == null) {
            i.f("$this$first");
            throw null;
        } else if (!list.isEmpty()) {
            return (T) list.get(0);
        } else {
            throw new NoSuchElementException("List is empty.");
        }
    }

    public static final <T> T p(Iterable<? extends T> iterable) {
        if (iterable == null) {
            i.f("$this$firstOrNull");
            throw null;
        } else if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return (T) list.get(0);
        } else {
            Iterator<? extends T> it = iterable.iterator();
            if (!it.hasNext()) {
                return null;
            }
            return (T) it.next();
        }
    }

    public static final <T> T q(List<? extends T> list) {
        if (list == null) {
            i.f("$this$firstOrNull");
            throw null;
        } else if (list.isEmpty()) {
            return null;
        } else {
            return (T) list.get(0);
        }
    }

    public static final c r(Collection<?> collection) {
        if (collection != null) {
            return new c(0, collection.size() - 1);
        }
        i.f("$this$indices");
        throw null;
    }

    public static final <T> int s(List<? extends T> list) {
        if (list != null) {
            return list.size() - 1;
        }
        i.f("$this$lastIndex");
        throw null;
    }

    public static final <T> T t(List<? extends T> list, int i) {
        if (list == null) {
            i.f("$this$getOrNull");
            throw null;
        } else if (i < 0 || i > s(list)) {
            return null;
        } else {
            return (T) list.get(i);
        }
    }

    public static final <T, A extends Appendable> A u(Iterable<? extends T> iterable, A a, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, n0.z.b.l<? super T, ? extends CharSequence> lVar) {
        if (iterable == null) {
            i.f("$this$joinTo");
            throw null;
        } else if (a == null) {
            i.f("buffer");
            throw null;
        } else if (charSequence == null) {
            i.f("separator");
            throw null;
        } else if (charSequence2 == null) {
            i.f("prefix");
            throw null;
        } else if (charSequence3 == null) {
            i.f("postfix");
            throw null;
        } else if (charSequence4 != null) {
            a.append(charSequence2);
            int i2 = 0;
            for (Object obj : iterable) {
                i2++;
                if (i2 > 1) {
                    a.append(charSequence);
                }
                if (i >= 0 && i2 > i) {
                    break;
                }
                n0.a.a.a.u0.m.o1.c.e(a, obj, lVar);
            }
            if (i >= 0 && i2 > i) {
                a.append(charSequence4);
            }
            a.append(charSequence3);
            return a;
        } else {
            i.f("truncated");
            throw null;
        }
    }

    public static /* synthetic */ Appendable v(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, n0.z.b.l lVar, int i2) {
        u(iterable, appendable, (i2 & 2) != 0 ? ", " : charSequence, (i2 & 4) != 0 ? BuildConfig.FLAVOR : charSequence2, (i2 & 8) != 0 ? BuildConfig.FLAVOR : charSequence3, (i2 & 16) != 0 ? -1 : i, (i2 & 32) != 0 ? "..." : null, (i2 & 64) != 0 ? null : lVar);
        return appendable;
    }

    public static final <T> String w(Iterable<? extends T> iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, n0.z.b.l<? super T, ? extends CharSequence> lVar) {
        if (iterable == null) {
            i.f("$this$joinToString");
            throw null;
        } else if (charSequence == null) {
            i.f("separator");
            throw null;
        } else if (charSequence2 == null) {
            i.f("prefix");
            throw null;
        } else if (charSequence3 == null) {
            i.f("postfix");
            throw null;
        } else if (charSequence4 != null) {
            StringBuilder sb = new StringBuilder();
            u(iterable, sb, charSequence, charSequence2, charSequence3, i, charSequence4, lVar);
            String sb2 = sb.toString();
            i.b(sb2, "joinTo(StringBuilder(), …ed, transform).toString()");
            return sb2;
        } else {
            i.f("truncated");
            throw null;
        }
    }

    public static /* synthetic */ String x(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, n0.z.b.l lVar, int i2) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        return w(iterable, charSequence, (i2 & 2) != 0 ? BuildConfig.FLAVOR : charSequence2, (i2 & 4) != 0 ? BuildConfig.FLAVOR : charSequence3, (i2 & 8) != 0 ? -1 : i, (i2 & 16) != 0 ? "..." : null, (i2 & 32) != 0 ? null : lVar);
    }

    public static final <T> T y(Iterable<? extends T> iterable) {
        T t;
        if (iterable instanceof List) {
            return (T) z((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            do {
                t = (T) it.next();
            } while (it.hasNext());
            return t;
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static final <T> T z(List<? extends T> list) {
        if (list == null) {
            i.f("$this$last");
            throw null;
        } else if (!list.isEmpty()) {
            return (T) list.get(s(list));
        } else {
            throw new NoSuchElementException("List is empty.");
        }
    }
}
