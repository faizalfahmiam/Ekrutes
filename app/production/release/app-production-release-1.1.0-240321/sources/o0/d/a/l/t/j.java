package o0.d.a.l.t;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;
import o0.d.a.l.e;
import o0.d.a.l.t.d;
import o0.d.a.l.v.g;
import o0.d.a.r.c;
import o0.d.a.r.f;

public class j implements d<InputStream> {
    public static final b k = new a();
    public final g f;
    public final int g;
    public HttpURLConnection h;
    public InputStream i;
    public volatile boolean j;

    public static class a implements b {
    }

    public interface b {
    }

    public j(g gVar, int i2) {
        this.f = gVar;
        this.g = i2;
    }

    @Override // o0.d.a.l.t.d
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // o0.d.a.l.t.d
    public void b() {
        InputStream inputStream = this.i;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.h;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.h = null;
    }

    public final InputStream c(URL url, int i2, URL url2, Map<String, String> map) {
        if (i2 < 5) {
            if (url2 != null) {
                try {
                    if (url.toURI().equals(url2.toURI())) {
                        throw new e("In re-direct loop");
                    }
                } catch (URISyntaxException unused) {
                }
            }
            this.h = (HttpURLConnection) url.openConnection();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.h.addRequestProperty(entry.getKey(), entry.getValue());
            }
            this.h.setConnectTimeout(this.g);
            this.h.setReadTimeout(this.g);
            boolean z = false;
            this.h.setUseCaches(false);
            this.h.setDoInput(true);
            this.h.setInstanceFollowRedirects(false);
            this.h.connect();
            this.i = this.h.getInputStream();
            if (this.j) {
                return null;
            }
            int responseCode = this.h.getResponseCode();
            int i3 = responseCode / 100;
            if (i3 == 2) {
                HttpURLConnection httpURLConnection = this.h;
                if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                    this.i = new c(httpURLConnection.getInputStream(), (long) httpURLConnection.getContentLength());
                } else {
                    if (Log.isLoggable("HttpUrlFetcher", 3)) {
                        StringBuilder s = o0.b.a.a.a.s("Got non empty content encoding: ");
                        s.append(httpURLConnection.getContentEncoding());
                        Log.d("HttpUrlFetcher", s.toString());
                    }
                    this.i = httpURLConnection.getInputStream();
                }
                return this.i;
            }
            if (i3 == 3) {
                z = true;
            }
            if (z) {
                String headerField = this.h.getHeaderField("Location");
                if (!TextUtils.isEmpty(headerField)) {
                    URL url3 = new URL(url, headerField);
                    b();
                    return c(url3, i2 + 1, url, map);
                }
                throw new e("Received empty or null redirect url");
            } else if (responseCode == -1) {
                throw new e(responseCode);
            } else {
                throw new e(this.h.getResponseMessage(), responseCode);
            }
        } else {
            throw new e("Too many (> 5) redirects!");
        }
    }

    @Override // o0.d.a.l.t.d
    public void cancel() {
        this.j = true;
    }

    @Override // o0.d.a.l.t.d
    public o0.d.a.l.a e() {
        return o0.d.a.l.a.REMOTE;
    }

    @Override // o0.d.a.l.t.d
    public void f(o0.d.a.e eVar, d.a<? super InputStream> aVar) {
        StringBuilder sb;
        int i2 = f.b;
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            aVar.d(c(this.f.d(), 0, null, this.f.b.a()));
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                sb = new StringBuilder();
                sb.append("Finished http url fetcher fetch in ");
                sb.append(f.a(elapsedRealtimeNanos));
                Log.v("HttpUrlFetcher", sb.toString());
            }
        } catch (IOException e) {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                Log.d("HttpUrlFetcher", "Failed to load data for url", e);
            }
            aVar.c(e);
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                sb = new StringBuilder();
            }
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                StringBuilder s = o0.b.a.a.a.s("Finished http url fetcher fetch in ");
                s.append(f.a(elapsedRealtimeNanos));
                Log.v("HttpUrlFetcher", s.toString());
            }
            throw th;
        }
    }
}
