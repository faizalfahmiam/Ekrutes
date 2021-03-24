package s0.x;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import s0.x.i;

public abstract class b0 extends i {
    public static final String[] D = {"android:visibility:visibility", "android:visibility:parent"};
    public int C = 3;

    public static class a extends AnimatorListenerAdapter implements i.d {
        public final View a;
        public final int b;
        public final ViewGroup c;
        public final boolean d;
        public boolean e;
        public boolean f = false;

        public a(View view, int i, boolean z) {
            this.a = view;
            this.b = i;
            this.c = (ViewGroup) view.getParent();
            this.d = z;
            g(true);
        }

        @Override // s0.x.i.d
        public void a(i iVar) {
        }

        @Override // s0.x.i.d
        public void b(i iVar) {
        }

        @Override // s0.x.i.d
        public void c(i iVar) {
            g(false);
        }

        @Override // s0.x.i.d
        public void d(i iVar) {
            g(true);
        }

        @Override // s0.x.i.d
        public void e(i iVar) {
            f();
            iVar.C(this);
        }

        public final void f() {
            if (!this.f) {
                t.a.f(this.a, this.b);
                ViewGroup viewGroup = this.c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            g(false);
        }

        public final void g(boolean z) {
            ViewGroup viewGroup;
            if (this.d && this.e != z && (viewGroup = this.c) != null) {
                this.e = z;
                s.a(viewGroup, z);
            }
        }

        public void onAnimationCancel(Animator animator) {
            this.f = true;
        }

        public void onAnimationEnd(Animator animator) {
            f();
        }

        public void onAnimationPause(Animator animator) {
            if (!this.f) {
                t.a.f(this.a, this.b);
            }
        }

        public void onAnimationRepeat(Animator animator) {
        }

        public void onAnimationResume(Animator animator) {
            if (!this.f) {
                t.a.f(this.a, 0);
            }
        }

        public void onAnimationStart(Animator animator) {
        }
    }

    public static class b {
        public boolean a;
        public boolean b;
        public int c;
        public int d;
        public ViewGroup e;
        public ViewGroup f;
    }

    public final void Q(q qVar) {
        qVar.a.put("android:visibility:visibility", Integer.valueOf(qVar.b.getVisibility()));
        qVar.a.put("android:visibility:parent", qVar.b.getParent());
        int[] iArr = new int[2];
        qVar.b.getLocationOnScreen(iArr);
        qVar.a.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0075, code lost:
        if (r9 == 0) goto L_0x0088;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x007f, code lost:
        if (r0.e == null) goto L_0x0088;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0091, code lost:
        if (r0.c == 0) goto L_0x0093;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final s0.x.b0.b R(s0.x.q r8, s0.x.q r9) {
        /*
        // Method dump skipped, instructions count: 151
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.x.b0.R(s0.x.q, s0.x.q):s0.x.b0$b");
    }

    public abstract Animator S(ViewGroup viewGroup, View view, q qVar, q qVar2);

    @Override // s0.x.i
    public void e(q qVar) {
        Q(qVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0041, code lost:
        if (R(t(r1, false), x(r1, false)).a != false) goto L_0x0068;
     */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x01ed  */
    @Override // s0.x.i
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.animation.Animator q(android.view.ViewGroup r22, s0.x.q r23, s0.x.q r24) {
        /*
        // Method dump skipped, instructions count: 685
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.x.b0.q(android.view.ViewGroup, s0.x.q, s0.x.q):android.animation.Animator");
    }

    @Override // s0.x.i
    public String[] w() {
        return D;
    }

    @Override // s0.x.i
    public boolean y(q qVar, q qVar2) {
        if (qVar == null && qVar2 == null) {
            return false;
        }
        if (qVar != null && qVar2 != null && qVar2.a.containsKey("android:visibility:visibility") != qVar.a.containsKey("android:visibility:visibility")) {
            return false;
        }
        b R = R(qVar, qVar2);
        if (R.a) {
            return R.c == 0 || R.d == 0;
        }
        return false;
    }
}
