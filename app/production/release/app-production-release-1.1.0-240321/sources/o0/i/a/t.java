package o0.i.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.karumi.dexter.BuildConfig;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import o0.i.a.a;

public class t {
    public static final Handler o = new a(Looper.getMainLooper());
    @SuppressLint({"StaticFieldLeak"})
    public static volatile t p = null;
    public final c a = null;
    public final f b;
    public final b c;
    public final List<y> d;
    public final Context e;
    public final i f;
    public final d g;
    public final a0 h;
    public final Map<Object, a> i;
    public final Map<ImageView, h> j;
    public final ReferenceQueue<Object> k;
    public final Bitmap.Config l;
    public boolean m;
    public volatile boolean n;

    public static class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            int i = message.what;
            if (i != 3) {
                if (i == 8) {
                    List list = (List) message.obj;
                    int size = list.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        c cVar = (c) list.get(i2);
                        t tVar = cVar.g;
                        Objects.requireNonNull(tVar);
                        a aVar = cVar.p;
                        List<a> list2 = cVar.q;
                        boolean z = true;
                        boolean z2 = list2 != null && !list2.isEmpty();
                        if (aVar == null && !z2) {
                            z = false;
                        }
                        if (z) {
                            Uri uri = cVar.l.c;
                            Exception exc = cVar.u;
                            Bitmap bitmap = cVar.r;
                            d dVar = cVar.t;
                            if (aVar != null) {
                                tVar.b(bitmap, dVar, aVar, exc);
                            }
                            if (z2) {
                                int size2 = list2.size();
                                for (int i3 = 0; i3 < size2; i3++) {
                                    tVar.b(bitmap, dVar, list2.get(i3), exc);
                                }
                            }
                            c cVar2 = tVar.a;
                            if (!(cVar2 == null || exc == null)) {
                                cVar2.a(tVar, uri, exc);
                            }
                        }
                    }
                } else if (i == 13) {
                    List list3 = (List) message.obj;
                    int size3 = list3.size();
                    for (int i4 = 0; i4 < size3; i4++) {
                        a aVar2 = (a) list3.get(i4);
                        t tVar2 = aVar2.a;
                        Objects.requireNonNull(tVar2);
                        Bitmap d = q.f(aVar2.e) ? tVar2.d(aVar2.i) : null;
                        if (d != null) {
                            d dVar2 = d.MEMORY;
                            tVar2.b(d, dVar2, aVar2, null);
                            if (tVar2.n) {
                                String b = aVar2.b.b();
                                e0.e("Main", "completed", b, "from " + dVar2);
                            }
                        } else {
                            tVar2.c(aVar2);
                            if (tVar2.n) {
                                e0.e("Main", "resumed", aVar2.b.b(), BuildConfig.FLAVOR);
                            }
                        }
                    }
                } else {
                    StringBuilder s = o0.b.a.a.a.s("Unknown handler message received: ");
                    s.append(message.what);
                    throw new AssertionError(s.toString());
                }
            } else {
                a aVar3 = (a) message.obj;
                if (aVar3.a.n) {
                    e0.e("Main", "canceled", aVar3.b.b(), "target got garbage collected");
                }
                aVar3.a.a(aVar3.d());
            }
        }
    }

    public static class b extends Thread {
        public final ReferenceQueue<Object> f;
        public final Handler g;

        public class a implements Runnable {
            public final /* synthetic */ Exception f;

            public a(b bVar, Exception exc) {
                this.f = exc;
            }

            public void run() {
                throw new RuntimeException(this.f);
            }
        }

        public b(ReferenceQueue<Object> referenceQueue, Handler handler) {
            this.f = referenceQueue;
            this.g = handler;
            setDaemon(true);
            setName("Picasso-refQueue");
        }

        public void run() {
            Process.setThreadPriority(10);
            while (true) {
                try {
                    a.C0115a aVar = (a.C0115a) this.f.remove(1000);
                    Message obtainMessage = this.g.obtainMessage();
                    if (aVar != null) {
                        obtainMessage.what = 3;
                        obtainMessage.obj = aVar.a;
                        this.g.sendMessage(obtainMessage);
                    } else {
                        obtainMessage.recycle();
                    }
                } catch (InterruptedException unused) {
                    return;
                } catch (Exception e) {
                    this.g.post(new a(this, e));
                    return;
                }
            }
        }
    }

    public interface c {
        void a(t tVar, Uri uri, Exception exc);
    }

    public enum d {
        MEMORY(-16711936),
        DISK(-16776961),
        NETWORK(-65536);
        
        public final int f;

        /* access modifiers changed from: public */
        d(int i) {
            this.f = i;
        }
    }

    public enum e {
        LOW,
        NORMAL,
        HIGH
    }

    public interface f {
        public static final f a = new a();

        public static class a implements f {
        }
    }

    public t(Context context, i iVar, d dVar, c cVar, f fVar, List<y> list, a0 a0Var, Bitmap.Config config, boolean z, boolean z2) {
        this.e = context;
        this.f = iVar;
        this.g = dVar;
        this.b = fVar;
        this.l = null;
        ArrayList arrayList = new ArrayList(7);
        arrayList.add(new z(context));
        arrayList.add(new f(context));
        arrayList.add(new p(context));
        arrayList.add(new g(context));
        arrayList.add(new b(context));
        arrayList.add(new k(context));
        arrayList.add(new r(iVar.d, a0Var));
        this.d = Collections.unmodifiableList(arrayList);
        this.h = a0Var;
        this.i = new WeakHashMap();
        this.j = new WeakHashMap();
        this.m = z;
        this.n = z2;
        ReferenceQueue<Object> referenceQueue = new ReferenceQueue<>();
        this.k = referenceQueue;
        b bVar = new b(referenceQueue, o);
        this.c = bVar;
        bVar.start();
    }

    public void a(Object obj) {
        h remove;
        e0.a();
        a remove2 = this.i.remove(obj);
        if (remove2 != null) {
            remove2.a();
            Handler handler = this.f.i;
            handler.sendMessage(handler.obtainMessage(2, remove2));
        }
        if ((obj instanceof ImageView) && (remove = this.j.remove((ImageView) obj)) != null) {
            Objects.requireNonNull(remove.f);
            remove.h = null;
            ImageView imageView = remove.g.get();
            if (imageView != null) {
                remove.g.clear();
                imageView.removeOnAttachStateChangeListener(remove);
                ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(remove);
                }
            }
        }
    }

    public final void b(Bitmap bitmap, d dVar, a aVar, Exception exc) {
        String str;
        String str2;
        String str3;
        if (!aVar.l) {
            if (!aVar.k) {
                this.i.remove(aVar.d());
            }
            if (bitmap == null) {
                aVar.c(exc);
                if (this.n) {
                    str3 = aVar.b.b();
                    str2 = exc.getMessage();
                    str = "errored";
                } else {
                    return;
                }
            } else if (dVar != null) {
                aVar.b(bitmap, dVar);
                if (this.n) {
                    str3 = aVar.b.b();
                    str2 = "from " + dVar;
                    str = "completed";
                } else {
                    return;
                }
            } else {
                throw new AssertionError("LoadedFrom cannot be null.");
            }
            e0.e("Main", str, str3, str2);
        }
    }

    public void c(a aVar) {
        Object d2 = aVar.d();
        if (!(d2 == null || this.i.get(d2) == aVar)) {
            a(d2);
            this.i.put(d2, aVar);
        }
        Handler handler = this.f.i;
        handler.sendMessage(handler.obtainMessage(1, aVar));
    }

    public Bitmap d(String str) {
        Bitmap a2 = this.g.a(str);
        a0 a0Var = this.h;
        if (a2 != null) {
            a0Var.c.sendEmptyMessage(0);
        } else {
            a0Var.c.sendEmptyMessage(1);
        }
        return a2;
    }
}
