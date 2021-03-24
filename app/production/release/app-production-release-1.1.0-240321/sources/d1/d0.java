package d1;

import a1.e0;
import a1.f;
import a1.h0;
import a1.v;
import a1.y;
import a1.z;
import d1.a;
import d1.g0;
import d1.j0.b;
import d1.j0.c;
import d1.j0.d;
import d1.j0.e;
import d1.j0.f;
import d1.j0.g;
import d1.j0.h;
import d1.j0.i;
import d1.j0.j;
import d1.j0.k;
import d1.j0.l;
import d1.j0.m;
import d1.j0.n;
import d1.j0.o;
import d1.j0.p;
import d1.j0.q;
import d1.j0.r;
import d1.j0.s;
import d1.j0.t;
import d1.j0.u;
import d1.j0.x;
import d1.m;
import d1.w;
import d1.z;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.net.URI;
import java.util.Map;
import javax.annotation.Nullable;

public abstract class d0<T> {
    public static <T> d0<T> b(c0 c0Var, Method method) {
        Type type;
        boolean z;
        int i;
        int i2;
        w<?> wVar;
        int i3;
        w<?> wVar2;
        w<?> vVar;
        String str;
        String str2;
        String str3;
        String str4;
        String value;
        String str5;
        z.a aVar = new z.a(c0Var, method);
        Annotation[] annotationArr = aVar.c;
        int length = annotationArr.length;
        int i4 = 0;
        loop0:
        while (true) {
            String str6 = "HEAD";
            if (i4 < length) {
                Annotation annotation = annotationArr[i4];
                if (annotation instanceof b) {
                    value = ((b) annotation).value();
                    str5 = "DELETE";
                } else if (annotation instanceof f) {
                    value = ((f) annotation).value();
                    str5 = "GET";
                } else if (annotation instanceof g) {
                    str = ((g) annotation).value();
                    aVar.b(str6, str, false);
                    i4++;
                } else {
                    if (annotation instanceof n) {
                        str3 = ((n) annotation).value();
                        str2 = "PATCH";
                    } else if (annotation instanceof o) {
                        str3 = ((o) annotation).value();
                        str2 = "POST";
                    } else if (annotation instanceof p) {
                        str3 = ((p) annotation).value();
                        str2 = "PUT";
                    } else if (annotation instanceof m) {
                        value = ((m) annotation).value();
                        str5 = "OPTIONS";
                    } else {
                        if (annotation instanceof h) {
                            h hVar = (h) annotation;
                            aVar.b(hVar.method(), hVar.path(), hVar.hasBody());
                        } else if (annotation instanceof k) {
                            String[] value2 = ((k) annotation).value();
                            if (value2.length != 0) {
                                v.a aVar2 = new v.a();
                                int length2 = value2.length;
                                for (int i5 = 0; i5 < length2; i5++) {
                                    str4 = value2[i5];
                                    int indexOf = str4.indexOf(58);
                                    if (indexOf != -1 && indexOf != 0 && indexOf != str4.length() - 1) {
                                        String substring = str4.substring(0, indexOf);
                                        String trim = str4.substring(indexOf + 1).trim();
                                        if ("Content-Type".equalsIgnoreCase(substring)) {
                                            try {
                                                aVar.t = y.b(trim);
                                            } catch (IllegalArgumentException e) {
                                                throw g0.k(aVar.b, e, "Malformed content type: %s", trim);
                                            }
                                        } else {
                                            aVar2.a(substring, trim);
                                        }
                                    }
                                }
                                aVar.s = aVar2.d();
                            } else {
                                throw g0.j(aVar.b, "@Headers annotation is empty.", new Object[0]);
                            }
                        } else if (annotation instanceof l) {
                            if (!aVar.p) {
                                aVar.q = true;
                            } else {
                                throw g0.j(aVar.b, "Only one encoding annotation is allowed.", new Object[0]);
                            }
                        } else if (!(annotation instanceof e)) {
                            continue;
                        } else if (!aVar.q) {
                            aVar.p = true;
                        } else {
                            throw g0.j(aVar.b, "Only one encoding annotation is allowed.", new Object[0]);
                        }
                        i4++;
                    }
                    aVar.b(str2, str3, true);
                    i4++;
                }
                str = value;
                str6 = str5;
                aVar.b(str6, str, false);
                i4++;
            } else if (aVar.n != null) {
                if (!aVar.o) {
                    if (aVar.q) {
                        throw g0.j(aVar.b, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    } else if (aVar.p) {
                        throw g0.j(aVar.b, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                }
                int length3 = aVar.d.length;
                aVar.v = new w[length3];
                int i6 = length3 - 1;
                int i7 = 0;
                while (i7 < length3) {
                    w<?>[] wVarArr = aVar.v;
                    Type type2 = aVar.e[i7];
                    Annotation[] annotationArr2 = aVar.d[i7];
                    boolean z2 = i7 == i6;
                    if (annotationArr2 != null) {
                        int length4 = annotationArr2.length;
                        wVar = null;
                        int i8 = 0;
                        while (i8 < length4) {
                            Annotation annotation2 = annotationArr2[i8];
                            w<?> wVar3 = w.m.a;
                            a.d dVar = a.d.a;
                            if (annotation2 instanceof d1.j0.y) {
                                aVar.c(i7, type2);
                                if (aVar.m) {
                                    throw g0.l(aVar.b, i7, "Multiple @Url method annotations found.", new Object[0]);
                                } else if (aVar.i) {
                                    throw g0.l(aVar.b, i7, "@Path parameters may not be used with @Url.", new Object[0]);
                                } else if (aVar.j) {
                                    throw g0.l(aVar.b, i7, "A @Url parameter must not come after a @Query.", new Object[0]);
                                } else if (aVar.k) {
                                    throw g0.l(aVar.b, i7, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                                } else if (aVar.l) {
                                    throw g0.l(aVar.b, i7, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                                } else if (aVar.r == null) {
                                    aVar.m = true;
                                    if (type2 == a1.w.class || type2 == String.class || type2 == URI.class || ((type2 instanceof Class) && "android.net.Uri".equals(((Class) type2).getName()))) {
                                        wVar3 = new w.n(aVar.b, i7);
                                        i3 = length4;
                                    } else {
                                        throw g0.l(aVar.b, i7, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                                    }
                                } else {
                                    throw g0.l(aVar.b, i7, "@Url cannot be used with @%s URL", aVar.n);
                                }
                            } else {
                                i3 = length4;
                                if (annotation2 instanceof s) {
                                    aVar.c(i7, type2);
                                    if (aVar.j) {
                                        throw g0.l(aVar.b, i7, "A @Path parameter must not come after a @Query.", new Object[0]);
                                    } else if (aVar.k) {
                                        throw g0.l(aVar.b, i7, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                                    } else if (aVar.l) {
                                        throw g0.l(aVar.b, i7, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                                    } else if (aVar.m) {
                                        throw g0.l(aVar.b, i7, "@Path parameters may not be used with @Url.", new Object[0]);
                                    } else if (aVar.r != null) {
                                        aVar.i = true;
                                        s sVar = (s) annotation2;
                                        String value3 = sVar.value();
                                        if (!z.a.y.matcher(value3).matches()) {
                                            throw g0.l(aVar.b, i7, "@Path parameter name must match %s. Found: %s", z.a.x.pattern(), value3);
                                        } else if (aVar.u.contains(value3)) {
                                            aVar.a.e(type2, annotationArr2);
                                            wVar3 = new w.i(aVar.b, i7, value3, dVar, sVar.encoded());
                                        } else {
                                            throw g0.l(aVar.b, i7, "URL \"%s\" does not contain \"{%s}\".", aVar.r, value3);
                                        }
                                    } else {
                                        throw g0.l(aVar.b, i7, "@Path can only be used with relative url on @%s", aVar.n);
                                    }
                                } else {
                                    if (annotation2 instanceof t) {
                                        aVar.c(i7, type2);
                                        t tVar = (t) annotation2;
                                        String value4 = tVar.value();
                                        boolean encoded = tVar.encoded();
                                        Class<?> f = g0.f(type2);
                                        aVar.j = true;
                                        if (Iterable.class.isAssignableFrom(f)) {
                                            if (type2 instanceof ParameterizedType) {
                                                aVar.a.e(g0.e(0, (ParameterizedType) type2), annotationArr2);
                                                vVar = new u(new w.j(value4, dVar, encoded));
                                            } else {
                                                throw g0.l(aVar.b, i7, o0.b.a.a.a.K(f, new StringBuilder(), " must include generic type (e.g., ", "<String>)"), new Object[0]);
                                            }
                                        } else if (f.isArray()) {
                                            aVar.a.e(z.a.a(f.getComponentType()), annotationArr2);
                                            vVar = new v(new w.j(value4, dVar, encoded));
                                        } else {
                                            aVar.a.e(type2, annotationArr2);
                                            wVar3 = new w.j<>(value4, dVar, encoded);
                                        }
                                    } else if (annotation2 instanceof d1.j0.v) {
                                        aVar.c(i7, type2);
                                        boolean encoded2 = ((d1.j0.v) annotation2).encoded();
                                        Class<?> f2 = g0.f(type2);
                                        aVar.k = true;
                                        if (Iterable.class.isAssignableFrom(f2)) {
                                            if (type2 instanceof ParameterizedType) {
                                                aVar.a.e(g0.e(0, (ParameterizedType) type2), annotationArr2);
                                                vVar = new u(new w.l(dVar, encoded2));
                                            } else {
                                                throw g0.l(aVar.b, i7, o0.b.a.a.a.K(f2, new StringBuilder(), " must include generic type (e.g., ", "<String>)"), new Object[0]);
                                            }
                                        } else if (f2.isArray()) {
                                            aVar.a.e(z.a.a(f2.getComponentType()), annotationArr2);
                                            vVar = new v(new w.l(dVar, encoded2));
                                        } else {
                                            aVar.a.e(type2, annotationArr2);
                                            wVar3 = new w.l<>(dVar, encoded2);
                                        }
                                    } else if (annotation2 instanceof u) {
                                        aVar.c(i7, type2);
                                        Class<?> f3 = g0.f(type2);
                                        aVar.l = true;
                                        if (Map.class.isAssignableFrom(f3)) {
                                            Type g = g0.g(type2, f3, Map.class);
                                            if (g instanceof ParameterizedType) {
                                                ParameterizedType parameterizedType = (ParameterizedType) g;
                                                Type e2 = g0.e(0, parameterizedType);
                                                if (String.class == e2) {
                                                    aVar.a.e(g0.e(1, parameterizedType), annotationArr2);
                                                    wVar3 = new w.k<>(aVar.b, i7, dVar, ((u) annotation2).encoded());
                                                } else {
                                                    throw g0.l(aVar.b, i7, o0.b.a.a.a.j("@QueryMap keys must be of type String: ", e2), new Object[0]);
                                                }
                                            } else {
                                                throw g0.l(aVar.b, i7, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                            }
                                        } else {
                                            throw g0.l(aVar.b, i7, "@QueryMap parameter type must be Map.", new Object[0]);
                                        }
                                    } else {
                                        if (annotation2 instanceof i) {
                                            aVar.c(i7, type2);
                                            String value5 = ((i) annotation2).value();
                                            Class<?> f4 = g0.f(type2);
                                            if (Iterable.class.isAssignableFrom(f4)) {
                                                if (type2 instanceof ParameterizedType) {
                                                    aVar.a.e(g0.e(0, (ParameterizedType) type2), annotationArr2);
                                                    wVar2 = new u(new w.d(value5, dVar));
                                                } else {
                                                    throw g0.l(aVar.b, i7, o0.b.a.a.a.K(f4, new StringBuilder(), " must include generic type (e.g., ", "<String>)"), new Object[0]);
                                                }
                                            } else if (f4.isArray()) {
                                                aVar.a.e(z.a.a(f4.getComponentType()), annotationArr2);
                                                wVar2 = new v(new w.d(value5, dVar));
                                            } else {
                                                aVar.a.e(type2, annotationArr2);
                                                wVar3 = new w.d<>(value5, dVar);
                                            }
                                        } else if (annotation2 instanceof j) {
                                            if (type2 == v.class) {
                                                wVar3 = new w.f(aVar.b, i7);
                                            } else {
                                                aVar.c(i7, type2);
                                                Class<?> f5 = g0.f(type2);
                                                if (Map.class.isAssignableFrom(f5)) {
                                                    Type g2 = g0.g(type2, f5, Map.class);
                                                    if (g2 instanceof ParameterizedType) {
                                                        ParameterizedType parameterizedType2 = (ParameterizedType) g2;
                                                        Type e3 = g0.e(0, parameterizedType2);
                                                        if (String.class == e3) {
                                                            aVar.a.e(g0.e(1, parameterizedType2), annotationArr2);
                                                            wVar3 = new w.e<>(aVar.b, i7, dVar);
                                                        } else {
                                                            throw g0.l(aVar.b, i7, o0.b.a.a.a.j("@HeaderMap keys must be of type String: ", e3), new Object[0]);
                                                        }
                                                    } else {
                                                        throw g0.l(aVar.b, i7, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                    }
                                                } else {
                                                    throw g0.l(aVar.b, i7, "@HeaderMap parameter type must be Map.", new Object[0]);
                                                }
                                            }
                                        } else if (annotation2 instanceof c) {
                                            aVar.c(i7, type2);
                                            if (aVar.p) {
                                                c cVar = (c) annotation2;
                                                String value6 = cVar.value();
                                                boolean encoded3 = cVar.encoded();
                                                aVar.f = true;
                                                Class<?> f6 = g0.f(type2);
                                                if (Iterable.class.isAssignableFrom(f6)) {
                                                    if (type2 instanceof ParameterizedType) {
                                                        aVar.a.e(g0.e(0, (ParameterizedType) type2), annotationArr2);
                                                        wVar3 = new u(new w.b(value6, dVar, encoded3));
                                                    } else {
                                                        throw g0.l(aVar.b, i7, o0.b.a.a.a.K(f6, new StringBuilder(), " must include generic type (e.g., ", "<String>)"), new Object[0]);
                                                    }
                                                } else if (f6.isArray()) {
                                                    aVar.a.e(z.a.a(f6.getComponentType()), annotationArr2);
                                                    wVar3 = new v(new w.b(value6, dVar, encoded3));
                                                } else {
                                                    aVar.a.e(type2, annotationArr2);
                                                    wVar3 = new w.b(value6, dVar, encoded3);
                                                }
                                            } else {
                                                throw g0.l(aVar.b, i7, "@Field parameters can only be used with form encoding.", new Object[0]);
                                            }
                                        } else if (annotation2 instanceof d) {
                                            aVar.c(i7, type2);
                                            if (aVar.p) {
                                                Class<?> f7 = g0.f(type2);
                                                if (Map.class.isAssignableFrom(f7)) {
                                                    Type g3 = g0.g(type2, f7, Map.class);
                                                    if (g3 instanceof ParameterizedType) {
                                                        ParameterizedType parameterizedType3 = (ParameterizedType) g3;
                                                        Type e4 = g0.e(0, parameterizedType3);
                                                        if (String.class == e4) {
                                                            aVar.a.e(g0.e(1, parameterizedType3), annotationArr2);
                                                            aVar.f = true;
                                                            wVar3 = new w.c<>(aVar.b, i7, dVar, ((d) annotation2).encoded());
                                                        } else {
                                                            throw g0.l(aVar.b, i7, o0.b.a.a.a.j("@FieldMap keys must be of type String: ", e4), new Object[0]);
                                                        }
                                                    } else {
                                                        throw g0.l(aVar.b, i7, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                    }
                                                } else {
                                                    throw g0.l(aVar.b, i7, "@FieldMap parameter type must be Map.", new Object[0]);
                                                }
                                            } else {
                                                throw g0.l(aVar.b, i7, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                                            }
                                        } else if (annotation2 instanceof q) {
                                            aVar.c(i7, type2);
                                            if (aVar.q) {
                                                q qVar = (q) annotation2;
                                                aVar.g = true;
                                                String value7 = qVar.value();
                                                Class<?> f8 = g0.f(type2);
                                                if (!value7.isEmpty()) {
                                                    v c = v.g.c("Content-Disposition", o0.b.a.a.a.i("form-data; name=\"", value7, "\""), "Content-Transfer-Encoding", qVar.encoding());
                                                    if (Iterable.class.isAssignableFrom(f8)) {
                                                        if (type2 instanceof ParameterizedType) {
                                                            Type e5 = g0.e(0, (ParameterizedType) type2);
                                                            if (!z.c.class.isAssignableFrom(g0.f(e5))) {
                                                                wVar3 = new u(new w.g(aVar.b, i7, c, aVar.a.c(e5, annotationArr2, aVar.c)));
                                                            } else {
                                                                throw g0.l(aVar.b, i7, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                            }
                                                        } else {
                                                            throw g0.l(aVar.b, i7, o0.b.a.a.a.K(f8, new StringBuilder(), " must include generic type (e.g., ", "<String>)"), new Object[0]);
                                                        }
                                                    } else if (f8.isArray()) {
                                                        Class<?> a = z.a.a(f8.getComponentType());
                                                        if (!z.c.class.isAssignableFrom(a)) {
                                                            wVar3 = new v(new w.g(aVar.b, i7, c, aVar.a.c(a, annotationArr2, aVar.c)));
                                                        } else {
                                                            throw g0.l(aVar.b, i7, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                        }
                                                    } else if (!z.c.class.isAssignableFrom(f8)) {
                                                        wVar3 = new w.g<>(aVar.b, i7, c, aVar.a.c(type2, annotationArr2, aVar.c));
                                                    } else {
                                                        throw g0.l(aVar.b, i7, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                    }
                                                } else if (Iterable.class.isAssignableFrom(f8)) {
                                                    if (!(type2 instanceof ParameterizedType)) {
                                                        throw g0.l(aVar.b, i7, o0.b.a.a.a.K(f8, new StringBuilder(), " must include generic type (e.g., ", "<String>)"), new Object[0]);
                                                    } else if (z.c.class.isAssignableFrom(g0.f(g0.e(0, (ParameterizedType) type2)))) {
                                                        wVar2 = new u(wVar3);
                                                    } else {
                                                        throw g0.l(aVar.b, i7, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                    }
                                                } else if (f8.isArray()) {
                                                    if (z.c.class.isAssignableFrom(f8.getComponentType())) {
                                                        wVar2 = new v(wVar3);
                                                    } else {
                                                        throw g0.l(aVar.b, i7, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                    }
                                                } else if (!z.c.class.isAssignableFrom(f8)) {
                                                    throw g0.l(aVar.b, i7, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                }
                                            } else {
                                                throw g0.l(aVar.b, i7, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                                            }
                                        } else if (annotation2 instanceof r) {
                                            aVar.c(i7, type2);
                                            if (aVar.q) {
                                                aVar.g = true;
                                                Class<?> f9 = g0.f(type2);
                                                if (Map.class.isAssignableFrom(f9)) {
                                                    Type g4 = g0.g(type2, f9, Map.class);
                                                    if (g4 instanceof ParameterizedType) {
                                                        ParameterizedType parameterizedType4 = (ParameterizedType) g4;
                                                        Type e6 = g0.e(0, parameterizedType4);
                                                        if (String.class == e6) {
                                                            Type e7 = g0.e(1, parameterizedType4);
                                                            if (!z.c.class.isAssignableFrom(g0.f(e7))) {
                                                                wVar3 = new w.h<>(aVar.b, i7, aVar.a.c(e7, annotationArr2, aVar.c), ((r) annotation2).encoding());
                                                            } else {
                                                                throw g0.l(aVar.b, i7, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                                                            }
                                                        } else {
                                                            throw g0.l(aVar.b, i7, o0.b.a.a.a.j("@PartMap keys must be of type String: ", e6), new Object[0]);
                                                        }
                                                    } else {
                                                        throw g0.l(aVar.b, i7, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                    }
                                                } else {
                                                    throw g0.l(aVar.b, i7, "@PartMap parameter type must be Map.", new Object[0]);
                                                }
                                            } else {
                                                throw g0.l(aVar.b, i7, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                                            }
                                        } else if (annotation2 instanceof d1.j0.a) {
                                            aVar.c(i7, type2);
                                            if (aVar.p || aVar.q) {
                                                throw g0.l(aVar.b, i7, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                                            } else if (!aVar.h) {
                                                try {
                                                    j<T, e0> c2 = aVar.a.c(type2, annotationArr2, aVar.c);
                                                    aVar.h = true;
                                                    wVar3 = new w.a<>(aVar.b, i7, c2);
                                                } catch (RuntimeException e8) {
                                                    throw g0.m(aVar.b, e8, i7, "Unable to create @Body converter for %s", type2);
                                                }
                                            } else {
                                                throw g0.l(aVar.b, i7, "Multiple @Body method annotations found.", new Object[0]);
                                            }
                                        } else if (annotation2 instanceof x) {
                                            aVar.c(i7, type2);
                                            Class<?> f10 = g0.f(type2);
                                            for (int i9 = i7 - 1; i9 >= 0; i9--) {
                                                w<?> wVar4 = aVar.v[i9];
                                                if ((wVar4 instanceof w.o) && ((w.o) wVar4).a.equals(f10)) {
                                                    Method method2 = aVar.b;
                                                    StringBuilder s = o0.b.a.a.a.s("@Tag type ");
                                                    s.append(f10.getName());
                                                    s.append(" is duplicate of parameter #");
                                                    s.append(i9 + 1);
                                                    s.append(" and would always overwrite its value.");
                                                    throw g0.l(method2, i7, s.toString(), new Object[0]);
                                                }
                                            }
                                            wVar3 = new w.o<>(f10);
                                        } else {
                                            wVar3 = null;
                                        }
                                        wVar3 = wVar2;
                                    }
                                    wVar3 = vVar;
                                }
                            }
                            if (wVar3 != null) {
                                if (wVar == null) {
                                    wVar = wVar3;
                                } else {
                                    throw g0.l(aVar.b, i7, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                }
                            }
                            i8++;
                            length3 = length3;
                            i6 = i6;
                            length4 = i3;
                        }
                        i2 = length3;
                        i = i6;
                    } else {
                        i2 = length3;
                        i = i6;
                        wVar = null;
                    }
                    if (wVar == null) {
                        if (z2) {
                            try {
                                if (g0.f(type2) == p0.x.c.class) {
                                    aVar.w = true;
                                    wVar = null;
                                }
                            } catch (NoClassDefFoundError unused) {
                            }
                        }
                        throw g0.l(aVar.b, i7, "No Retrofit annotation found.", new Object[0]);
                    }
                    wVarArr[i7] = wVar;
                    i7++;
                    length3 = i2;
                    i6 = i;
                }
                if (aVar.r != null || aVar.m) {
                    boolean z3 = aVar.p;
                    if (!z3 && !aVar.q && !aVar.o && aVar.h) {
                        throw g0.j(aVar.b, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                    } else if (z3 && !aVar.f) {
                        throw g0.j(aVar.b, "Form-encoded method must contain at least one @Field.", new Object[0]);
                    } else if (!aVar.q || aVar.g) {
                        z zVar = new z(aVar);
                        Type genericReturnType = method.getGenericReturnType();
                        if (g0.h(genericReturnType)) {
                            throw g0.j(method, "Method return type must not include a type variable or wildcard: %s", genericReturnType);
                        } else if (genericReturnType != Void.TYPE) {
                            boolean z4 = zVar.k;
                            Annotation[] annotations = method.getAnnotations();
                            if (z4) {
                                Type[] genericParameterTypes = method.getGenericParameterTypes();
                                Type type3 = ((ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]).getActualTypeArguments()[0];
                                if (type3 instanceof WildcardType) {
                                    type3 = ((WildcardType) type3).getLowerBounds()[0];
                                }
                                if (g0.f(type3) != a0.class || !(type3 instanceof ParameterizedType)) {
                                    z = false;
                                } else {
                                    type3 = g0.e(0, (ParameterizedType) type3);
                                    z = true;
                                }
                                type = new g0.b(null, b.class, type3);
                                if (!g0.i(annotations, e0.class)) {
                                    Annotation[] annotationArr3 = new Annotation[(annotations.length + 1)];
                                    annotationArr3[0] = f0.a;
                                    System.arraycopy(annotations, 0, annotationArr3, 1, annotations.length);
                                    annotations = annotationArr3;
                                }
                            } else {
                                type = method.getGenericReturnType();
                                z = false;
                            }
                            try {
                                c<?, ?> a2 = c0Var.a(type, annotations);
                                Type a3 = a2.a();
                                if (a3 == a1.g0.class) {
                                    StringBuilder s2 = o0.b.a.a.a.s("'");
                                    s2.append(g0.f(a3).getName());
                                    s2.append("' is not a valid response body type. Did you mean ResponseBody?");
                                    throw g0.j(method, s2.toString(), new Object[0]);
                                } else if (a3 == a0.class) {
                                    throw g0.j(method, "Response must include generic type (e.g., Response<String>)", new Object[0]);
                                } else if (!zVar.c.equals(str6) || Void.class.equals(a3)) {
                                    try {
                                        j<h0, T> d = c0Var.d(a3, method.getAnnotations());
                                        f.a aVar3 = c0Var.b;
                                        if (!z4) {
                                            return new m.a(zVar, aVar3, d, a2);
                                        }
                                        return z ? new m.c(zVar, aVar3, d, a2) : new m.b(zVar, aVar3, d, a2, false);
                                    } catch (RuntimeException e9) {
                                        throw g0.k(method, e9, "Unable to create converter for %s", a3);
                                    }
                                } else {
                                    throw g0.j(method, "HEAD method must use Void as response type.", new Object[0]);
                                }
                            } catch (RuntimeException e10) {
                                throw g0.k(method, e10, "Unable to create call adapter for %s", type);
                            }
                        } else {
                            throw g0.j(method, "Service methods cannot return void.", new Object[0]);
                        }
                    } else {
                        throw g0.j(aVar.b, "Multipart method must contain at least one @Part.", new Object[0]);
                    }
                } else {
                    throw g0.j(aVar.b, "Missing either @%s URL or @Url parameter.", aVar.n);
                }
            } else {
                throw g0.j(aVar.b, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
        }
        throw g0.j(aVar.b, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str4);
    }

    @Nullable
    public abstract T a(Object[] objArr);
}
