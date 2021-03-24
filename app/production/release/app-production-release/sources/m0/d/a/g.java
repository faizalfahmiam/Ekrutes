package m0.d.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import m0.d.a.l.u.k;
import m0.d.a.l.u.l;
import m0.d.a.m.n;
import m0.d.a.p.b;
import m0.d.a.p.c;
import m0.d.a.p.d;
import m0.d.a.p.e;
import m0.d.a.p.h.h;

public class g<TranscodeType> extends m0.d.a.p.a<g<TranscodeType>> implements Cloneable {
    public final Context F;
    public final h G;
    public final Class<TranscodeType> H;
    public final d I;
    public i<?, ? super TranscodeType> J;
    public Object K;
    public List<d<TranscodeType>> L;
    public boolean M = true;
    public boolean N;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        /* JADX WARNING: Can't wrap try/catch for region: R(25:0|(2:1|2)|3|5|6|7|8|9|10|11|13|14|15|16|17|18|19|20|21|22|23|24|25|26|(3:27|28|30)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(28:0|1|2|3|5|6|7|8|9|10|11|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|30) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x002b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0035 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x003f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x005f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x006a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0011 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0015 */
        static {
            /*
            // Method dump skipped, instructions count: 119
            */
            throw new UnsupportedOperationException("Method not decompiled: m0.d.a.g.a.<clinit>():void");
        }
    }

    static {
        e eVar = (e) ((e) ((e) new e().e(k.b)).p(e.LOW)).t(true);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v4, resolved type: java.util.List<m0.d.a.p.d<TranscodeType>> */
    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"CheckResult"})
    public g(b bVar, h hVar, Class<TranscodeType> cls, Context context) {
        e eVar;
        this.G = hVar;
        this.H = cls;
        this.F = context;
        d dVar = hVar.f.h;
        i<?, ?> iVar = dVar.f.get(cls);
        if (iVar == null) {
            for (Map.Entry<Class<?>, i<?, ?>> entry : dVar.f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    iVar = (i<?, ? super TranscodeType>) entry.getValue();
                }
            }
        }
        this.J = (i<?, ? super TranscodeType>) (iVar == null ? (i<?, ? super TranscodeType>) d.k : iVar);
        this.I = bVar.h;
        for (d<Object> dVar2 : hVar.o) {
            if (dVar2 != null) {
                if (this.L == null) {
                    this.L = new ArrayList();
                }
                this.L.add(dVar2);
            }
        }
        synchronized (hVar) {
            eVar = hVar.p;
        }
        b(eVar);
    }

    public final <Y extends h<TranscodeType>> Y A(Y y, d<TranscodeType> dVar, m0.d.a.p.a<?> aVar, Executor executor) {
        Objects.requireNonNull(y, "Argument must not be null");
        if (this.N) {
            b z = z(new Object(), y, dVar, null, this.J, aVar.i, aVar.p, aVar.o, aVar, executor);
            b f = y.f();
            m0.d.a.p.g gVar = (m0.d.a.p.g) z;
            if (gVar.j(f)) {
                if (!(!aVar.n && f.d())) {
                    Objects.requireNonNull(f, "Argument must not be null");
                    if (!f.isRunning()) {
                        f.c();
                    }
                    return y;
                }
            }
            this.G.m(y);
            y.j(z);
            h hVar = this.G;
            synchronized (hVar) {
                hVar.k.f.add(y);
                n nVar = hVar.i;
                nVar.a.add(z);
                if (!nVar.c) {
                    gVar.c();
                } else {
                    gVar.clear();
                    if (Log.isLoggable("RequestTracker", 2)) {
                        Log.v("RequestTracker", "Paused, delaying request");
                    }
                    nVar.b.add(z);
                }
            }
            return y;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0085  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public m0.d.a.p.h.i<android.widget.ImageView, TranscodeType> B(android.widget.ImageView r5) {
        /*
        // Method dump skipped, instructions count: 198
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.d.a.g.B(android.widget.ImageView):m0.d.a.p.h.i");
    }

    public final b C(Object obj, h<TranscodeType> hVar, d<TranscodeType> dVar, m0.d.a.p.a<?> aVar, c cVar, i<?, ? super TranscodeType> iVar, e eVar, int i, int i2, Executor executor) {
        Context context = this.F;
        d dVar2 = this.I;
        Object obj2 = this.K;
        Class<TranscodeType> cls = this.H;
        List<d<TranscodeType>> list = this.L;
        l lVar = dVar2.g;
        Objects.requireNonNull(iVar);
        return new m0.d.a.p.g(context, dVar2, obj, obj2, cls, aVar, i, i2, eVar, hVar, dVar, list, cVar, lVar, m0.d.a.p.i.a.b, executor);
    }

    @Override // m0.d.a.p.a
    public m0.d.a.p.a c() {
        g gVar = (g) super.clone();
        gVar.J = gVar.J.b();
        return gVar;
    }

    @Override // m0.d.a.p.a, java.lang.Object
    public Object clone() {
        g gVar = (g) super.clone();
        gVar.J = gVar.J.b();
        return gVar;
    }

    /* renamed from: y */
    public g<TranscodeType> b(m0.d.a.p.a<?> aVar) {
        Objects.requireNonNull(aVar, "Argument must not be null");
        return (g) super.b(aVar);
    }

    public final b z(Object obj, h<TranscodeType> hVar, d<TranscodeType> dVar, c cVar, i<?, ? super TranscodeType> iVar, e eVar, int i, int i2, m0.d.a.p.a<?> aVar, Executor executor) {
        return C(obj, hVar, dVar, aVar, null, iVar, eVar, i, i2, executor);
    }
}
