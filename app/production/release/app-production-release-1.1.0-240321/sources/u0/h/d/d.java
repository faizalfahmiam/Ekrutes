package u0.h.d;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Objects;
import u0.e.f;
import u0.e.h;
import u0.h.c.c.b;
import u0.h.c.c.e;
import u0.h.c.c.g;
import u0.h.g.a;
import u0.h.g.c;
import u0.h.g.e;
import u0.h.g.f;

@SuppressLint({"NewApi"})
public class d {
    public static final k a;
    public static final f<String, Typeface> b = new f<>(16);

    static {
        k kVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            kVar = new i();
        } else if (i >= 28) {
            kVar = new h();
        } else if (i >= 26) {
            kVar = new g();
        } else {
            if (i >= 24) {
                Method method = f.d;
                if (method == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                }
                if (method != null) {
                    kVar = new f();
                }
            }
            kVar = new e();
        }
        a = kVar;
    }

    public static Typeface a(Context context, b bVar, Resources resources, int i, int i2, g gVar, Handler handler, boolean z) {
        Typeface typeface;
        if (bVar instanceof e) {
            e eVar = (e) bVar;
            boolean z2 = true;
            if (!z ? gVar != null : eVar.c != 0) {
                z2 = false;
            }
            int i3 = z ? eVar.b : -1;
            a aVar = eVar.a;
            f<String, Typeface> fVar = u0.h.g.e.a;
            String str = aVar.e + "-" + i2;
            typeface = u0.h.g.e.a.a(str);
            if (typeface != null) {
                if (gVar != null) {
                    gVar.d(typeface);
                }
            } else if (!z2 || i3 != -1) {
                u0.h.g.b bVar2 = new u0.h.g.b(context, aVar, i2, str);
                typeface = null;
                if (z2) {
                    try {
                        typeface = ((e.d) u0.h.g.e.b.b(bVar2, i3)).a;
                    } catch (InterruptedException unused) {
                    }
                } else {
                    c cVar = gVar == null ? null : new c(gVar, handler);
                    synchronized (u0.h.g.e.c) {
                        h<String, ArrayList<f.c<e.d>>> hVar = u0.h.g.e.d;
                        ArrayList<f.c<e.d>> orDefault = hVar.getOrDefault(str, null);
                        if (orDefault == null) {
                            if (cVar != null) {
                                ArrayList<f.c<e.d>> arrayList = new ArrayList<>();
                                arrayList.add(cVar);
                                hVar.put(str, arrayList);
                            }
                            u0.h.g.f fVar2 = u0.h.g.e.b;
                            u0.h.g.d dVar = new u0.h.g.d(str);
                            Objects.requireNonNull(fVar2);
                            fVar2.a(new u0.h.g.g(fVar2, bVar2, new Handler(), dVar));
                        } else if (cVar != null) {
                            orDefault.add(cVar);
                        }
                    }
                }
            } else {
                e.d b2 = u0.h.g.e.b(context, aVar, i2);
                if (gVar != null) {
                    int i4 = b2.b;
                    if (i4 == 0) {
                        gVar.b(b2.a, handler);
                    } else {
                        gVar.a(i4, handler);
                    }
                }
                typeface = b2.a;
            }
        } else {
            typeface = a.a(context, (u0.h.c.c.c) bVar, resources, i2);
            if (gVar != null) {
                if (typeface != null) {
                    gVar.b(typeface, handler);
                } else {
                    gVar.a(-3, handler);
                }
            }
        }
        if (typeface != null) {
            b.b(c(resources, i, i2), typeface);
        }
        return typeface;
    }

    public static Typeface b(Context context, Resources resources, int i, String str, int i2) {
        Typeface d = a.d(context, resources, i, str, i2);
        if (d != null) {
            b.b(c(resources, i, i2), d);
        }
        return d;
    }

    public static String c(Resources resources, int i, int i2) {
        return resources.getResourcePackageName(i) + "-" + i + "-" + i2;
    }
}
