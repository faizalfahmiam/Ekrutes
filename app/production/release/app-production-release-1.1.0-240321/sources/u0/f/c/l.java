package u0.f.c;

import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;

public abstract class l extends c {
    public boolean m;
    public boolean n;

    @Override // u0.f.c.c
    public void f(AttributeSet attributeSet) {
        super.f(null);
    }

    public void l() {
    }

    @Override // u0.f.c.c
    public void onAttachedToWindow() {
        ViewParent parent;
        super.onAttachedToWindow();
        if ((this.m || this.n) && (parent = getParent()) != null && (parent instanceof ConstraintLayout)) {
            ConstraintLayout constraintLayout = (ConstraintLayout) parent;
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i = 0; i < this.g; i++) {
                View d = constraintLayout.d(this.f[i]);
                if (d != null) {
                    if (this.m) {
                        d.setVisibility(visibility);
                    }
                    if (this.n && elevation > 0.0f) {
                        d.setTranslationZ(d.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    public void setElevation(float f) {
        super.setElevation(f);
        d();
    }

    public void setVisibility(int i) {
        super.setVisibility(i);
        d();
    }
}
