package s0.s;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import s0.e.i;

public class j {
    public final String f;
    public k g;
    public int h;
    public String i;
    public CharSequence j;
    public ArrayList<h> k;
    public i<c> l;
    public HashMap<String, d> m;

    public static class a implements Comparable<a> {
        public final j f;
        public final Bundle g;
        public final boolean h;
        public final boolean i;
        public final int j;

        public a(j jVar, Bundle bundle, boolean z, boolean z2, int i2) {
            this.f = jVar;
            this.g = bundle;
            this.h = z;
            this.i = z2;
            this.j = i2;
        }

        /* renamed from: f */
        public int compareTo(a aVar) {
            boolean z = this.h;
            if (z && !aVar.h) {
                return 1;
            }
            if (!z && aVar.h) {
                return -1;
            }
            Bundle bundle = this.g;
            if (bundle != null && aVar.g == null) {
                return 1;
            }
            if (bundle == null && aVar.g != null) {
                return -1;
            }
            if (bundle != null) {
                int size = bundle.size() - aVar.g.size();
                if (size > 0) {
                    return 1;
                }
                if (size < 0) {
                    return -1;
                }
            }
            boolean z2 = this.i;
            if (z2 && !aVar.i) {
                return 1;
            }
            if (z2 || !aVar.i) {
                return this.j - aVar.j;
            }
            return -1;
        }
    }

    static {
        new HashMap();
    }

    public j(q<? extends j> qVar) {
        this.f = r.b(qVar.getClass());
    }

    public static String i(Context context, int i2) {
        if (i2 <= 16777215) {
            return Integer.toString(i2);
        }
        try {
            return context.getResources().getResourceName(i2);
        } catch (Resources.NotFoundException unused) {
            return Integer.toString(i2);
        }
    }

    public Bundle f(Bundle bundle) {
        HashMap<String, d> hashMap;
        if (bundle == null && ((hashMap = this.m) == null || hashMap.isEmpty())) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        HashMap<String, d> hashMap2 = this.m;
        if (hashMap2 != null) {
            for (Map.Entry<String, d> entry : hashMap2.entrySet()) {
                d value = entry.getValue();
                String key = entry.getKey();
                if (value.c) {
                    value.a.d(bundle2, key, value.d);
                }
            }
        }
        if (bundle != null) {
            bundle2.putAll(bundle);
            HashMap<String, d> hashMap3 = this.m;
            if (hashMap3 != null) {
                for (Map.Entry<String, d> entry2 : hashMap3.entrySet()) {
                    d value2 = entry2.getValue();
                    String key2 = entry2.getKey();
                    boolean z = false;
                    if (value2.b || !bundle.containsKey(key2) || bundle.get(key2) != null) {
                        try {
                            value2.a.a(bundle, key2);
                            z = true;
                            continue;
                        } catch (ClassCastException unused) {
                            continue;
                        }
                    }
                    if (!z) {
                        StringBuilder s = m0.b.a.a.a.s("Wrong argument type for '");
                        s.append(entry2.getKey());
                        s.append("' in argument bundle. ");
                        s.append(entry2.getValue().a.b());
                        s.append(" expected.");
                        throw new IllegalArgumentException(s.toString());
                    }
                }
            }
        }
        return bundle2;
    }

    public int[] g() {
        ArrayDeque arrayDeque = new ArrayDeque();
        k kVar = this;
        while (true) {
            k kVar2 = kVar.g;
            if (kVar2 == null || kVar2.o != kVar.h) {
                arrayDeque.addFirst(kVar);
            }
            if (kVar2 == null) {
                break;
            }
            kVar = kVar2;
        }
        int[] iArr = new int[arrayDeque.size()];
        int i2 = 0;
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            iArr[i2] = ((j) it.next()).h;
            i2++;
        }
        return iArr;
    }

    public final c h(int i2) {
        i<c> iVar = this.l;
        c j2 = iVar == null ? null : iVar.j(i2, null);
        if (j2 != null) {
            return j2;
        }
        k kVar = this.g;
        if (kVar != null) {
            return kVar.h(i2);
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00df, code lost:
        if (r14.replaceAll("[{}]", com.karumi.dexter.BuildConfig.FLAVOR).equals(r15) != false) goto L_0x00e4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public s0.s.j.a j(s0.s.i r19) {
        /*
        // Method dump skipped, instructions count: 350
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.s.j.j(s0.s.i):s0.s.j$a");
    }

    public void l(Context context, AttributeSet attributeSet) {
        TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, s0.s.t.a.e);
        int resourceId = obtainAttributes.getResourceId(1, 0);
        this.h = resourceId;
        this.i = null;
        this.i = i(context, resourceId);
        this.j = obtainAttributes.getText(0);
        obtainAttributes.recycle();
    }

    public boolean m() {
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        String str = this.i;
        if (str == null) {
            sb.append("0x");
            str = Integer.toHexString(this.h);
        }
        sb.append(str);
        sb.append(")");
        if (this.j != null) {
            sb.append(" label=");
            sb.append(this.j);
        }
        return sb.toString();
    }
}
