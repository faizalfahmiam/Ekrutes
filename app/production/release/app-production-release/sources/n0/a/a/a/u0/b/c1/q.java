package n0.a.a.a.u0.b.c1;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.f0;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.l0;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.b.v;
import n0.a.a.a.u0.b.y0;
import n0.a.a.a.u0.b.z0;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.j.w.i;
import n0.a.a.a.u0.j.w.j;
import n0.a.a.a.u0.l.b;
import n0.a.a.a.u0.l.g;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.l1.f;
import n0.a.a.a.u0.m.n;
import n0.a.a.a.u0.m.v0;
import n0.z.b.l;

public class q extends j {
    public final v0 m;
    public final i n;
    public final g<Set<d>> o;
    public final h p;

    public class a extends j {
        public final n0.a.a.a.u0.l.d<n0.a.a.a.u0.f.d, Collection<? extends l0>> b;
        public final n0.a.a.a.u0.l.d<n0.a.a.a.u0.f.d, Collection<? extends f0>> c;
        public final g<Collection<k>> d;

        /* renamed from: n0.a.a.a.u0.b.c1.q$a$a  reason: collision with other inner class name */
        public class C0128a implements l<n0.a.a.a.u0.f.d, Collection<? extends l0>> {
            public C0128a(q qVar) {
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // n0.z.b.l
            public Collection<? extends l0> i(n0.a.a.a.u0.f.d dVar) {
                n0.a.a.a.u0.f.d dVar2 = dVar;
                a aVar = a.this;
                Objects.requireNonNull(aVar);
                if (dVar2 != null) {
                    return aVar.i(dVar2, aVar.h().a(dVar2, n0.a.a.a.u0.c.a.d.l));
                }
                a.g(8);
                throw null;
            }
        }

        public class b implements l<n0.a.a.a.u0.f.d, Collection<? extends f0>> {
            public b(q qVar) {
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // n0.z.b.l
            public Collection<? extends f0> i(n0.a.a.a.u0.f.d dVar) {
                n0.a.a.a.u0.f.d dVar2 = dVar;
                a aVar = a.this;
                Objects.requireNonNull(aVar);
                if (dVar2 != null) {
                    return aVar.i(dVar2, aVar.h().d(dVar2, n0.a.a.a.u0.c.a.d.l));
                }
                a.g(4);
                throw null;
            }
        }

        public class c implements n0.z.b.a<Collection<k>> {
            public c(q qVar) {
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // n0.z.b.a
            public Collection<k> invoke() {
                a aVar = a.this;
                Objects.requireNonNull(aVar);
                HashSet hashSet = new HashSet();
                for (n0.a.a.a.u0.f.d dVar : (Set) q.this.o.invoke()) {
                    if (dVar != null) {
                        Collection collection = (Collection) ((b.m) aVar.b).i(dVar);
                        if (collection != null) {
                            hashSet.addAll(collection);
                            Collection collection2 = (Collection) ((b.m) aVar.c).i(dVar);
                            if (collection2 != null) {
                                hashSet.addAll(collection2);
                            } else {
                                a.g(3);
                                throw null;
                            }
                        } else {
                            a.g(7);
                            throw null;
                        }
                    } else {
                        a.g(5);
                        throw null;
                    }
                }
                return hashSet;
            }
        }

        public class d extends n0.a.a.a.u0.j.j {
            public final /* synthetic */ Set a;

            public d(a aVar, Set set) {
                this.a = set;
            }

            public static /* synthetic */ void e(int i) {
                Object[] objArr = new Object[3];
                if (i == 1) {
                    objArr[0] = "fromSuper";
                } else if (i != 2) {
                    objArr[0] = "fakeOverride";
                } else {
                    objArr[0] = "fromCurrent";
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
                if (i == 1 || i == 2) {
                    objArr[2] = "conflict";
                } else {
                    objArr[2] = "addFakeOverride";
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            }

            @Override // n0.a.a.a.u0.j.k
            public void a(n0.a.a.a.u0.b.b bVar) {
                if (bVar != null) {
                    n0.a.a.a.u0.j.l.r(bVar, null);
                    this.a.add(bVar);
                    return;
                }
                e(0);
                throw null;
            }

            @Override // n0.a.a.a.u0.j.j
            public void d(n0.a.a.a.u0.b.b bVar, n0.a.a.a.u0.b.b bVar2) {
            }
        }

        public a(n0.a.a.a.u0.l.j jVar) {
            this.b = jVar.g(new C0128a(q.this));
            this.c = jVar.g(new b(q.this));
            this.d = jVar.a(new c(q.this));
        }

        /* JADX WARNING: Removed duplicated region for block: B:14:0x0022  */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x002d  */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0032  */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x0037  */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x003c  */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x0041  */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x0046  */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x0049  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x004e  */
        /* JADX WARNING: Removed duplicated region for block: B:28:0x005d  */
        /* JADX WARNING: Removed duplicated region for block: B:41:0x008b  */
        /* JADX WARNING: Removed duplicated region for block: B:43:0x0090  */
        /* JADX WARNING: Removed duplicated region for block: B:44:0x0095  */
        /* JADX WARNING: Removed duplicated region for block: B:45:0x009a  */
        /* JADX WARNING: Removed duplicated region for block: B:46:0x009d  */
        /* JADX WARNING: Removed duplicated region for block: B:47:0x00a0  */
        /* JADX WARNING: Removed duplicated region for block: B:48:0x00a5  */
        /* JADX WARNING: Removed duplicated region for block: B:49:0x00a8  */
        /* JADX WARNING: Removed duplicated region for block: B:50:0x00ad  */
        /* JADX WARNING: Removed duplicated region for block: B:57:0x00be  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static /* synthetic */ void g(int r13) {
            /*
            // Method dump skipped, instructions count: 346
            */
            throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.b.c1.q.a.g(int):void");
        }

        @Override // n0.a.a.a.u0.j.w.i, n0.a.a.a.u0.j.w.j
        public Collection<? extends l0> a(n0.a.a.a.u0.f.d dVar, n0.a.a.a.u0.c.a.b bVar) {
            if (dVar == null) {
                g(5);
                throw null;
            } else if (bVar != null) {
                Collection<? extends l0> collection = (Collection) ((b.m) this.b).i(dVar);
                if (collection != null) {
                    return collection;
                }
                g(7);
                throw null;
            } else {
                g(6);
                throw null;
            }
        }

        @Override // n0.a.a.a.u0.j.w.k, n0.a.a.a.u0.j.w.j
        public Collection<k> c(n0.a.a.a.u0.j.w.d dVar, l<? super n0.a.a.a.u0.f.d, Boolean> lVar) {
            if (dVar == null) {
                g(13);
                throw null;
            } else if (lVar != null) {
                Collection<k> collection = (Collection) this.d.invoke();
                if (collection != null) {
                    return collection;
                }
                g(15);
                throw null;
            } else {
                g(14);
                throw null;
            }
        }

        @Override // n0.a.a.a.u0.j.w.i, n0.a.a.a.u0.j.w.j
        public Collection<? extends f0> d(n0.a.a.a.u0.f.d dVar, n0.a.a.a.u0.c.a.b bVar) {
            if (dVar == null) {
                g(1);
                throw null;
            } else if (bVar != null) {
                Collection<? extends f0> collection = (Collection) ((b.m) this.c).i(dVar);
                if (collection != null) {
                    return collection;
                }
                g(3);
                throw null;
            } else {
                g(2);
                throw null;
            }
        }

        @Override // n0.a.a.a.u0.j.w.i, n0.a.a.a.u0.j.w.j
        public Set<n0.a.a.a.u0.f.d> e() {
            Set<n0.a.a.a.u0.f.d> set = (Set) q.this.o.invoke();
            if (set != null) {
                return set;
            }
            g(17);
            throw null;
        }

        @Override // n0.a.a.a.u0.j.w.i, n0.a.a.a.u0.j.w.j
        public Set<n0.a.a.a.u0.f.d> f() {
            Set<n0.a.a.a.u0.f.d> set = (Set) q.this.o.invoke();
            if (set != null) {
                return set;
            }
            g(19);
            throw null;
        }

        public final i h() {
            i y = q.this.l().e().iterator().next().y();
            if (y != null) {
                return y;
            }
            g(9);
            throw null;
        }

        public final <D extends n0.a.a.a.u0.b.b> Collection<? extends D> i(n0.a.a.a.u0.f.d dVar, Collection<? extends D> collection) {
            if (dVar == null) {
                g(10);
                throw null;
            } else if (collection != null) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                n0.a.a.a.u0.j.l.d.h(dVar, collection, Collections.emptySet(), q.this, new d(this, linkedHashSet));
                return linkedHashSet;
            } else {
                g(11);
                throw null;
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public q(n0.a.a.a.u0.l.j jVar, e eVar, d0 d0Var, d dVar, g<Set<d>> gVar, h hVar, m0 m0Var) {
        super(jVar, eVar, dVar, m0Var, false);
        if (jVar == null) {
            g0(6);
            throw null;
        } else if (d0Var == null) {
            g0(8);
            throw null;
        } else if (dVar == null) {
            g0(9);
            throw null;
        } else if (gVar == null) {
            g0(10);
            throw null;
        } else if (hVar == null) {
            g0(11);
            throw null;
        } else if (m0Var != null) {
            this.p = hVar;
            this.m = new n(this, Collections.emptyList(), Collections.singleton(d0Var), jVar);
            this.n = new a(jVar);
            this.o = gVar;
        } else {
            g0(12);
            throw null;
        }
    }

    public static q J0(n0.a.a.a.u0.l.j jVar, e eVar, d dVar, g<Set<d>> gVar, h hVar, m0 m0Var) {
        if (jVar == null) {
            g0(0);
            throw null;
        } else if (eVar == null) {
            g0(1);
            throw null;
        } else if (gVar == null) {
            g0(3);
            throw null;
        } else if (m0Var != null) {
            return new q(jVar, eVar, eVar.p(), dVar, gVar, hVar, m0Var);
        } else {
            g0(5);
            throw null;
        }
    }

    public static /* synthetic */ void g0(int i) {
        String str;
        int i2;
        switch (i) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "enumClass";
                break;
            case 2:
            case 9:
                objArr[0] = "name";
                break;
            case 3:
            case 10:
                objArr[0] = "enumMemberNames";
                break;
            case 4:
            case 11:
                objArr[0] = "annotations";
                break;
            case 5:
            case 12:
                objArr[0] = "source";
                break;
            case 6:
            default:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "containingClass";
                break;
            case 8:
                objArr[0] = "supertype";
                break;
            case 13:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i) {
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getConstructors";
                break;
            case 17:
                objArr[1] = "getTypeConstructor";
                break;
            case 18:
                objArr[1] = "getKind";
                break;
            case 19:
                objArr[1] = "getModality";
                break;
            case 20:
                objArr[1] = "getVisibility";
                break;
            case 21:
                objArr[1] = "getAnnotations";
                break;
            case 22:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 23:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "<init>";
                break;
            case 13:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                break;
            default:
                objArr[2] = "create";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                throw new IllegalStateException(format);
            default:
                throw new IllegalArgumentException(format);
        }
    }

    @Override // n0.a.a.a.u0.b.e
    public e A0() {
        return null;
    }

    @Override // n0.a.a.a.u0.b.u
    public boolean I0() {
        return false;
    }

    @Override // n0.a.a.a.u0.b.e
    public boolean L() {
        return false;
    }

    @Override // n0.a.a.a.u0.b.e
    public boolean S0() {
        return false;
    }

    @Override // n0.a.a.a.u0.b.c1.w
    public i b0(f fVar) {
        if (fVar != null) {
            i iVar = this.n;
            if (iVar != null) {
                return iVar;
            }
            g0(14);
            throw null;
        }
        g0(13);
        throw null;
    }

    @Override // n0.a.a.a.u0.b.e
    public Collection<e> d0() {
        List emptyList = Collections.emptyList();
        if (emptyList != null) {
            return emptyList;
        }
        g0(23);
        throw null;
    }

    @Override // n0.a.a.a.u0.b.o, n0.a.a.a.u0.b.u, n0.a.a.a.u0.b.e
    public z0 h() {
        z0 z0Var = y0.e;
        if (z0Var != null) {
            return z0Var;
        }
        g0(20);
        throw null;
    }

    @Override // n0.a.a.a.u0.b.u
    public boolean j0() {
        return false;
    }

    @Override // n0.a.a.a.u0.b.i
    public boolean k0() {
        return false;
    }

    @Override // n0.a.a.a.u0.b.h
    public v0 l() {
        v0 v0Var = this.m;
        if (v0Var != null) {
            return v0Var;
        }
        g0(17);
        throw null;
    }

    @Override // n0.a.a.a.u0.b.u, n0.a.a.a.u0.b.e
    public v m() {
        return v.FINAL;
    }

    @Override // n0.a.a.a.u0.b.e
    public Collection<n0.a.a.a.u0.b.d> n() {
        List emptyList = Collections.emptyList();
        if (emptyList != null) {
            return emptyList;
        }
        g0(16);
        throw null;
    }

    @Override // n0.a.a.a.u0.b.e
    public n0.a.a.a.u0.b.f o() {
        return n0.a.a.a.u0.b.f.ENUM_ENTRY;
    }

    @Override // n0.a.a.a.u0.b.a1.a
    public h r() {
        h hVar = this.p;
        if (hVar != null) {
            return hVar;
        }
        g0(21);
        throw null;
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("enum entry ");
        s.append(d());
        return s.toString();
    }

    @Override // n0.a.a.a.u0.b.e
    public boolean u() {
        return false;
    }

    @Override // n0.a.a.a.u0.b.e
    public n0.a.a.a.u0.b.d w0() {
        return null;
    }

    @Override // n0.a.a.a.u0.b.e
    public i x0() {
        return i.b.b;
    }

    @Override // n0.a.a.a.u0.b.e, n0.a.a.a.u0.b.i
    public List<r0> z() {
        List<r0> emptyList = Collections.emptyList();
        if (emptyList != null) {
            return emptyList;
        }
        g0(22);
        throw null;
    }
}
