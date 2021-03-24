package a1.l0.k.h;

import a1.b0;
import a1.l0.k.b;
import a1.l0.k.g;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import javax.net.ssl.SSLSocket;
import p0.z.c.i;

public class d implements h {
    public final Method a;
    public final Method b;
    public final Method c;
    public final Method d;
    public final Class<? super SSLSocket> e;

    public d(Class<? super SSLSocket> cls) {
        if (cls != null) {
            this.e = cls;
            Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
            i.b(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
            this.a = declaredMethod;
            this.b = cls.getMethod("setHostname", String.class);
            this.c = cls.getMethod("getAlpnSelectedProtocol", new Class[0]);
            this.d = cls.getMethod("setAlpnProtocols", byte[].class);
            return;
        }
        i.f("sslSocketClass");
        throw null;
    }

    @Override // a1.l0.k.h.h
    public String a(SSLSocket sSLSocket) {
        if (!b(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.c.invoke(sSLSocket, new Object[0]);
            if (bArr == null) {
                return null;
            }
            Charset charset = StandardCharsets.UTF_8;
            i.b(charset, "StandardCharsets.UTF_8");
            return new String(bArr, charset);
        } catch (NullPointerException e2) {
            if (i.a(e2.getMessage(), "ssl == null")) {
                return null;
            }
            throw e2;
        } catch (IllegalAccessException e3) {
            throw new AssertionError(e3);
        } catch (InvocationTargetException e4) {
            throw new AssertionError(e4);
        }
    }

    @Override // a1.l0.k.h.h
    public boolean b(SSLSocket sSLSocket) {
        return this.e.isInstance(sSLSocket);
    }

    @Override // a1.l0.k.h.h
    public boolean c() {
        b.a aVar = b.h;
        return b.g;
    }

    @Override // a1.l0.k.h.h
    public void d(SSLSocket sSLSocket, String str, List<? extends b0> list) {
        if (b(sSLSocket)) {
            try {
                this.a.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.b.invoke(sSLSocket, str);
                }
                this.d.invoke(sSLSocket, g.c.b(list));
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            } catch (InvocationTargetException e3) {
                throw new AssertionError(e3);
            }
        }
    }
}
