package n0.a.a.a.u0.b.d1.a;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import n0.a.a.a.u0.b.d1.b.b;
import n0.a.a.a.u0.d.b.a;
import n0.a.a.a.u0.d.b.b;
import n0.a.a.a.u0.d.b.l;
import n0.a.a.a.u0.d.b.w.a;
import n0.a.a.a.u0.f.d;
import n0.d0.g;
import n0.z.c.f;
import n0.z.c.i;

public final class e implements l {
    public final Class<?> a;
    public final a b;

    public e(Class cls, a aVar, f fVar) {
        this.a = cls;
        this.b = aVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0070, code lost:
        if (r1.f == null) goto L_0x0090;
     */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0097 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final n0.a.a.a.u0.b.d1.a.e e(java.lang.Class<?> r15) {
        /*
        // Method dump skipped, instructions count: 158
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.b.d1.a.e.e(java.lang.Class):n0.a.a.a.u0.b.d1.a.e");
    }

    @Override // n0.a.a.a.u0.d.b.l
    public a a() {
        return this.b;
    }

    @Override // n0.a.a.a.u0.d.b.l
    public void b(l.c cVar, byte[] bArr) {
        Class<?> cls = this.a;
        if (cls != null) {
            Annotation[] declaredAnnotations = cls.getDeclaredAnnotations();
            for (Annotation annotation : declaredAnnotations) {
                i.b(annotation, "annotation");
                Class H0 = m0.k.a.a.H0(m0.k.a.a.o0(annotation));
                l.a a2 = ((a.c) cVar).a(b.b(H0), new b(annotation));
                if (a2 != null) {
                    c.c(a2, annotation, H0);
                }
            }
            return;
        }
        i.f("klass");
        throw null;
    }

    @Override // n0.a.a.a.u0.d.b.l
    public n0.a.a.a.u0.f.a c() {
        return b.b(this.a);
    }

    @Override // n0.a.a.a.u0.d.b.l
    public void d(l.d dVar, byte[] bArr) {
        String str;
        String str2;
        String str3;
        Class<?> cls = this.a;
        if (cls != null) {
            Method[] declaredMethods = cls.getDeclaredMethods();
            int length = declaredMethods.length;
            int i = 0;
            while (true) {
                str = "parameterType";
                str2 = "sb.toString()";
                str3 = "(";
                if (i >= length) {
                    break;
                }
                Method method = declaredMethods[i];
                i.b(method, "method");
                d n = d.n(method.getName());
                i.b(n, "Name.identifier(method.name)");
                StringBuilder sb = new StringBuilder();
                sb.append(str3);
                Class<?>[] parameterTypes = method.getParameterTypes();
                for (Class<?> cls2 : parameterTypes) {
                    i.b(cls2, str);
                    sb.append(b.c(cls2));
                }
                sb.append(")");
                Class<?> returnType = method.getReturnType();
                i.b(returnType, "method.returnType");
                sb.append(b.c(returnType));
                String sb2 = sb.toString();
                i.b(sb2, str2);
                l.e b2 = ((n0.a.a.a.u0.d.b.b) dVar).b(n, sb2);
                Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
                for (Annotation annotation : declaredAnnotations) {
                    i.b(annotation, "annotation");
                    c.b(b2, annotation);
                }
                Annotation[][] parameterAnnotations = method.getParameterAnnotations();
                i.b(parameterAnnotations, "method.parameterAnnotations");
                int length2 = parameterAnnotations.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    Annotation[] annotationArr = parameterAnnotations[i2];
                    int length3 = annotationArr.length;
                    int i3 = 0;
                    while (i3 < length3) {
                        Annotation annotation2 = annotationArr[i3];
                        Class H0 = m0.k.a.a.H0(m0.k.a.a.o0(annotation2));
                        n0.a.a.a.u0.f.a b3 = b.b(H0);
                        i.b(annotation2, "annotation");
                        l.a c = ((b.a) b2).c(i2, b3, new b(annotation2));
                        if (c != null) {
                            c.c(c, annotation2, H0);
                        }
                        i3++;
                        declaredMethods = declaredMethods;
                    }
                }
                ((b.C0142b) b2).b();
                i++;
            }
            Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
            int length4 = declaredConstructors.length;
            int i4 = 0;
            while (i4 < length4) {
                Constructor<?> constructor = declaredConstructors[i4];
                d t = d.t("<init>");
                i.b(t, "Name.special(\"<init>\")");
                i.b(constructor, "constructor");
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str3);
                Class<?>[] parameterTypes2 = constructor.getParameterTypes();
                for (Class<?> cls3 : parameterTypes2) {
                    i.b(cls3, str);
                    sb3.append(n0.a.a.a.u0.b.d1.b.b.c(cls3));
                }
                sb3.append(")V");
                String sb4 = sb3.toString();
                i.b(sb4, str2);
                l.e b4 = ((n0.a.a.a.u0.d.b.b) dVar).b(t, sb4);
                Annotation[] declaredAnnotations2 = constructor.getDeclaredAnnotations();
                for (Annotation annotation3 : declaredAnnotations2) {
                    i.b(annotation3, "annotation");
                    c.b(b4, annotation3);
                }
                Annotation[][] parameterAnnotations2 = constructor.getParameterAnnotations();
                i.b(parameterAnnotations2, "parameterAnnotations");
                if (!(parameterAnnotations2.length == 0)) {
                    int length5 = constructor.getParameterTypes().length - parameterAnnotations2.length;
                    int length6 = parameterAnnotations2.length;
                    for (int i5 = 0; i5 < length6; i5++) {
                        Annotation[] annotationArr2 = parameterAnnotations2[i5];
                        int length7 = annotationArr2.length;
                        int i6 = 0;
                        while (i6 < length7) {
                            Annotation annotation4 = annotationArr2[i6];
                            Class H02 = m0.k.a.a.H0(m0.k.a.a.o0(annotation4));
                            int i7 = i5 + length5;
                            n0.a.a.a.u0.f.a b5 = n0.a.a.a.u0.b.d1.b.b.b(H02);
                            i.b(annotation4, "annotation");
                            l.a c2 = ((b.a) b4).c(i7, b5, new b(annotation4));
                            if (c2 != null) {
                                c.c(c2, annotation4, H02);
                            }
                            i6++;
                            declaredConstructors = declaredConstructors;
                            str = str;
                            length4 = length4;
                            length5 = length5;
                            str2 = str2;
                            str3 = str3;
                        }
                    }
                }
                ((b.C0142b) b4).b();
                i4++;
                declaredConstructors = declaredConstructors;
                str = str;
                length4 = length4;
                str2 = str2;
                str3 = str3;
            }
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                i.b(field, "field");
                d n2 = d.n(field.getName());
                i.b(n2, "Name.identifier(field.name)");
                Class<?> type = field.getType();
                i.b(type, "field.type");
                l.c a2 = ((n0.a.a.a.u0.d.b.b) dVar).a(n2, n0.a.a.a.u0.b.d1.b.b.c(type), null);
                Annotation[] declaredAnnotations3 = field.getDeclaredAnnotations();
                for (Annotation annotation5 : declaredAnnotations3) {
                    i.b(annotation5, "annotation");
                    c.b(a2, annotation5);
                }
                ((b.C0142b) a2).b();
            }
            return;
        }
        i.f("klass");
        throw null;
    }

    public boolean equals(Object obj) {
        return (obj instanceof e) && i.a(this.a, ((e) obj).a);
    }

    @Override // n0.a.a.a.u0.d.b.l
    public String f() {
        StringBuilder sb = new StringBuilder();
        String name = this.a.getName();
        i.b(name, "klass.name");
        sb.append(g.v(name, '.', '/', false, 4));
        sb.append(".class");
        return sb.toString();
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return e.class.getName() + ": " + this.a;
    }
}
