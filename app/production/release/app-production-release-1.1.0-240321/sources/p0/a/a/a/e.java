package p0.a.a.a;

import com.karumi.dexter.BuildConfig;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p0.a.a.a.d;
import p0.a.a.a.u0.b.f0;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.y;
import p0.a.a.a.u0.b.y0;
import p0.a.a.a.u0.d.a.s;
import p0.a.a.a.u0.d.b.g;
import p0.a.a.a.u0.e.a0.a;
import p0.a.a.a.u0.e.a0.b.e;
import p0.a.a.a.u0.e.a0.b.h;
import p0.a.a.a.u0.e.n;
import p0.a.a.a.u0.h.h;
import p0.a.a.a.u0.k.b.g0.f;
import p0.a.a.a.u0.k.b.g0.j;
import p0.z.c.i;

public abstract class e {

    public static final class a extends e {
        public final Field a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(Field field) {
            super(null);
            if (field != null) {
                this.a = field;
                return;
            }
            i.f("field");
            throw null;
        }

        @Override // p0.a.a.a.e
        public String a() {
            StringBuilder sb = new StringBuilder();
            sb.append(s.b(this.a.getName()));
            sb.append("()");
            Class<?> type = this.a.getType();
            i.b(type, "field.type");
            sb.append(p0.a.a.a.u0.b.d1.b.b.c(type));
            return sb.toString();
        }
    }

    public static final class b extends e {
        public final Method a;
        public final Method b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(Method method, Method method2) {
            super(null);
            if (method != null) {
                this.a = method;
                this.b = method2;
                return;
            }
            i.f("getterMethod");
            throw null;
        }

        @Override // p0.a.a.a.e
        public String a() {
            return o0.k.a.a.i(this.a);
        }
    }

    public static final class c extends e {
        public final String a;
        public final f0 b;
        public final n c;
        public final a.d d;
        public final p0.a.a.a.u0.e.z.c e;
        public final p0.a.a.a.u0.e.z.e f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(f0 f0Var, n nVar, a.d dVar, p0.a.a.a.u0.e.z.c cVar, p0.a.a.a.u0.e.z.e eVar) {
            super(null);
            String str;
            String str2;
            StringBuilder sb;
            String str3;
            if (nVar == null) {
                i.f("proto");
                throw null;
            } else if (cVar == null) {
                i.f("nameResolver");
                throw null;
            } else if (eVar != null) {
                this.b = f0Var;
                this.c = nVar;
                this.d = dVar;
                this.e = cVar;
                this.f = eVar;
                if (dVar.h()) {
                    StringBuilder sb2 = new StringBuilder();
                    a.c cVar2 = dVar.j;
                    i.b(cVar2, "signature.getter");
                    sb2.append(cVar.a(cVar2.h));
                    a.c cVar3 = dVar.j;
                    i.b(cVar3, "signature.getter");
                    sb2.append(cVar.a(cVar3.i));
                    str = sb2.toString();
                } else {
                    e.a b2 = h.b.b(nVar, cVar, eVar, true);
                    if (b2 != null) {
                        String str4 = b2.a;
                        String str5 = b2.b;
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(s.b(str4));
                        k c2 = f0Var.c();
                        i.b(c2, "descriptor.containingDeclaration");
                        if (!i.a(f0Var.h(), y0.d) || !(c2 instanceof p0.a.a.a.u0.k.b.g0.d)) {
                            if (i.a(f0Var.h(), y0.a) && (c2 instanceof y)) {
                                f fVar = ((j) f0Var).J;
                                if (fVar instanceof g) {
                                    g gVar = (g) fVar;
                                    if (gVar.c != null) {
                                        sb = o0.b.a.a.a.s("$");
                                        str3 = gVar.e().j();
                                    }
                                }
                            }
                            str2 = BuildConfig.FLAVOR;
                            sb3.append(str2);
                            sb3.append("()");
                            sb3.append(str5);
                            str = sb3.toString();
                        } else {
                            p0.a.a.a.u0.e.c cVar4 = ((p0.a.a.a.u0.k.b.g0.d) c2).z;
                            h.f<p0.a.a.a.u0.e.c, Integer> fVar2 = p0.a.a.a.u0.e.a0.a.i;
                            i.b(fVar2, "JvmProtoBuf.classModuleName");
                            Integer num = (Integer) o0.k.a.a.E0(cVar4, fVar2);
                            String str6 = (num == null || (str6 = cVar.a(num.intValue())) == null) ? "main" : str6;
                            sb = o0.b.a.a.a.s("$");
                            p0.d0.d dVar2 = p0.a.a.a.u0.f.e.a;
                            str3 = p0.a.a.a.u0.f.e.a.b(str6, "_");
                        }
                        sb.append(str3);
                        str2 = sb.toString();
                        sb3.append(str2);
                        sb3.append("()");
                        sb3.append(str5);
                        str = sb3.toString();
                    } else {
                        throw new h0("No field signature for property: " + f0Var);
                    }
                }
                this.a = str;
            } else {
                i.f("typeTable");
                throw null;
            }
        }

        @Override // p0.a.a.a.e
        public String a() {
            return this.a;
        }
    }

    public static final class d extends e {
        public final d.e a;
        public final d.e b;

        public d(d.e eVar, d.e eVar2) {
            super(null);
            this.a = eVar;
            this.b = eVar2;
        }

        @Override // p0.a.a.a.e
        public String a() {
            return this.a.a;
        }
    }

    public e(p0.z.c.f fVar) {
    }

    public abstract String a();
}
