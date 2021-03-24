package o0.d.a;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.GeneratedAppGlideModule;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import o0.d.a.l.q;
import o0.d.a.l.t.k;
import o0.d.a.l.t.m;
import o0.d.a.l.u.c0.d;
import o0.d.a.l.u.d0.i;
import o0.d.a.l.u.d0.j;
import o0.d.a.l.u.e0.a;
import o0.d.a.l.v.a;
import o0.d.a.l.v.b;
import o0.d.a.l.v.d;
import o0.d.a.l.v.e;
import o0.d.a.l.v.f;
import o0.d.a.l.v.k;
import o0.d.a.l.v.s;
import o0.d.a.l.v.u;
import o0.d.a.l.v.v;
import o0.d.a.l.v.w;
import o0.d.a.l.v.x;
import o0.d.a.l.v.y.a;
import o0.d.a.l.v.y.b;
import o0.d.a.l.v.y.c;
import o0.d.a.l.v.y.d;
import o0.d.a.l.v.y.e;
import o0.d.a.l.v.y.f;
import o0.d.a.l.w.c.a0;
import o0.d.a.l.w.c.b0;
import o0.d.a.l.w.c.c;
import o0.d.a.l.w.c.g;
import o0.d.a.l.w.c.h;
import o0.d.a.l.w.c.k;
import o0.d.a.l.w.c.m;
import o0.d.a.l.w.c.p;
import o0.d.a.l.w.c.t;
import o0.d.a.l.w.c.v;
import o0.d.a.l.w.c.x;
import o0.d.a.l.w.c.y;
import o0.d.a.l.w.d.a;
import o0.d.a.l.w.g.j;
import o0.d.a.m.l;

public class b implements ComponentCallbacks2 {
    public static volatile b n;
    public static volatile boolean o;
    public final d f;
    public final i g;
    public final d h;
    public final f i;
    public final o0.d.a.l.u.c0.b j;
    public final l k;
    public final o0.d.a.m.d l;
    public final List<h> m = new ArrayList();

    public interface a {
    }

    public b(Context context, o0.d.a.l.u.l lVar, i iVar, d dVar, o0.d.a.l.u.c0.b bVar, l lVar2, o0.d.a.m.d dVar2, int i2, a aVar, Map<Class<?>, i<?, ?>> map, List<o0.d.a.p.d<Object>> list, boolean z, boolean z2) {
        q qVar;
        q qVar2;
        this.f = dVar;
        this.j = bVar;
        this.g = iVar;
        this.k = lVar2;
        this.l = dVar2;
        Resources resources = context.getResources();
        f fVar = new f();
        this.i = fVar;
        k kVar = new k();
        o0.d.a.o.b bVar2 = fVar.g;
        synchronized (bVar2) {
            bVar2.a.add(kVar);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 27) {
            p pVar = new p();
            o0.d.a.o.b bVar3 = fVar.g;
            synchronized (bVar3) {
                bVar3.a.add(pVar);
            }
        }
        List<ImageHeaderParser> e = fVar.e();
        o0.d.a.l.w.g.a aVar2 = new o0.d.a.l.w.g.a(context, e, dVar, bVar);
        b0 b0Var = new b0(dVar, new b0.g());
        m mVar = new m(fVar.e(), resources.getDisplayMetrics(), dVar, bVar);
        if (!z2 || i3 < 28) {
            qVar = new g(mVar);
            qVar2 = new y(mVar, bVar);
        } else {
            qVar2 = new t();
            qVar = new h();
        }
        o0.d.a.l.w.e.d dVar3 = new o0.d.a.l.w.e.d(context);
        s.c cVar = new s.c(resources);
        s.d dVar4 = new s.d(resources);
        s.b bVar4 = new s.b(resources);
        s.a aVar3 = new s.a(resources);
        c cVar2 = new c(bVar);
        o0.d.a.l.w.h.a aVar4 = new o0.d.a.l.w.h.a();
        o0.d.a.l.w.h.d dVar5 = new o0.d.a.l.w.h.d();
        ContentResolver contentResolver = context.getContentResolver();
        fVar.a(ByteBuffer.class, new o0.d.a.l.v.c());
        fVar.a(InputStream.class, new o0.d.a.l.v.t(bVar));
        fVar.d("Bitmap", ByteBuffer.class, Bitmap.class, qVar);
        fVar.d("Bitmap", InputStream.class, Bitmap.class, qVar2);
        fVar.d("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new v(mVar));
        fVar.d("Bitmap", ParcelFileDescriptor.class, Bitmap.class, b0Var);
        fVar.d("Bitmap", AssetFileDescriptor.class, Bitmap.class, new b0(dVar, new b0.c(null)));
        v.a<?> aVar5 = v.a.a;
        fVar.c(Bitmap.class, Bitmap.class, aVar5);
        fVar.d("Bitmap", Bitmap.class, Bitmap.class, new a0());
        fVar.b(Bitmap.class, cVar2);
        fVar.d("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new o0.d.a.l.w.c.a(resources, qVar));
        fVar.d("BitmapDrawable", InputStream.class, BitmapDrawable.class, new o0.d.a.l.w.c.a(resources, qVar2));
        fVar.d("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new o0.d.a.l.w.c.a(resources, b0Var));
        fVar.b(BitmapDrawable.class, new o0.d.a.l.w.c.b(dVar, cVar2));
        fVar.d("Gif", InputStream.class, o0.d.a.l.w.g.c.class, new j(e, aVar2, bVar));
        fVar.d("Gif", ByteBuffer.class, o0.d.a.l.w.g.c.class, aVar2);
        fVar.b(o0.d.a.l.w.g.c.class, new o0.d.a.l.w.g.d());
        fVar.c(o0.d.a.k.a.class, o0.d.a.k.a.class, aVar5);
        fVar.d("Bitmap", o0.d.a.k.a.class, Bitmap.class, new o0.d.a.l.w.g.h(dVar));
        fVar.d("legacy_append", Uri.class, Drawable.class, dVar3);
        fVar.d("legacy_append", Uri.class, Bitmap.class, new x(dVar3, dVar));
        fVar.g(new a.C0056a());
        fVar.c(File.class, ByteBuffer.class, new d.b());
        fVar.c(File.class, InputStream.class, new f.e());
        fVar.d("legacy_append", File.class, File.class, new o0.d.a.l.w.f.a());
        fVar.c(File.class, ParcelFileDescriptor.class, new f.b());
        fVar.c(File.class, File.class, aVar5);
        fVar.g(new k.a(bVar));
        fVar.g(new m.a());
        Class cls = Integer.TYPE;
        fVar.c(cls, InputStream.class, cVar);
        fVar.c(cls, ParcelFileDescriptor.class, bVar4);
        fVar.c(Integer.class, InputStream.class, cVar);
        fVar.c(Integer.class, ParcelFileDescriptor.class, bVar4);
        fVar.c(Integer.class, Uri.class, dVar4);
        fVar.c(cls, AssetFileDescriptor.class, aVar3);
        fVar.c(Integer.class, AssetFileDescriptor.class, aVar3);
        fVar.c(cls, Uri.class, dVar4);
        fVar.c(String.class, InputStream.class, new e.c());
        fVar.c(Uri.class, InputStream.class, new e.c());
        fVar.c(String.class, InputStream.class, new u.c());
        fVar.c(String.class, ParcelFileDescriptor.class, new u.b());
        fVar.c(String.class, AssetFileDescriptor.class, new u.a());
        fVar.c(Uri.class, InputStream.class, new b.a());
        fVar.c(Uri.class, InputStream.class, new a.c(context.getAssets()));
        fVar.c(Uri.class, ParcelFileDescriptor.class, new a.b(context.getAssets()));
        fVar.c(Uri.class, InputStream.class, new c.a(context));
        fVar.c(Uri.class, InputStream.class, new d.a(context));
        if (i3 >= 29) {
            fVar.c(Uri.class, InputStream.class, new e.c(context));
            fVar.c(Uri.class, ParcelFileDescriptor.class, new e.b(context));
        }
        fVar.c(Uri.class, InputStream.class, new w.d(contentResolver));
        fVar.c(Uri.class, ParcelFileDescriptor.class, new w.b(contentResolver));
        fVar.c(Uri.class, AssetFileDescriptor.class, new w.a(contentResolver));
        fVar.c(Uri.class, InputStream.class, new x.a());
        fVar.c(URL.class, InputStream.class, new f.a());
        fVar.c(Uri.class, File.class, new k.a(context));
        fVar.c(o0.d.a.l.v.g.class, InputStream.class, new a.C0053a());
        fVar.c(byte[].class, ByteBuffer.class, new b.a());
        fVar.c(byte[].class, InputStream.class, new b.d());
        fVar.c(Uri.class, Uri.class, aVar5);
        fVar.c(Drawable.class, Drawable.class, aVar5);
        fVar.d("legacy_append", Drawable.class, Drawable.class, new o0.d.a.l.w.e.e());
        fVar.h(Bitmap.class, BitmapDrawable.class, new o0.d.a.l.w.h.b(resources));
        fVar.h(Bitmap.class, byte[].class, aVar4);
        fVar.h(Drawable.class, byte[].class, new o0.d.a.l.w.h.c(dVar, aVar4, dVar5));
        fVar.h(o0.d.a.l.w.g.c.class, byte[].class, dVar5);
        if (i3 >= 23) {
            b0 b0Var2 = new b0(dVar, new b0.d());
            fVar.d("legacy_append", ByteBuffer.class, Bitmap.class, b0Var2);
            fVar.d("legacy_append", ByteBuffer.class, BitmapDrawable.class, new o0.d.a.l.w.c.a(resources, b0Var2));
        }
        this.h = new d(context, bVar, fVar, new o0.d.a.p.h.f(), aVar, map, list, lVar, z, i2);
    }

    public static void a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (!o) {
            o = true;
            c cVar = new c();
            Context applicationContext = context.getApplicationContext();
            Collections.emptyList();
            if (Log.isLoggable("ManifestParser", 3)) {
                Log.d("ManifestParser", "Loading Glide modules");
            }
            ArrayList arrayList = new ArrayList();
            try {
                ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128);
                if (applicationInfo.metaData != null) {
                    if (Log.isLoggable("ManifestParser", 2)) {
                        Log.v("ManifestParser", "Got app info metadata: " + applicationInfo.metaData);
                    }
                    for (String str : applicationInfo.metaData.keySet()) {
                        if ("GlideModule".equals(applicationInfo.metaData.get(str))) {
                            arrayList.add(o0.d.a.n.e.a(str));
                            if (Log.isLoggable("ManifestParser", 3)) {
                                Log.d("ManifestParser", "Loaded Glide module: " + str);
                            }
                        }
                    }
                    if (Log.isLoggable("ManifestParser", 3)) {
                        Log.d("ManifestParser", "Finished loading Glide modules");
                    }
                } else if (Log.isLoggable("ManifestParser", 3)) {
                    Log.d("ManifestParser", "Got null app info metadata");
                }
                if (generatedAppGlideModule != null && !generatedAppGlideModule.c().isEmpty()) {
                    Set<Class<?>> c = generatedAppGlideModule.c();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        o0.d.a.n.c cVar2 = (o0.d.a.n.c) it.next();
                        if (c.contains(cVar2.getClass())) {
                            if (Log.isLoggable("Glide", 3)) {
                                Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + cVar2);
                            }
                            it.remove();
                        }
                    }
                }
                if (Log.isLoggable("Glide", 3)) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        StringBuilder s = o0.b.a.a.a.s("Discovered GlideModule from manifest: ");
                        s.append(((o0.d.a.n.c) it2.next()).getClass());
                        Log.d("Glide", s.toString());
                    }
                }
                cVar.l = null;
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    ((o0.d.a.n.c) it3.next()).a(applicationContext, cVar);
                }
                a.b bVar = a.b.b;
                if (cVar.f == null) {
                    int a2 = o0.d.a.l.u.e0.a.a();
                    if (!TextUtils.isEmpty("source")) {
                        cVar.f = new o0.d.a.l.u.e0.a(new ThreadPoolExecutor(a2, a2, 0, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new a.ThreadFactoryC0045a("source", bVar, false)));
                    } else {
                        throw new IllegalArgumentException(o0.b.a.a.a.h("Name must be non-null and non-empty, but given: ", "source"));
                    }
                }
                if (cVar.g == null) {
                    int i2 = o0.d.a.l.u.e0.a.c;
                    if (!TextUtils.isEmpty("disk-cache")) {
                        cVar.g = new o0.d.a.l.u.e0.a(new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new a.ThreadFactoryC0045a("disk-cache", bVar, true)));
                    } else {
                        throw new IllegalArgumentException(o0.b.a.a.a.h("Name must be non-null and non-empty, but given: ", "disk-cache"));
                    }
                }
                if (cVar.m == null) {
                    int i3 = o0.d.a.l.u.e0.a.a() >= 4 ? 2 : 1;
                    if (!TextUtils.isEmpty("animation")) {
                        cVar.m = new o0.d.a.l.u.e0.a(new ThreadPoolExecutor(i3, i3, 0, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new a.ThreadFactoryC0045a("animation", bVar, true)));
                    } else {
                        throw new IllegalArgumentException(o0.b.a.a.a.h("Name must be non-null and non-empty, but given: ", "animation"));
                    }
                }
                if (cVar.i == null) {
                    cVar.i = new o0.d.a.l.u.d0.j(new j.a(applicationContext));
                }
                if (cVar.j == null) {
                    cVar.j = new o0.d.a.m.f();
                }
                if (cVar.c == null) {
                    int i4 = cVar.i.a;
                    if (i4 > 0) {
                        cVar.c = new o0.d.a.l.u.c0.j((long) i4);
                    } else {
                        cVar.c = new o0.d.a.l.u.c0.e();
                    }
                }
                if (cVar.d == null) {
                    cVar.d = new o0.d.a.l.u.c0.i(cVar.i.d);
                }
                if (cVar.e == null) {
                    cVar.e = new o0.d.a.l.u.d0.h((long) cVar.i.b);
                }
                if (cVar.h == null) {
                    cVar.h = new o0.d.a.l.u.d0.g(applicationContext);
                }
                if (cVar.b == null) {
                    cVar.b = new o0.d.a.l.u.l(cVar.e, cVar.h, cVar.g, cVar.f, new o0.d.a.l.u.e0.a(new ThreadPoolExecutor(0, Integer.MAX_VALUE, o0.d.a.l.u.e0.a.b, TimeUnit.MILLISECONDS, new SynchronousQueue(), new a.ThreadFactoryC0045a("source-unlimited", bVar, false))), cVar.m, false);
                }
                List<o0.d.a.p.d<Object>> list = cVar.n;
                cVar.n = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
                b bVar2 = new b(applicationContext, cVar.b, cVar.e, cVar.c, cVar.d, new l(cVar.l), cVar.j, 4, cVar.k, cVar.a, cVar.n, false, false);
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    o0.d.a.n.c cVar3 = (o0.d.a.n.c) it4.next();
                    try {
                        cVar3.b(applicationContext, bVar2, bVar2.i);
                    } catch (AbstractMethodError e) {
                        StringBuilder s2 = o0.b.a.a.a.s("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: ");
                        s2.append(cVar3.getClass().getName());
                        throw new IllegalStateException(s2.toString(), e);
                    }
                }
                applicationContext.registerComponentCallbacks(bVar2);
                n = bVar2;
                o = false;
            } catch (PackageManager.NameNotFoundException e2) {
                throw new RuntimeException("Unable to find metadata to parse GlideModules", e2);
            }
        } else {
            throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
        }
    }

    public static b b(Context context) {
        if (n == null) {
            Context applicationContext = context.getApplicationContext();
            GeneratedAppGlideModule generatedAppGlideModule = null;
            try {
                generatedAppGlideModule = (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(applicationContext.getApplicationContext());
            } catch (ClassNotFoundException unused) {
                if (Log.isLoggable("Glide", 5)) {
                    Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
                }
            } catch (InstantiationException e) {
                d(e);
                throw null;
            } catch (IllegalAccessException e2) {
                d(e2);
                throw null;
            } catch (NoSuchMethodException e3) {
                d(e3);
                throw null;
            } catch (InvocationTargetException e4) {
                d(e4);
                throw null;
            }
            synchronized (b.class) {
                if (n == null) {
                    a(context, generatedAppGlideModule);
                }
            }
        }
        return n;
    }

    public static l c(Context context) {
        Objects.requireNonNull(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return b(context).k;
    }

    public static void d(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    public static h e(Context context) {
        Objects.requireNonNull(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return b(context).k.f(context);
    }

    public static h f(View view) {
        l c = c(view.getContext());
        Objects.requireNonNull(c);
        if (!o0.d.a.r.j.g()) {
            Objects.requireNonNull(view.getContext(), "Unable to obtain a request manager for a view without a Context");
            Activity a2 = l.a(view.getContext());
            if (a2 != null) {
                if (a2 instanceof u0.l.b.e) {
                    u0.l.b.e eVar = (u0.l.b.e) a2;
                    c.f.clear();
                    l.c(eVar.n().L(), c.f);
                    View findViewById = eVar.findViewById(16908290);
                    Fragment fragment = null;
                    while (!view.equals(findViewById) && (fragment = c.f.getOrDefault(view, null)) == null && (view.getParent() instanceof View)) {
                        view = (View) view.getParent();
                    }
                    c.f.clear();
                    return fragment != null ? c.g(fragment) : c.h(eVar);
                }
                c.g.clear();
                c.b(a2.getFragmentManager(), c.g);
                View findViewById2 = a2.findViewById(16908290);
                android.app.Fragment fragment2 = null;
                while (!view.equals(findViewById2) && (fragment2 = c.g.getOrDefault(view, null)) == null && (view.getParent() instanceof View)) {
                    view = (View) view.getParent();
                }
                c.g.clear();
                if (fragment2 == null) {
                    return c.e(a2);
                }
                if (fragment2.getActivity() != null) {
                    return !o0.d.a.r.j.g() ? c.d(fragment2.getActivity(), fragment2.getChildFragmentManager(), fragment2, fragment2.isVisible()) : c.f(fragment2.getActivity().getApplicationContext());
                }
                throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
            }
        }
        return c.f(view.getContext().getApplicationContext());
    }

    public static h g(u0.l.b.e eVar) {
        Objects.requireNonNull(eVar, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return b(eVar).k.h(eVar);
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public void onLowMemory() {
        o0.d.a.r.j.a();
        ((o0.d.a.r.g) this.g).e(0);
        this.f.b();
        this.j.b();
    }

    public void onTrimMemory(int i2) {
        long j2;
        o0.d.a.r.j.a();
        for (h hVar : this.m) {
            Objects.requireNonNull(hVar);
        }
        o0.d.a.l.u.d0.h hVar2 = (o0.d.a.l.u.d0.h) this.g;
        Objects.requireNonNull(hVar2);
        if (i2 >= 40) {
            hVar2.e(0);
        } else if (i2 >= 20 || i2 == 15) {
            synchronized (hVar2) {
                j2 = hVar2.b;
            }
            hVar2.e(j2 / 2);
        }
        this.f.a(i2);
        this.j.a(i2);
    }
}
