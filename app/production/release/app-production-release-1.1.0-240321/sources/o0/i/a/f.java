package o0.i.a;

import android.content.Context;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract;

public class f extends y {
    public static final UriMatcher b;
    public final Context a;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        b = uriMatcher;
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/#/photo", 2);
        uriMatcher.addURI("com.android.contacts", "contacts/#", 3);
        uriMatcher.addURI("com.android.contacts", "display_photo/#", 4);
    }

    public f(Context context) {
        this.a = context;
    }

    @Override // o0.i.a.y
    public boolean c(w wVar) {
        Uri uri = wVar.c;
        return "content".equals(uri.getScheme()) && ContactsContract.Contacts.CONTENT_URI.getHost().equals(uri.getHost()) && b.match(wVar.c) != -1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x003b A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x003c  */
    @Override // o0.i.a.y
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public o0.i.a.y.a f(o0.i.a.w r5, int r6) {
        /*
            r4 = this;
            android.content.Context r6 = r4.a
            android.content.ContentResolver r6 = r6.getContentResolver()
            android.net.Uri r5 = r5.c
            android.content.UriMatcher r0 = o0.i.a.f.b
            int r0 = r0.match(r5)
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L_0x002d
            r3 = 2
            if (r0 == r3) goto L_0x0028
            r3 = 3
            if (r0 == r3) goto L_0x0035
            r1 = 4
            if (r0 != r1) goto L_0x001c
            goto L_0x0028
        L_0x001c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "Invalid uri: "
            java.lang.String r5 = o0.b.a.a.a.f(r0, r5)
            r6.<init>(r5)
            throw r6
        L_0x0028:
            java.io.InputStream r5 = r6.openInputStream(r5)
            goto L_0x0039
        L_0x002d:
            android.net.Uri r5 = android.provider.ContactsContract.Contacts.lookupContact(r6, r5)
            if (r5 != 0) goto L_0x0035
            r5 = r2
            goto L_0x0039
        L_0x0035:
            java.io.InputStream r5 = android.provider.ContactsContract.Contacts.openContactPhotoInputStream(r6, r5, r1)
        L_0x0039:
            if (r5 != 0) goto L_0x003c
            return r2
        L_0x003c:
            o0.i.a.y$a r6 = new o0.i.a.y$a
            b1.z r5 = p0.a.a.a.u0.m.o1.c.l0(r5)
            o0.i.a.t$d r0 = o0.i.a.t.d.DISK
            r6.<init>(r5, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.i.a.f.f(o0.i.a.w, int):o0.i.a.y$a");
    }
}
