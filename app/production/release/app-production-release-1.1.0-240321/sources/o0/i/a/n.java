package o0.i.a;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.LruCache;

public final class n implements d {
    public final LruCache<String, a> a;

    public static final class a {
        public final Bitmap a;
        public final int b;

        public a(Bitmap bitmap, int i) {
            this.a = bitmap;
            this.b = i;
        }
    }

    public n(Context context) {
        StringBuilder sb = e0.a;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        this.a = new m(this, (int) ((((long) ((context.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass())) * 1048576) / 7));
    }

    @Override // o0.i.a.d
    public Bitmap a(String str) {
        a aVar = this.a.get(str);
        if (aVar != null) {
            return aVar.a;
        }
        return null;
    }

    @Override // o0.i.a.d
    public int b() {
        return this.a.maxSize();
    }

    @Override // o0.i.a.d
    public void c(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            throw new NullPointerException("key == null || bitmap == null");
        }
        int b = e0.b(bitmap);
        if (b > this.a.maxSize()) {
            this.a.remove(str);
        } else {
            this.a.put(str, new a(bitmap, b));
        }
    }

    @Override // o0.i.a.d
    public int size() {
        return this.a.size();
    }
}
