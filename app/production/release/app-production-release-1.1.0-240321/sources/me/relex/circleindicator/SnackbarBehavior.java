package me.relex.circleindicator;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.snackbar.Snackbar;
import java.util.List;
import u0.h.i.c;
import z0.b.a.a;

public class SnackbarBehavior extends CoordinatorLayout.c<a> {
    public SnackbarBehavior() {
    }

    public SnackbarBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public boolean B(View view) {
        return view instanceof Snackbar.SnackbarLayout;
    }

    public boolean C(CoordinatorLayout coordinatorLayout, a aVar) {
        List<View> e = coordinatorLayout.e(aVar);
        int size = e.size();
        float f = 0.0f;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i < size) {
                View view = e.get(i);
                if (view instanceof Snackbar.SnackbarLayout) {
                    if (aVar.getVisibility() == 0 && view.getVisibility() == 0) {
                        Rect a = CoordinatorLayout.a();
                        coordinatorLayout.d(aVar, aVar.getParent() != coordinatorLayout, a);
                        Rect a2 = CoordinatorLayout.a();
                        coordinatorLayout.d(view, view.getParent() != coordinatorLayout, a2);
                        try {
                            if (a.left > a2.right || a.top > a2.bottom || a.right < a2.left || a.bottom < a2.top) {
                                z = false;
                            }
                        } finally {
                            a.setEmpty();
                            c<Rect> cVar = CoordinatorLayout.D;
                            cVar.a(a);
                            a2.setEmpty();
                            cVar.a(a2);
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        f = Math.min(f, view.getTranslationY() - ((float) view.getHeight()));
                    }
                }
                i++;
            } else {
                aVar.setTranslationY(f);
                return true;
            }
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public /* bridge */ /* synthetic */ boolean d(CoordinatorLayout coordinatorLayout, a aVar, View view) {
        return B(view);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public /* bridge */ /* synthetic */ boolean g(CoordinatorLayout coordinatorLayout, a aVar, View view) {
        return C(coordinatorLayout, aVar);
    }
}
