package p0.x;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import java.util.Objects;
import p0.q;
import p0.x.e;
import p0.z.b.p;
import p0.z.c.i;
import p0.z.c.j;

public final class b implements e, Serializable {
    public final e f;
    public final e.a g;

    public static final class a extends j implements p<String, e.a, String> {
        public static final a g = new a();

        public a() {
            super(2);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // p0.z.b.p
        public String h(String str, e.a aVar) {
            String str2 = str;
            e.a aVar2 = aVar;
            if (str2 == null) {
                i.f("acc");
                throw null;
            } else if (aVar2 != null) {
                if (str2.length() == 0) {
                    return aVar2.toString();
                }
                return str2 + ", " + aVar2;
            } else {
                i.f("element");
                throw null;
            }
        }
    }

    public b(e eVar, e.a aVar) {
        if (eVar == null) {
            i.f("left");
            throw null;
        } else if (aVar != null) {
            this.f = eVar;
            this.g = aVar;
        } else {
            i.f("element");
            throw null;
        }
    }

    public final int b() {
        int i = 2;
        b bVar = this;
        while (true) {
            e eVar = bVar.f;
            if (!(eVar instanceof b)) {
                eVar = null;
            }
            bVar = (b) eVar;
            if (bVar == null) {
                return i;
            }
            i++;
        }
    }

    public boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (bVar.b() != b()) {
                return false;
            }
            Objects.requireNonNull(bVar);
            b bVar2 = this;
            while (true) {
                e.a aVar = bVar2.g;
                if (!i.a(bVar.get(aVar.getKey()), aVar)) {
                    z = false;
                    break;
                }
                e eVar = bVar2.f;
                if (eVar instanceof b) {
                    bVar2 = (b) eVar;
                } else if (eVar != null) {
                    e.a aVar2 = (e.a) eVar;
                    z = i.a(bVar.get(aVar2.getKey()), aVar2);
                } else {
                    throw new q("null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                }
            }
            if (z) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // p0.x.e
    public <R> R fold(R r, p<? super R, ? super e.a, ? extends R> pVar) {
        return (R) pVar.h((Object) this.f.fold(r, pVar), this.g);
    }

    @Override // p0.x.e
    public <E extends e.a> E get(e.b<E> bVar) {
        if (bVar != null) {
            b bVar2 = this;
            while (true) {
                E e = (E) bVar2.g.get(bVar);
                if (e != null) {
                    return e;
                }
                e eVar = bVar2.f;
                if (!(eVar instanceof b)) {
                    return (E) eVar.get(bVar);
                }
                bVar2 = (b) eVar;
            }
        } else {
            i.f("key");
            throw null;
        }
    }

    public int hashCode() {
        return this.g.hashCode() + this.f.hashCode();
    }

    @Override // p0.x.e
    public e minusKey(e.b<?> bVar) {
        if (bVar == null) {
            i.f("key");
            throw null;
        } else if (this.g.get(bVar) != null) {
            return this.f;
        } else {
            e minusKey = this.f.minusKey(bVar);
            if (minusKey == this.f) {
                return this;
            }
            return minusKey == g.f ? this.g : new b(minusKey, this.g);
        }
    }

    public String toString() {
        return o0.b.a.a.a.l(o0.b.a.a.a.s("["), (String) fold(BuildConfig.FLAVOR, a.g), "]");
    }
}
