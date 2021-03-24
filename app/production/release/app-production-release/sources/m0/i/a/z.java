package m0.i.a;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.Objects;
import m0.b.a.a.a;
import m0.i.a.t;
import m0.i.a.y;

public class z extends y {
    public final Context a;

    public z(Context context) {
        this.a = context;
    }

    @Override // m0.i.a.y
    public boolean c(w wVar) {
        if (wVar.d != 0) {
            return true;
        }
        return "android.resource".equals(wVar.c.getScheme());
    }

    @Override // m0.i.a.y
    public y.a f(w wVar, int i) {
        Resources resources;
        Uri uri;
        Uri uri2;
        Context context = this.a;
        StringBuilder sb = e0.a;
        if (wVar.d != 0 || (uri2 = wVar.c) == null) {
            resources = context.getResources();
        } else {
            String authority = uri2.getAuthority();
            if (authority != null) {
                try {
                    resources = context.getPackageManager().getResourcesForApplication(authority);
                } catch (PackageManager.NameNotFoundException unused) {
                    StringBuilder s = a.s("Unable to obtain resources for package: ");
                    s.append(wVar.c);
                    throw new FileNotFoundException(s.toString());
                }
            } else {
                StringBuilder s2 = a.s("No package provided: ");
                s2.append(wVar.c);
                throw new FileNotFoundException(s2.toString());
            }
        }
        int i2 = wVar.d;
        boolean z = true;
        if (i2 == 0 && (uri = wVar.c) != null) {
            String authority2 = uri.getAuthority();
            if (authority2 != null) {
                List<String> pathSegments = wVar.c.getPathSegments();
                if (pathSegments == null || pathSegments.isEmpty()) {
                    StringBuilder s3 = a.s("No path segments: ");
                    s3.append(wVar.c);
                    throw new FileNotFoundException(s3.toString());
                } else if (pathSegments.size() == 1) {
                    try {
                        i2 = Integer.parseInt(pathSegments.get(0));
                    } catch (NumberFormatException unused2) {
                        StringBuilder s4 = a.s("Last path segment is not a resource ID: ");
                        s4.append(wVar.c);
                        throw new FileNotFoundException(s4.toString());
                    }
                } else if (pathSegments.size() == 2) {
                    i2 = resources.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority2);
                } else {
                    StringBuilder s5 = a.s("More than two path segments: ");
                    s5.append(wVar.c);
                    throw new FileNotFoundException(s5.toString());
                }
            } else {
                StringBuilder s6 = a.s("No package provided: ");
                s6.append(wVar.c);
                throw new FileNotFoundException(s6.toString());
            }
        }
        BitmapFactory.Options d = y.d(wVar);
        if (d == null || !d.inJustDecodeBounds) {
            z = false;
        }
        if (z) {
            BitmapFactory.decodeResource(resources, i2, d);
            y.b(wVar.f, wVar.g, d, wVar);
        }
        Bitmap decodeResource = BitmapFactory.decodeResource(resources, i2, d);
        t.d dVar = t.d.DISK;
        Objects.requireNonNull(decodeResource, "bitmap == null");
        return new y.a(decodeResource, null, dVar, 0);
    }
}
