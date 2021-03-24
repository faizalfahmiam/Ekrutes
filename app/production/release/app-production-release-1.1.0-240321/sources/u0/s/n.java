package u0.s;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;
import u0.e.i;
import u0.s.t.a;

public final class n {
    public static final ThreadLocal<TypedValue> c = new ThreadLocal<>();
    public Context a;
    public r b;

    public n(Context context, r rVar) {
        this.a = context;
        this.b = rVar;
    }

    public static p a(TypedValue typedValue, p pVar, p pVar2, String str, String str2) {
        if (pVar == null || pVar == pVar2) {
            return pVar != null ? pVar : pVar2;
        }
        throw new XmlPullParserException("Type is " + str + " but found " + str2 + ": " + typedValue.data);
    }

    public final j b(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, int i) {
        int depth;
        int[] iArr;
        int i2;
        int[] iArr2;
        String str;
        int[] iArr3 = a.b;
        j a2 = this.b.c(xmlResourceParser.getName()).a();
        a2.l(this.a, attributeSet);
        int i3 = 1;
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == i3 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                return a2;
            }
            if (next == 2 && depth <= depth2) {
                String name = xmlResourceParser.getName();
                if ("argument".equals(name)) {
                    TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, iArr3);
                    String string = obtainAttributes.getString(0);
                    if (string != null) {
                        d d = d(obtainAttributes, resources, i);
                        if (a2.m == null) {
                            a2.m = new HashMap<>();
                        }
                        a2.m.put(string, d);
                        obtainAttributes.recycle();
                    } else {
                        throw new XmlPullParserException("Arguments must have a name");
                    }
                } else if ("deepLink".equals(name)) {
                    TypedArray obtainAttributes2 = resources.obtainAttributes(attributeSet, a.c);
                    String string2 = obtainAttributes2.getString(3);
                    String string3 = obtainAttributes2.getString(i3);
                    String string4 = obtainAttributes2.getString(2);
                    if (!TextUtils.isEmpty(string2) || !TextUtils.isEmpty(string3) || !TextUtils.isEmpty(string4)) {
                        String str2 = null;
                        String replace = string2 != null ? string2.replace("${applicationId}", this.a.getPackageName()) : null;
                        if (!TextUtils.isEmpty(string3)) {
                            str = string3.replace("${applicationId}", this.a.getPackageName());
                            if (str.isEmpty()) {
                                throw new IllegalArgumentException("The NavDeepLink cannot have an empty action.");
                            }
                        } else {
                            str = null;
                        }
                        if (string4 != null) {
                            str2 = string4.replace("${applicationId}", this.a.getPackageName());
                        }
                        h hVar = new h(replace, str, str2);
                        if (a2.k == null) {
                            a2.k = new ArrayList<>();
                        }
                        a2.k.add(hVar);
                        obtainAttributes2.recycle();
                    } else {
                        throw new XmlPullParserException("Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType");
                    }
                } else {
                    if ("action".equals(name)) {
                        TypedArray obtainAttributes3 = resources.obtainAttributes(attributeSet, a.a);
                        int resourceId = obtainAttributes3.getResourceId(0, 0);
                        c cVar = new c(obtainAttributes3.getResourceId(i3, 0));
                        cVar.b = new o(obtainAttributes3.getBoolean(4, false), obtainAttributes3.getResourceId(7, -1), obtainAttributes3.getBoolean(8, false), obtainAttributes3.getResourceId(2, -1), obtainAttributes3.getResourceId(3, -1), obtainAttributes3.getResourceId(5, -1), obtainAttributes3.getResourceId(6, -1));
                        Bundle bundle = new Bundle();
                        int i4 = 1;
                        int depth3 = xmlResourceParser.getDepth() + 1;
                        int i5 = i;
                        while (true) {
                            int next2 = xmlResourceParser.next();
                            if (next2 == i4) {
                                iArr = iArr3;
                                i2 = depth2;
                                break;
                            }
                            int depth4 = xmlResourceParser.getDepth();
                            i2 = depth2;
                            if (depth4 < depth3 && next2 == 3) {
                                iArr = iArr3;
                                break;
                            }
                            if (next2 == 2 && depth4 <= depth3) {
                                if ("argument".equals(xmlResourceParser.getName())) {
                                    TypedArray obtainAttributes4 = resources.obtainAttributes(attributeSet, iArr3);
                                    String string5 = obtainAttributes4.getString(0);
                                    if (string5 != null) {
                                        d d2 = d(obtainAttributes4, resources, i5);
                                        iArr2 = iArr3;
                                        boolean z = d2.c;
                                        if (z && z) {
                                            d2.a.d(bundle, string5, d2.d);
                                        }
                                        obtainAttributes4.recycle();
                                    } else {
                                        throw new XmlPullParserException("Arguments must have a name");
                                    }
                                } else {
                                    iArr2 = iArr3;
                                }
                                i5 = i;
                            } else {
                                iArr2 = iArr3;
                            }
                            depth2 = i2;
                            iArr3 = iArr2;
                            i4 = 1;
                        }
                        if (!bundle.isEmpty()) {
                            cVar.c = bundle;
                        }
                        if (!a2.m()) {
                            throw new UnsupportedOperationException("Cannot add action " + resourceId + " to " + a2 + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
                        } else if (resourceId != 0) {
                            if (a2.l == null) {
                                a2.l = new i<>(10);
                            }
                            a2.l.m(resourceId, cVar);
                            obtainAttributes3.recycle();
                        } else {
                            throw new IllegalArgumentException("Cannot have an action with actionId 0");
                        }
                    } else {
                        iArr = iArr3;
                        i2 = depth2;
                        if ("include".equals(name) && (a2 instanceof k)) {
                            TypedArray obtainAttributes5 = resources.obtainAttributes(attributeSet, s.c);
                            ((k) a2).n(c(obtainAttributes5.getResourceId(0, 0)));
                            obtainAttributes5.recycle();
                        } else if (a2 instanceof k) {
                            ((k) a2).n(b(resources, xmlResourceParser, attributeSet, i));
                        }
                    }
                    depth2 = i2;
                    iArr3 = iArr;
                    i3 = 1;
                }
                iArr = iArr3;
                i2 = depth2;
                depth2 = i2;
                iArr3 = iArr;
                i3 = 1;
            }
        }
        return a2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x001b A[Catch:{ Exception -> 0x0053, all -> 0x0051 }] */
    @android.annotation.SuppressLint({"ResourceType"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public u0.s.k c(int r7) {
        /*
        // Method dump skipped, instructions count: 127
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.s.n.c(int):u0.s.k");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r2v0. Raw type applied. Possible types: u0.s.p<float[]> */
    /* JADX WARNING: Can't wrap try/catch for region: R(3:131|132|133) */
    /* JADX WARNING: Code restructure failed: missing block: B:132:?, code lost:
        r8.c(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x0284, code lost:
        r5 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:?, code lost:
        r10.c(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x0289, code lost:
        r5 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x028b, code lost:
        r5 = r9;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:131:0x0281 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:134:0x0286 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final u0.s.d d(android.content.res.TypedArray r25, android.content.res.Resources r26, int r27) {
        /*
        // Method dump skipped, instructions count: 918
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.s.n.d(android.content.res.TypedArray, android.content.res.Resources, int):u0.s.d");
    }
}
