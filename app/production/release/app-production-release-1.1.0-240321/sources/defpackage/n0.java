package defpackage;

import java.lang.reflect.Constructor;
import o0.k.a.a;
import p0.m;
import p0.q;
import p0.z.b.l;
import p0.z.c.j;

/* renamed from: n0  reason: default package */
/* compiled from: kotlin-style lambda group */
public final class n0 extends j implements l<Throwable, Throwable> {
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n0(int i, Object obj) {
        super(1);
        this.g = i;
        this.h = obj;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public final Throwable i(Throwable th) {
        Object obj;
        Object obj2;
        Throwable th2;
        Throwable th3;
        int i = this.g;
        Object obj3 = null;
        if (i == 0) {
            Throwable th4 = th;
            try {
                Object newInstance = ((Constructor) this.h).newInstance(th4.getMessage(), th4);
                if (newInstance != null) {
                    obj = (Throwable) newInstance;
                    if (!(obj instanceof m.a)) {
                        obj3 = obj;
                    }
                    return (Throwable) obj3;
                }
                throw new q("null cannot be cast to non-null type kotlin.Throwable");
            } catch (Throwable th5) {
                obj = a.V(th5);
            }
        } else if (i == 1) {
            Throwable th6 = th;
            try {
                Object newInstance2 = ((Constructor) this.h).newInstance(th6);
                if (newInstance2 != null) {
                    obj2 = (Throwable) newInstance2;
                    if (!(obj2 instanceof m.a)) {
                        obj3 = obj2;
                    }
                    return (Throwable) obj3;
                }
                throw new q("null cannot be cast to non-null type kotlin.Throwable");
            } catch (Throwable th7) {
                obj2 = a.V(th7);
            }
        } else if (i == 2) {
            Throwable th8 = th;
            try {
                Object newInstance3 = ((Constructor) this.h).newInstance(th8.getMessage());
                if (newInstance3 != null) {
                    Throwable th9 = (Throwable) newInstance3;
                    th9.initCause(th8);
                    th2 = th9;
                    if (!(th2 instanceof m.a)) {
                        obj3 = th2;
                    }
                    return (Throwable) obj3;
                }
                throw new q("null cannot be cast to non-null type kotlin.Throwable");
            } catch (Throwable th10) {
                th2 = a.V(th10);
            }
        } else if (i == 3) {
            Throwable th11 = th;
            try {
                Object newInstance4 = ((Constructor) this.h).newInstance(new Object[0]);
                if (newInstance4 != null) {
                    Throwable th12 = (Throwable) newInstance4;
                    th12.initCause(th11);
                    th3 = th12;
                    if (!(th3 instanceof m.a)) {
                        obj3 = th3;
                    }
                    return (Throwable) obj3;
                }
                throw new q("null cannot be cast to non-null type kotlin.Throwable");
            } catch (Throwable th13) {
                th3 = a.V(th13);
            }
        } else {
            throw null;
        }
    }
}
