package u0.b.h;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import u0.b.a;
import u0.h.b.c;

public class h extends CheckedTextView {
    public static final int[] g = {16843016};
    public final x f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 16843720);
        s0.a(context);
        q0.a(this, getContext());
        x xVar = new x(this);
        this.f = xVar;
        xVar.e(attributeSet, 16843720);
        xVar.b();
        v0 q = v0.q(getContext(), attributeSet, g, 16843720, 0);
        setCheckMarkDrawable(q.g(0));
        q.b.recycle();
    }

    public void drawableStateChanged() {
        super.drawableStateChanged();
        x xVar = this.f;
        if (xVar != null) {
            xVar.b();
        }
    }

    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        a.b(onCreateInputConnection, editorInfo, this);
        return onCreateInputConnection;
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(u0.b.d.a.a.b(getContext(), i));
    }

    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(c.f0(this, callback));
    }

    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        x xVar = this.f;
        if (xVar != null) {
            xVar.f(context, i);
        }
    }
}
