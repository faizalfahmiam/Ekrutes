package m0.h.a.a.i;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.util.Log;
import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import m0.h.a.a.i.b.c;
import m0.h.a.a.i.b.f;
import m0.h.a.a.i.b.i;
import m0.h.a.a.i.b.j;
import m0.h.a.a.i.b.k;
import m0.h.a.a.i.b.o;
import m0.h.a.a.i.b.p;
import m0.h.a.a.j.f;
import m0.h.a.a.j.q.g;
import m0.h.a.a.j.q.m;
import m0.h.b.j.i.d;

public final class e implements m {
    public final m0.h.b.j.a a;
    public final ConnectivityManager b;
    public final URL c = c(a.c);
    public final m0.h.a.a.j.u.a d;
    public final m0.h.a.a.j.u.a e;
    public final int f;

    public static final class a {
        public final URL a;
        public final j b;
        public final String c;

        public a(URL url, j jVar, String str) {
            this.a = url;
            this.b = jVar;
            this.c = str;
        }
    }

    public static final class b {
        public final int a;
        public final URL b;
        public final long c;

        public b(int i, URL url, long j) {
            this.a = i;
            this.b = url;
            this.c = j;
        }
    }

    public e(Context context, m0.h.a.a.j.u.a aVar, m0.h.a.a.j.u.a aVar2) {
        m0.h.b.j.i.e eVar = new m0.h.b.j.i.e();
        ((m0.h.a.a.i.b.b) m0.h.a.a.i.b.b.a).a(eVar);
        eVar.d = true;
        this.a = new d(eVar);
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = aVar2;
        this.e = aVar;
        this.f = 40000;
    }

    public static URL c(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e2) {
            throw new IllegalArgumentException(m0.b.a.a.a.h("Invalid url: ", str), e2);
        }
    }

    @Override // m0.h.a.a.j.q.m
    public f a(f fVar) {
        int i;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        f.a i2 = fVar.i();
        i2.c().put("sdk-version", String.valueOf(Build.VERSION.SDK_INT));
        i2.c().put("model", Build.MODEL);
        i2.c().put("hardware", Build.HARDWARE);
        i2.c().put("device", Build.DEVICE);
        i2.c().put("product", Build.PRODUCT);
        i2.c().put("os-uild", Build.ID);
        i2.c().put("manufacturer", Build.MANUFACTURER);
        i2.c().put("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        i2.c().put("tz-offset", String.valueOf((long) (TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000)));
        if (activeNetworkInfo == null) {
            o.b bVar = o.b.y;
            i = -1;
        } else {
            i = activeNetworkInfo.getType();
        }
        i2.c().put("net-type", String.valueOf(i));
        int i3 = 0;
        if (activeNetworkInfo == null) {
            o.a aVar = o.a.g;
        } else {
            int subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                o.a aVar2 = o.a.A;
                i3 = 100;
            } else if (o.a.B.get(subtype) != null) {
                i3 = subtype;
            }
        }
        i2.c().put("mobile-subtype", String.valueOf(i3));
        return i2.b();
    }

    @Override // m0.h.a.a.j.q.m
    public g b(m0.h.a.a.j.q.f fVar) {
        String str;
        Integer num;
        f.a aVar;
        g.a aVar2 = g.a.TRANSIENT_ERROR;
        HashMap hashMap = new HashMap();
        m0.h.a.a.j.q.a aVar3 = (m0.h.a.a.j.q.a) fVar;
        for (m0.h.a.a.j.f fVar2 : aVar3.a) {
            String g = fVar2.g();
            if (!hashMap.containsKey(g)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(fVar2);
                hashMap.put(g, arrayList);
            } else {
                ((List) hashMap.get(g)).add(fVar2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = hashMap.entrySet().iterator();
        while (true) {
            String str2 = null;
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                m0.h.a.a.j.f fVar3 = (m0.h.a.a.j.f) ((List) entry.getValue()).get(0);
                p pVar = p.f;
                Long valueOf = Long.valueOf(this.e.a());
                Long valueOf2 = Long.valueOf(this.d.a());
                m0.h.a.a.i.b.e eVar = new m0.h.a.a.i.b.e(k.a.g, new c(Integer.valueOf(fVar3.f("sdk-version")), fVar3.a("model"), fVar3.a("hardware"), fVar3.a("device"), fVar3.a("product"), fVar3.a("os-uild"), fVar3.a("manufacturer"), fVar3.a("fingerprint")));
                try {
                    str = null;
                    num = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                } catch (NumberFormatException unused) {
                    num = null;
                    str = (String) entry.getKey();
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = ((List) entry.getValue()).iterator();
                while (it2.hasNext()) {
                    m0.h.a.a.j.f fVar4 = (m0.h.a.a.j.f) it2.next();
                    m0.h.a.a.j.e d2 = fVar4.d();
                    m0.h.a.a.b bVar = d2.a;
                    if (bVar.equals(new m0.h.a.a.b("proto"))) {
                        byte[] bArr = d2.b;
                        aVar = new f.a();
                        aVar.d = bArr;
                    } else if (bVar.equals(new m0.h.a.a.b("json"))) {
                        String str3 = new String(d2.b, Charset.forName("UTF-8"));
                        aVar = new f.a();
                        aVar.e = str3;
                    } else {
                        Log.w(m0.g.a.a.c.w("CctTransportBackend"), String.format("Received event of unsupported encoding %s. Skipping...", bVar));
                        it2 = it2;
                        it = it;
                    }
                    aVar.a = Long.valueOf(fVar4.e());
                    aVar.c = Long.valueOf(fVar4.h());
                    String str4 = fVar4.b().get("tz-offset");
                    aVar.f = Long.valueOf(str4 == null ? 0 : Long.valueOf(str4).longValue());
                    aVar.g = new i(o.b.z.get(fVar4.f("net-type")), o.a.B.get(fVar4.f("mobile-subtype")));
                    if (fVar4.c() != null) {
                        aVar.b = fVar4.c();
                    }
                    String str5 = aVar.a == null ? " eventTimeMs" : BuildConfig.FLAVOR;
                    if (aVar.c == null) {
                        str5 = m0.b.a.a.a.h(str5, " eventUptimeMs");
                    }
                    if (aVar.f == null) {
                        str5 = m0.b.a.a.a.h(str5, " timezoneOffsetSeconds");
                    }
                    if (str5.isEmpty()) {
                        arrayList3.add(new m0.h.a.a.i.b.f(aVar.a.longValue(), aVar.b, aVar.c.longValue(), aVar.d, aVar.e, aVar.f.longValue(), aVar.g));
                        it2 = it2;
                        it = it;
                    } else {
                        throw new IllegalStateException(m0.b.a.a.a.h("Missing required properties:", str5));
                    }
                }
                String str6 = valueOf == null ? " requestTimeMs" : BuildConfig.FLAVOR;
                if (valueOf2 == null) {
                    str6 = m0.b.a.a.a.h(str6, " requestUptimeMs");
                }
                if (str6.isEmpty()) {
                    arrayList2.add(new m0.h.a.a.i.b.g(valueOf.longValue(), valueOf2.longValue(), eVar, num, str, arrayList3, pVar));
                    it = it;
                } else {
                    throw new IllegalStateException(m0.b.a.a.a.h("Missing required properties:", str6));
                }
            } else {
                m0.h.a.a.i.b.d dVar = new m0.h.a.a.i.b.d(arrayList2);
                URL url = this.c;
                if (aVar3.b != null) {
                    try {
                        a a2 = a.a(((m0.h.a.a.j.q.a) fVar).b);
                        String str7 = a2.b;
                        if (str7 != null) {
                            str2 = str7;
                        }
                        String str8 = a2.a;
                        if (str8 != null) {
                            url = c(str8);
                        }
                    } catch (IllegalArgumentException unused2) {
                        return g.a();
                    }
                }
                try {
                    b bVar2 = (b) m0.g.a.a.c.D(5, new a(url, dVar, str2), new c(this), d.a);
                    int i = bVar2.a;
                    if (i == 200) {
                        return new m0.h.a.a.j.q.b(g.a.OK, bVar2.c);
                    }
                    if (i < 500) {
                        if (i != 404) {
                            return g.a();
                        }
                    }
                    return new m0.h.a.a.j.q.b(aVar2, -1);
                } catch (IOException e2) {
                    m0.g.a.a.c.s("CctTransportBackend", "Could not make request to the backend", e2);
                    return new m0.h.a.a.j.q.b(aVar2, -1);
                }
            }
        }
    }
}
