package a1.l0.k;

import a1.b0;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import p0.q;
import p0.z.c.i;

public final class d extends g {
    public final Method d;
    public final Method e;
    public final Method f;
    public final Class<?> g;
    public final Class<?> h;

    public static final class a implements InvocationHandler {
        public boolean a;
        public String b;
        public final List<String> c;

        public a(List<String> list) {
            this.c = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            if (obj == null) {
                i.f("proxy");
                throw null;
            } else if (method != null) {
                if (objArr == null) {
                    objArr = new Object[0];
                }
                String name = method.getName();
                Class<?> returnType = method.getReturnType();
                if (i.a(name, "supports") && i.a(Boolean.TYPE, returnType)) {
                    return Boolean.TRUE;
                }
                if (!i.a(name, "unsupported") || !i.a(Void.TYPE, returnType)) {
                    if (i.a(name, "protocols")) {
                        if (objArr.length == 0) {
                            return this.c;
                        }
                    }
                    if ((i.a(name, "selectProtocol") || i.a(name, "select")) && i.a(String.class, returnType) && objArr.length == 1 && (objArr[0] instanceof List)) {
                        Object obj2 = objArr[0];
                        if (obj2 != null) {
                            List list = (List) obj2;
                            int size = list.size();
                            if (size >= 0) {
                                int i = 0;
                                while (true) {
                                    Object obj3 = list.get(i);
                                    if (obj3 != null) {
                                        String str = (String) obj3;
                                        if (!this.c.contains(str)) {
                                            if (i == size) {
                                                break;
                                            }
                                            i++;
                                        } else {
                                            this.b = str;
                                            return str;
                                        }
                                    } else {
                                        throw new q("null cannot be cast to non-null type kotlin.String");
                                    }
                                }
                            }
                            String str2 = this.c.get(0);
                            this.b = str2;
                            return str2;
                        }
                        throw new q("null cannot be cast to non-null type kotlin.collections.List<*>");
                    } else if ((!i.a(name, "protocolSelected") && !i.a(name, "selected")) || objArr.length != 1) {
                        return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
                    } else {
                        Object obj4 = objArr[0];
                        if (obj4 != null) {
                            this.b = (String) obj4;
                            return null;
                        }
                        throw new q("null cannot be cast to non-null type kotlin.String");
                    }
                } else {
                    this.a = true;
                    return null;
                }
            } else {
                i.f("method");
                throw null;
            }
        }
    }

    public d(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.d = method;
        this.e = method2;
        this.f = method3;
        this.g = cls;
        this.h = cls2;
    }

    @Override // a1.l0.k.g
    public void a(SSLSocket sSLSocket) {
        if (sSLSocket != null) {
            try {
                this.f.invoke(null, sSLSocket);
            } catch (IllegalAccessException e2) {
                throw new AssertionError("failed to remove ALPN", e2);
            } catch (InvocationTargetException e3) {
                throw new AssertionError("failed to remove ALPN", e3);
            }
        } else {
            i.f("sslSocket");
            throw null;
        }
    }

    @Override // a1.l0.k.g
    public void e(SSLSocket sSLSocket, String str, List<? extends b0> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (true) {
                boolean z = true;
                if (!it.hasNext()) {
                    break;
                }
                T next = it.next();
                if (next == b0.HTTP_1_0) {
                    z = false;
                }
                if (z) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(o0.k.a.a.A(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((b0) it2.next()).f);
            }
            try {
                Object newProxyInstance = Proxy.newProxyInstance(g.class.getClassLoader(), new Class[]{this.g, this.h}, new a(arrayList2));
                this.d.invoke(null, sSLSocket, newProxyInstance);
            } catch (InvocationTargetException e2) {
                throw new AssertionError("failed to set ALPN", e2);
            } catch (IllegalAccessException e3) {
                throw new AssertionError("failed to set ALPN", e3);
            }
        } else {
            i.f("protocols");
            throw null;
        }
    }

    @Override // a1.l0.k.g
    public String h(SSLSocket sSLSocket) {
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.e.invoke(null, sSLSocket));
            if (invocationHandler != null) {
                a aVar = (a) invocationHandler;
                boolean z = aVar.a;
                if (!z && aVar.b == null) {
                    g.l(this, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 0, null, 6, null);
                    return null;
                } else if (z) {
                    return null;
                } else {
                    return aVar.b;
                }
            } else {
                throw new q("null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
            }
        } catch (InvocationTargetException e2) {
            throw new AssertionError("failed to get ALPN selected protocol", e2);
        } catch (IllegalAccessException e3) {
            throw new AssertionError("failed to get ALPN selected protocol", e3);
        }
    }
}
