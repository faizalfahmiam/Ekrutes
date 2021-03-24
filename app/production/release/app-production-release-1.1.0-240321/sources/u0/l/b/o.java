package u0.l.b;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import u0.e.h;
import u0.l.a;

public class o implements LayoutInflater.Factory2 {
    public final q f;

    public o(q qVar) {
        this.f = qVar;
    }

    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f);
        }
        Fragment fragment = null;
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.a);
        int i = 0;
        if (attributeValue == null) {
            attributeValue = obtainStyledAttributes.getString(0);
        }
        int resourceId = obtainStyledAttributes.getResourceId(1, -1);
        String string = obtainStyledAttributes.getString(2);
        obtainStyledAttributes.recycle();
        if (attributeValue != null) {
            ClassLoader classLoader = context.getClassLoader();
            h<String, Class<?>> hVar = m.a;
            try {
                z = Fragment.class.isAssignableFrom(m.b(classLoader, attributeValue));
            } catch (ClassNotFoundException unused) {
                z = false;
            }
            if (z) {
                if (view != null) {
                    i = view.getId();
                }
                if (i == -1 && resourceId == -1 && string == null) {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                }
                if (resourceId != -1) {
                    fragment = this.f.G(resourceId);
                }
                if (fragment == null && string != null) {
                    fragment = this.f.H(string);
                }
                if (fragment == null && i != -1) {
                    fragment = this.f.G(i);
                }
                if (q.N(2)) {
                    StringBuilder s = o0.b.a.a.a.s("onCreateView: id=0x");
                    s.append(Integer.toHexString(resourceId));
                    s.append(" fname=");
                    s.append(attributeValue);
                    s.append(" existing=");
                    s.append(fragment);
                    Log.v("FragmentManager", s.toString());
                }
                if (fragment == null) {
                    fragment = this.f.K().a(context.getClassLoader(), attributeValue);
                    fragment.q = true;
                    fragment.z = resourceId != 0 ? resourceId : i;
                    fragment.A = i;
                    fragment.B = string;
                    fragment.r = true;
                    q qVar = this.f;
                    fragment.v = qVar;
                    n<?> nVar = qVar.n;
                    fragment.w = nVar;
                    fragment.S(nVar.g, attributeSet, fragment.g);
                    this.f.b(fragment);
                    q qVar2 = this.f;
                    qVar2.V(fragment, qVar2.m);
                } else if (!fragment.r) {
                    fragment.r = true;
                    n<?> nVar2 = this.f.n;
                    fragment.w = nVar2;
                    fragment.S(nVar2.g, attributeSet, fragment.g);
                } else {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i) + " with another fragment for " + attributeValue);
                }
                q qVar3 = this.f;
                int i2 = qVar3.m;
                if (i2 >= 1 || !fragment.q) {
                    qVar3.V(fragment, i2);
                } else {
                    qVar3.V(fragment, 1);
                }
                View view2 = fragment.I;
                if (view2 != null) {
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (fragment.I.getTag() == null) {
                        fragment.I.setTag(string);
                    }
                    return fragment.I;
                }
                throw new IllegalStateException(o0.b.a.a.a.i("Fragment ", attributeValue, " did not create a view."));
            }
        }
        return null;
    }

    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
