package m0.h.b.h.e.q;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import m0.h.b.h.e.k.n0;
import m0.h.b.h.e.k.t;

public class b {
    public static final short[] h = {10, 20, 30, 60, 120, 300};
    public final m0.h.b.h.e.q.d.b a;
    public final String b;
    public final String c;
    public final n0 d;
    public final a e;
    public final a f;
    public Thread g;

    public interface a {
    }

    /* renamed from: m0.h.b.h.e.q.b$b  reason: collision with other inner class name */
    public interface AbstractC0086b {
    }

    public interface c {
    }

    public class d extends m0.h.b.h.e.k.d {
        public final List<m0.h.b.h.e.q.c.c> f;
        public final boolean g;
        public final float h;

        public d(List<m0.h.b.h.e.q.c.c> list, boolean z, float f2) {
            this.f = list;
            this.g = z;
            this.h = f2;
        }

        @Override // m0.h.b.h.e.k.d
        public void a() {
            try {
                b(this.f, this.g);
            } catch (Exception e) {
                if (m0.h.b.h.e.b.a.a(6)) {
                    Log.e("FirebaseCrashlytics", "An unexpected error occurred while attempting to upload crash reports.", e);
                }
            }
            b.this.g = null;
        }

        public final void b(List<m0.h.b.h.e.q.c.c> list, boolean z) {
            m0.h.b.h.e.b bVar = m0.h.b.h.e.b.a;
            StringBuilder s = m0.b.a.a.a.s("Starting report processing in ");
            s.append(this.h);
            s.append(" second(s)...");
            bVar.b(s.toString());
            float f2 = this.h;
            if (f2 > 0.0f) {
                try {
                    Thread.sleep((long) (f2 * 1000.0f));
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            if (!t.this.o()) {
                int i2 = 0;
                while (list.size() > 0 && !t.this.o()) {
                    StringBuilder s2 = m0.b.a.a.a.s("Attempting to send ");
                    s2.append(list.size());
                    s2.append(" report(s)");
                    bVar.b(s2.toString());
                    ArrayList arrayList = new ArrayList();
                    for (m0.h.b.h.e.q.c.c cVar : list) {
                        if (!b.this.a(cVar, z)) {
                            arrayList.add(cVar);
                        }
                    }
                    if (arrayList.size() > 0) {
                        short[] sArr = b.h;
                        long j = (long) sArr[Math.min(i2, sArr.length - 1)];
                        bVar.b("Report submission: scheduling delayed retry in " + j + " seconds");
                        Thread.sleep(j * 1000);
                        i2++;
                    }
                    list = arrayList;
                }
            }
        }
    }

    public b(String str, String str2, n0 n0Var, a aVar, m0.h.b.h.e.q.d.b bVar, a aVar2) {
        this.a = bVar;
        this.b = str;
        this.c = str2;
        this.d = n0Var;
        this.e = aVar;
        this.f = aVar2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x005c A[Catch:{ Exception -> 0x0065 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean a(m0.h.b.h.e.q.c.c r6, boolean r7) {
        /*
        // Method dump skipped, instructions count: 124
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.b.h.e.q.b.a(m0.h.b.h.e.q.c.c, boolean):boolean");
    }
}
