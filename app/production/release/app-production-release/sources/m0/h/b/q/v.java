package m0.h.b.q;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;
import java.util.ArrayDeque;
import java.util.concurrent.Callable;
import m0.h.a.b.e.d.c;
import m0.h.a.b.e.d.e;
import m0.h.a.b.e.d.f;

public final /* synthetic */ class v implements Callable {
    public final t f;

    public v(t tVar) {
        this.f = tVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte[] a;
        t tVar = this.f;
        String valueOf = String.valueOf(tVar.f);
        StringBuilder sb = new StringBuilder(valueOf.length() + 22);
        sb.append("Starting download of: ");
        sb.append(valueOf);
        Log.i("FirebaseMessaging", sb.toString());
        URLConnection openConnection = tVar.f.openConnection();
        if (openConnection.getContentLength() <= 1048576) {
            InputStream inputStream = openConnection.getInputStream();
            try {
                tVar.h = inputStream;
                int i = c.a;
                e eVar = new e(inputStream);
                ArrayDeque arrayDeque = new ArrayDeque(20);
                int i2 = 8192;
                int i3 = 0;
                loop0:
                while (true) {
                    if (i3 < 2147483639) {
                        int min = Math.min(i2, 2147483639 - i3);
                        byte[] bArr = new byte[min];
                        arrayDeque.add(bArr);
                        int i4 = 0;
                        while (i4 < min) {
                            int read = eVar.read(bArr, i4, min - i4);
                            if (read == -1) {
                                a = c.a(arrayDeque, i3);
                                break loop0;
                            }
                            i4 += read;
                            i3 += read;
                        }
                        long j = ((long) i2) << 1;
                        i2 = j > 2147483647L ? Integer.MAX_VALUE : j < -2147483648L ? RecyclerView.UNDEFINED_DURATION : (int) j;
                    } else if (eVar.read() == -1) {
                        a = c.a(arrayDeque, 2147483639);
                    } else {
                        throw new OutOfMemoryError("input is too large to fit in a byte array");
                    }
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                if (Log.isLoggable("FirebaseMessaging", 2)) {
                    int length = a.length;
                    String valueOf2 = String.valueOf(tVar.f);
                    StringBuilder sb2 = new StringBuilder(valueOf2.length() + 34);
                    sb2.append("Downloaded ");
                    sb2.append(length);
                    sb2.append(" bytes from ");
                    sb2.append(valueOf2);
                    Log.v("FirebaseMessaging", sb2.toString());
                }
                if (a.length <= 1048576) {
                    Bitmap decodeByteArray = BitmapFactory.decodeByteArray(a, 0, a.length);
                    if (decodeByteArray != null) {
                        if (Log.isLoggable("FirebaseMessaging", 3)) {
                            String valueOf3 = String.valueOf(tVar.f);
                            StringBuilder sb3 = new StringBuilder(valueOf3.length() + 31);
                            sb3.append("Successfully downloaded image: ");
                            sb3.append(valueOf3);
                            Log.d("FirebaseMessaging", sb3.toString());
                        }
                        return decodeByteArray;
                    }
                    String valueOf4 = String.valueOf(tVar.f);
                    StringBuilder sb4 = new StringBuilder(valueOf4.length() + 24);
                    sb4.append("Failed to decode image: ");
                    sb4.append(valueOf4);
                    throw new IOException(sb4.toString());
                }
                throw new IOException("Image exceeds max size of 1048576");
            } catch (Throwable th) {
                f.a.a(th, th);
            }
        } else {
            throw new IOException("Content-Length exceeds max size of 1048576");
        }
        throw th;
    }
}
