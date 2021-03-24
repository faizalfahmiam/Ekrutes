package o0.a.a.e.i;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import p0.t;
import p0.z.c.i;
import p0.z.c.j;

public final class f {

    public static final class a extends j implements p0.z.b.a<t> {
        public final /* synthetic */ BottomSheetBehavior g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(BottomSheetBehavior bottomSheetBehavior) {
            super(0);
            this.g = bottomSheetBehavior;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public t invoke() {
            this.g.K(3);
            return t.a;
        }
    }

    public static final void a(BottomSheetBehavior<?> bottomSheetBehavior, x0.a.j.a aVar) {
        if (bottomSheetBehavior == null) {
            i.f("$this$expand");
            throw null;
        } else if (aVar != null) {
            o0.a.a.e.f.b(aVar, 200, new a(bottomSheetBehavior));
        } else {
            i.f("composite");
            throw null;
        }
    }

    public static final void b(BottomSheetBehavior<?> bottomSheetBehavior) {
        if (bottomSheetBehavior == null) {
            i.f("$this$hide");
            throw null;
        } else if (!c(bottomSheetBehavior)) {
            bottomSheetBehavior.K(5);
        }
    }

    public static final boolean c(BottomSheetBehavior<?> bottomSheetBehavior) {
        if (bottomSheetBehavior != null) {
            return bottomSheetBehavior.w == 5;
        }
        i.f("$this$isHidden");
        throw null;
    }
}
