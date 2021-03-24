package o0.h.a.a.i.b;

public final class b implements o0.h.b.j.h.a {
    public static final o0.h.b.j.h.a a = new b();

    public static final class a implements o0.h.b.j.d<a> {
        public static final a a = new a();

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // o0.h.b.j.b
        public void a(Object obj, o0.h.b.j.e eVar) {
            a aVar = (a) obj;
            o0.h.b.j.e eVar2 = eVar;
            eVar2.f("sdkVersion", aVar.h());
            eVar2.f("model", aVar.e());
            eVar2.f("hardware", aVar.c());
            eVar2.f("device", aVar.a());
            eVar2.f("product", aVar.g());
            eVar2.f("osBuild", aVar.f());
            eVar2.f("manufacturer", aVar.d());
            eVar2.f("fingerprint", aVar.b());
        }
    }

    /* renamed from: o0.h.a.a.i.b.b$b  reason: collision with other inner class name */
    public static final class C0066b implements o0.h.b.j.d<j> {
        public static final C0066b a = new C0066b();

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // o0.h.b.j.b
        public void a(Object obj, o0.h.b.j.e eVar) {
            eVar.f("logRequest", ((j) obj).a());
        }
    }

    public static final class c implements o0.h.b.j.d<k> {
        public static final c a = new c();

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // o0.h.b.j.b
        public void a(Object obj, o0.h.b.j.e eVar) {
            k kVar = (k) obj;
            o0.h.b.j.e eVar2 = eVar;
            eVar2.f("clientType", kVar.b());
            eVar2.f("androidClientInfo", kVar.a());
        }
    }

    public static final class d implements o0.h.b.j.d<l> {
        public static final d a = new d();

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // o0.h.b.j.b
        public void a(Object obj, o0.h.b.j.e eVar) {
            l lVar = (l) obj;
            o0.h.b.j.e eVar2 = eVar;
            eVar2.b("eventTimeMs", lVar.b());
            eVar2.f("eventCode", lVar.a());
            eVar2.b("eventUptimeMs", lVar.c());
            eVar2.f("sourceExtension", lVar.e());
            eVar2.f("sourceExtensionJsonProto3", lVar.f());
            eVar2.b("timezoneOffsetSeconds", lVar.g());
            eVar2.f("networkConnectionInfo", lVar.d());
        }
    }

    public static final class e implements o0.h.b.j.d<m> {
        public static final e a = new e();

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // o0.h.b.j.b
        public void a(Object obj, o0.h.b.j.e eVar) {
            m mVar = (m) obj;
            o0.h.b.j.e eVar2 = eVar;
            eVar2.b("requestTimeMs", mVar.f());
            eVar2.b("requestUptimeMs", mVar.g());
            eVar2.f("clientInfo", mVar.a());
            eVar2.f("logSource", mVar.c());
            eVar2.f("logSourceName", mVar.d());
            eVar2.f("logEvent", mVar.b());
            eVar2.f("qosTier", mVar.e());
        }
    }

    public static final class f implements o0.h.b.j.d<o> {
        public static final f a = new f();

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // o0.h.b.j.b
        public void a(Object obj, o0.h.b.j.e eVar) {
            o oVar = (o) obj;
            o0.h.b.j.e eVar2 = eVar;
            eVar2.f("networkType", oVar.b());
            eVar2.f("mobileSubtype", oVar.a());
        }
    }

    public void a(o0.h.b.j.h.b<?> bVar) {
        C0066b bVar2 = C0066b.a;
        o0.h.b.j.i.e eVar = (o0.h.b.j.i.e) bVar;
        eVar.a.put(j.class, bVar2);
        eVar.b.remove(j.class);
        eVar.a.put(d.class, bVar2);
        eVar.b.remove(d.class);
        e eVar2 = e.a;
        eVar.a.put(m.class, eVar2);
        eVar.b.remove(m.class);
        eVar.a.put(g.class, eVar2);
        eVar.b.remove(g.class);
        c cVar = c.a;
        eVar.a.put(k.class, cVar);
        eVar.b.remove(k.class);
        eVar.a.put(e.class, cVar);
        eVar.b.remove(e.class);
        a aVar = a.a;
        eVar.a.put(a.class, aVar);
        eVar.b.remove(a.class);
        eVar.a.put(c.class, aVar);
        eVar.b.remove(c.class);
        d dVar = d.a;
        eVar.a.put(l.class, dVar);
        eVar.b.remove(l.class);
        eVar.a.put(f.class, dVar);
        eVar.b.remove(f.class);
        f fVar = f.a;
        eVar.a.put(o.class, fVar);
        eVar.b.remove(o.class);
        eVar.a.put(i.class, fVar);
        eVar.b.remove(i.class);
    }
}
