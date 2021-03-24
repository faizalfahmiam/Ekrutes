package u0.b.e.a;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.StateSet;
import u0.b.e.a.b;
import u0.b.e.a.d;
import u0.e.i;

@SuppressLint({"RestrictedAPI"})
public class a extends d implements u0.h.d.l.a {
    public c u;
    public g v;
    public int w;
    public int x;
    public boolean y;

    public static class b extends g {
        public final Animatable a;

        public b(Animatable animatable) {
            super(null);
            this.a = animatable;
        }

        @Override // u0.b.e.a.a.g
        public void c() {
            this.a.start();
        }

        @Override // u0.b.e.a.a.g
        public void d() {
            this.a.stop();
        }
    }

    public static class c extends d.a {
        public u0.e.e<Long> K;
        public i<Integer> L;

        public c(c cVar, a aVar, Resources resources) {
            super(cVar, aVar, resources);
            i<Integer> iVar;
            if (cVar != null) {
                this.K = cVar.K;
                iVar = cVar.L;
            } else {
                this.K = new u0.e.e<>();
                iVar = new i<>(10);
            }
            this.L = iVar;
        }

        public static long h(int i, int i2) {
            return ((long) i2) | (((long) i) << 32);
        }

        @Override // u0.b.e.a.d.a, u0.b.e.a.b.c
        public void e() {
            this.K = this.K.clone();
            this.L = this.L.clone();
        }

        public int i(int i) {
            if (i < 0) {
                return 0;
            }
            return this.L.j(i, 0).intValue();
        }

        @Override // u0.b.e.a.d.a
        public Drawable newDrawable() {
            return new a(this, null);
        }

        @Override // u0.b.e.a.d.a
        public Drawable newDrawable(Resources resources) {
            return new a(this, resources);
        }
    }

    public static class d extends g {
        public final u0.y.a.a.b a;

        public d(u0.y.a.a.b bVar) {
            super(null);
            this.a = bVar;
        }

        @Override // u0.b.e.a.a.g
        public void c() {
            this.a.start();
        }

        @Override // u0.b.e.a.a.g
        public void d() {
            this.a.stop();
        }
    }

    public static class e extends g {
        public final ObjectAnimator a;
        public final boolean b;

        public e(AnimationDrawable animationDrawable, boolean z, boolean z2) {
            super(null);
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i = z ? numberOfFrames - 1 : 0;
            int i2 = z ? 0 : numberOfFrames - 1;
            f fVar = new f(animationDrawable, z);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, i2);
            ofInt.setAutoCancel(true);
            ofInt.setDuration((long) fVar.c);
            ofInt.setInterpolator(fVar);
            this.b = z2;
            this.a = ofInt;
        }

        @Override // u0.b.e.a.a.g
        public boolean a() {
            return this.b;
        }

        @Override // u0.b.e.a.a.g
        public void b() {
            this.a.reverse();
        }

        @Override // u0.b.e.a.a.g
        public void c() {
            this.a.start();
        }

        @Override // u0.b.e.a.a.g
        public void d() {
            this.a.cancel();
        }
    }

    public static class f implements TimeInterpolator {
        public int[] a;
        public int b;
        public int c;

        public f(AnimationDrawable animationDrawable, boolean z) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.b = numberOfFrames;
            int[] iArr = this.a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.a = new int[numberOfFrames];
            }
            int[] iArr2 = this.a;
            int i = 0;
            for (int i2 = 0; i2 < numberOfFrames; i2++) {
                int duration = animationDrawable.getDuration(z ? (numberOfFrames - i2) - 1 : i2);
                iArr2[i2] = duration;
                i += duration;
            }
            this.c = i;
        }

        public float getInterpolation(float f) {
            int i = (int) ((f * ((float) this.c)) + 0.5f);
            int i2 = this.b;
            int[] iArr = this.a;
            int i3 = 0;
            while (i3 < i2 && i >= iArr[i3]) {
                i -= iArr[i3];
                i3++;
            }
            return (((float) i3) / ((float) i2)) + (i3 < i2 ? ((float) i) / ((float) this.c) : 0.0f);
        }
    }

    public static abstract class g {
        public g(C0215a aVar) {
        }

        public boolean a() {
            return false;
        }

        public void b() {
        }

        public abstract void c();

        public abstract void d();
    }

    public a() {
        this(null, null);
    }

    public a(c cVar, Resources resources) {
        super(null);
        this.w = -1;
        this.x = -1;
        c cVar2 = new c(cVar, this, resources);
        super.e(cVar2);
        this.u = cVar2;
        onStateChange(getState());
        jumpToCurrentState();
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:82:0x0070 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:91:0x0070 */
    /* JADX DEBUG: Multi-variable search result rejected for r22v0, resolved type: android.util.AttributeSet */
    /* JADX DEBUG: Multi-variable search result rejected for r6v10, resolved type: android.content.res.TypedArray */
    /* JADX DEBUG: Multi-variable search result rejected for r9v22, resolved type: android.content.res.TypedArray */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x01f8, code lost:
        throw new org.xmlpull.v1.XmlPullParserException(o0.b.a.a.a.p(r21, new java.lang.StringBuilder(), ": <transition> tag requires 'fromId' & 'toId' attributes"));
     */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static u0.b.e.a.a g(android.content.Context r19, android.content.res.Resources r20, org.xmlpull.v1.XmlPullParser r21, android.util.AttributeSet r22, android.content.res.Resources.Theme r23) {
        /*
        // Method dump skipped, instructions count: 572
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.b.e.a.a.g(android.content.Context, android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):u0.b.e.a.a");
    }

    @Override // u0.b.e.a.d, u0.b.e.a.b
    public b.c b() {
        return new c(this.u, this, null);
    }

    @Override // u0.b.e.a.d, u0.b.e.a.b
    public void e(b.c cVar) {
        super.e(cVar);
        if (cVar instanceof c) {
            this.u = (c) cVar;
        }
    }

    @Override // u0.b.e.a.d
    public d.a f() {
        return new c(this.u, this, null);
    }

    @Override // u0.b.e.a.d
    public boolean isStateful() {
        return true;
    }

    @Override // u0.b.e.a.b
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        g gVar = this.v;
        if (gVar != null) {
            gVar.d();
            this.v = null;
            d(this.w);
            this.w = -1;
            this.x = -1;
        }
    }

    @Override // u0.b.e.a.d, u0.b.e.a.b
    public Drawable mutate() {
        if (!this.y) {
            super.mutate();
            if (this == this) {
                this.u.e();
                this.y = true;
            }
        }
        return this;
    }

    @Override // u0.b.e.a.d, u0.b.e.a.b
    public boolean onStateChange(int[] iArr) {
        boolean z;
        g gVar;
        c cVar = this.u;
        int g2 = cVar.g(iArr);
        if (g2 < 0) {
            g2 = cVar.g(StateSet.WILD_CARD);
        }
        int i = this.l;
        boolean z2 = false;
        if (g2 != i) {
            g gVar2 = this.v;
            if (gVar2 != null) {
                if (g2 != this.w) {
                    if (g2 != this.x || !gVar2.a()) {
                        i = this.w;
                        gVar2.d();
                    } else {
                        gVar2.b();
                        this.w = this.x;
                        this.x = g2;
                    }
                }
                z = true;
                if (z || d(g2)) {
                    z2 = true;
                }
            }
            this.v = null;
            this.x = -1;
            this.w = -1;
            c cVar2 = this.u;
            int i2 = cVar2.i(i);
            int i3 = cVar2.i(g2);
            if (!(i3 == 0 || i2 == 0)) {
                int longValue = (int) cVar2.K.m(c.h(i2, i3), -1L).longValue();
                if (longValue >= 0) {
                    boolean z3 = (cVar2.K.m(c.h(i2, i3), -1L).longValue() & 8589934592L) != 0;
                    d(longValue);
                    Drawable drawable = this.h;
                    if (drawable instanceof AnimationDrawable) {
                        gVar = new e((AnimationDrawable) drawable, (cVar2.K.m(c.h(i2, i3), -1L).longValue() & 4294967296L) != 0, z3);
                    } else if (drawable instanceof u0.y.a.a.b) {
                        gVar = new d((u0.y.a.a.b) drawable);
                    } else if (drawable instanceof Animatable) {
                        gVar = new b((Animatable) drawable);
                    }
                    gVar.c();
                    this.v = gVar;
                    this.x = i;
                    this.w = g2;
                    z = true;
                    z2 = true;
                }
            }
            z = false;
            z2 = true;
        }
        Drawable drawable2 = this.h;
        return drawable2 != null ? z2 | drawable2.setState(iArr) : z2;
    }

    @Override // u0.b.e.a.b
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        g gVar = this.v;
        if (gVar != null && (visible || z2)) {
            if (z) {
                gVar.c();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }
}
