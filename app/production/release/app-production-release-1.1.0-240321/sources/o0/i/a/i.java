package o0.i.a;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import o0.i.a.t;

public class i {
    public final b a;
    public final Context b;
    public final ExecutorService c;
    public final j d;
    public final Map<String, c> e = new LinkedHashMap();
    public final Map<Object, a> f = new WeakHashMap();
    public final Map<Object, a> g = new WeakHashMap();
    public final Set<Object> h = new LinkedHashSet();
    public final Handler i;
    public final Handler j;
    public final d k;
    public final a0 l;
    public final List<c> m;
    public final c n;
    public final boolean o;
    public boolean p;

    public static class a extends Handler {
        public final i a;

        /* renamed from: o0.i.a.i$a$a  reason: collision with other inner class name */
        public class RunnableC0118a implements Runnable {
            public final /* synthetic */ Message f;

            public RunnableC0118a(a aVar, Message message) {
                this.f = message;
            }

            public void run() {
                StringBuilder s = o0.b.a.a.a.s("Unknown handler message received: ");
                s.append(this.f.what);
                throw new AssertionError(s.toString());
            }
        }

        public a(Looper looper, i iVar) {
            super(looper);
            this.a = iVar;
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:177:0x0035 */
        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:179:0x0035 */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v59, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v39, types: [android.os.Handler] */
        /* JADX WARN: Type inference failed for: r3v60 */
        /* JADX WARN: Type inference failed for: r3v61, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r3v64 */
        /* JADX WARN: Type inference failed for: r3v65 */
        /* JADX WARNING: Code restructure failed: missing block: B:72:0x017b, code lost:
            if (r8 != 12) goto L_0x0186;
         */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void handleMessage(android.os.Message r17) {
            /*
            // Method dump skipped, instructions count: 998
            */
            throw new UnsupportedOperationException("Method not decompiled: o0.i.a.i.a.handleMessage(android.os.Message):void");
        }
    }

    public static class b extends HandlerThread {
        public b() {
            super("Picasso-Dispatcher", 10);
        }
    }

    public static class c extends BroadcastReceiver {
        public final i a;

        public c(i iVar) {
            this.a = iVar;
        }

        @SuppressLint({"MissingPermission"})
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                String action = intent.getAction();
                if ("android.intent.action.AIRPLANE_MODE".equals(action)) {
                    if (intent.hasExtra("state")) {
                        i iVar = this.a;
                        boolean booleanExtra = intent.getBooleanExtra("state", false);
                        Handler handler = iVar.i;
                        handler.sendMessage(handler.obtainMessage(10, booleanExtra ? 1 : 0, 0));
                    }
                } else if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                    StringBuilder sb = e0.a;
                    i iVar2 = this.a;
                    NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                    Handler handler2 = iVar2.i;
                    handler2.sendMessage(handler2.obtainMessage(9, activeNetworkInfo));
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0078  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public i(android.content.Context r6, java.util.concurrent.ExecutorService r7, android.os.Handler r8, o0.i.a.j r9, o0.i.a.d r10, o0.i.a.a0 r11) {
        /*
        // Method dump skipped, instructions count: 159
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.i.a.i.<init>(android.content.Context, java.util.concurrent.ExecutorService, android.os.Handler, o0.i.a.j, o0.i.a.d, o0.i.a.a0):void");
    }

    public final void a(c cVar) {
        Future<?> future = cVar.s;
        if (!(future != null && future.isCancelled())) {
            Bitmap bitmap = cVar.r;
            if (bitmap != null) {
                bitmap.prepareToDraw();
            }
            this.m.add(cVar);
            if (!this.i.hasMessages(7)) {
                this.i.sendEmptyMessageDelayed(7, 200);
            }
        }
    }

    public void b(c cVar) {
        Handler handler = this.i;
        handler.sendMessage(handler.obtainMessage(4, cVar));
    }

    public void c(c cVar) {
        Handler handler = this.i;
        handler.sendMessage(handler.obtainMessage(6, cVar));
    }

    public void d(c cVar, boolean z) {
        if (cVar.g.n) {
            String c2 = e0.c(cVar);
            StringBuilder s = o0.b.a.a.a.s("for error");
            s.append(z ? " (will replay)" : BuildConfig.FLAVOR);
            e0.e("Dispatcher", "batched", c2, s.toString());
        }
        this.e.remove(cVar.k);
        a(cVar);
    }

    public void e(a aVar, boolean z) {
        c cVar;
        String str;
        String str2;
        if (this.h.contains(aVar.j)) {
            this.g.put(aVar.d(), aVar);
            if (aVar.a.n) {
                String b2 = aVar.b.b();
                StringBuilder s = o0.b.a.a.a.s("because tag '");
                s.append(aVar.j);
                s.append("' is paused");
                e0.e("Dispatcher", "paused", b2, s.toString());
                return;
            }
            return;
        }
        c cVar2 = this.e.get(aVar.i);
        if (cVar2 != null) {
            boolean z2 = cVar2.g.n;
            w wVar = aVar.b;
            if (cVar2.p == null) {
                cVar2.p = aVar;
                if (z2) {
                    List<a> list = cVar2.q;
                    if (list == null || list.isEmpty()) {
                        str2 = wVar.b();
                        str = "to empty hunter";
                    } else {
                        str2 = wVar.b();
                        str = e0.d(cVar2, "to ");
                    }
                    e0.e("Hunter", "joined", str2, str);
                    return;
                }
                return;
            }
            if (cVar2.q == null) {
                cVar2.q = new ArrayList(3);
            }
            cVar2.q.add(aVar);
            if (z2) {
                e0.e("Hunter", "joined", wVar.b(), e0.d(cVar2, "to "));
            }
            t.e eVar = aVar.b.r;
            if (eVar.ordinal() > cVar2.x.ordinal()) {
                cVar2.x = eVar;
            }
        } else if (!this.c.isShutdown()) {
            t tVar = aVar.a;
            d dVar = this.k;
            a0 a0Var = this.l;
            Object obj = c.y;
            w wVar2 = aVar.b;
            List<y> list2 = tVar.d;
            int i2 = 0;
            int size = list2.size();
            while (true) {
                if (i2 >= size) {
                    cVar = new c(tVar, this, dVar, a0Var, aVar, c.B);
                    break;
                }
                y yVar = list2.get(i2);
                if (yVar.c(wVar2)) {
                    cVar = new c(tVar, this, dVar, a0Var, aVar, yVar);
                    break;
                }
                i2++;
            }
            cVar.s = this.c.submit(cVar);
            this.e.put(aVar.i, cVar);
            if (z) {
                this.f.remove(aVar.d());
            }
            if (aVar.a.n) {
                e0.e("Dispatcher", "enqueued", aVar.b.b(), BuildConfig.FLAVOR);
            }
        } else if (aVar.a.n) {
            e0.e("Dispatcher", "ignored", aVar.b.b(), "because shut down");
        }
    }
}
