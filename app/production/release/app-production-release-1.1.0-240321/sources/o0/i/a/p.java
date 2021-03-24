package o0.i.a;

import android.content.Context;
import android.net.Uri;

public class p extends g {
    public static final String[] b = {"orientation"};

    public enum a {
        MICRO(3, 96, 96),
        MINI(1, 512, 384),
        FULL(2, -1, -1);
        
        public final int f;
        public final int g;
        public final int h;

        /* access modifiers changed from: public */
        a(int i, int i2, int i3) {
            this.f = i;
            this.g = i2;
            this.h = i3;
        }
    }

    public p(Context context) {
        super(context);
    }

    @Override // o0.i.a.y, o0.i.a.g
    public boolean c(w wVar) {
        Uri uri = wVar.c;
        return "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0033, code lost:
        if (r3 != null) goto L_0x0040;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x003e, code lost:
        if (r3 != null) goto L_0x0040;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0040, code lost:
        r3.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0043, code lost:
        r10 = 0;
     */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00b4  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00cd  */
    @Override // o0.i.a.y, o0.i.a.g
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public o0.i.a.y.a f(o0.i.a.w r18, int r19) {
        /*
        // Method dump skipped, instructions count: 235
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.i.a.p.f(o0.i.a.w, int):o0.i.a.y$a");
    }
}
