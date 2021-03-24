package u0.x;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

public class m {
    public static i a = new a();
    public static ThreadLocal<WeakReference<u0.e.a<ViewGroup, ArrayList<i>>>> b = new ThreadLocal<>();
    public static ArrayList<ViewGroup> c = new ArrayList<>();

    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
        public i f;
        public ViewGroup g;

        /* renamed from: u0.x.m$a$a  reason: collision with other inner class name */
        public class C0253a extends l {
            public final /* synthetic */ u0.e.a a;

            public C0253a(u0.e.a aVar) {
                this.a = aVar;
            }

            @Override // u0.x.i.d
            public void e(i iVar) {
                ((ArrayList) this.a.get(a.this.g)).remove(iVar);
                iVar.C(this);
            }
        }

        public a(i iVar, ViewGroup viewGroup) {
            this.f = iVar;
            this.g = viewGroup;
        }

        /* JADX WARNING: Removed duplicated region for block: B:104:0x0242  */
        /* JADX WARNING: Removed duplicated region for block: B:12:0x005c  */
        /* JADX WARNING: Removed duplicated region for block: B:133:0x01ef A[EDGE_INSN: B:133:0x01ef->B:88:0x01ef ?: BREAK  , SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x009f  */
        /* JADX WARNING: Removed duplicated region for block: B:91:0x01f4  */
        /* JADX WARNING: Removed duplicated region for block: B:98:0x0215  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean onPreDraw() {
            /*
            // Method dump skipped, instructions count: 692
            */
            throw new UnsupportedOperationException("Method not decompiled: u0.x.m.a.onPreDraw():boolean");
        }

        public void onViewAttachedToWindow(View view) {
        }

        public void onViewDetachedFromWindow(View view) {
            this.g.getViewTreeObserver().removeOnPreDrawListener(this);
            this.g.removeOnAttachStateChangeListener(this);
            m.c.remove(this.g);
            ArrayList<i> arrayList = m.a().get(this.g);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<i> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().F(this.g);
                }
            }
            this.f.o(true);
        }
    }

    public static u0.e.a<ViewGroup, ArrayList<i>> a() {
        u0.e.a<ViewGroup, ArrayList<i>> aVar;
        WeakReference<u0.e.a<ViewGroup, ArrayList<i>>> weakReference = b.get();
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            return aVar;
        }
        u0.e.a<ViewGroup, ArrayList<i>> aVar2 = new u0.e.a<>();
        b.set(new WeakReference<>(aVar2));
        return aVar2;
    }
}
