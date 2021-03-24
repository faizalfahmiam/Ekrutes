package s0.h.j;

import android.view.View;
import s0.h.j.l;

public class n extends l.b<CharSequence> {
    public n(int i, Class cls, int i2, int i3) {
        super(i, cls, i2, i3);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // s0.h.j.l.b
    public CharSequence b(View view) {
        return view.getAccessibilityPaneTitle();
    }
}
