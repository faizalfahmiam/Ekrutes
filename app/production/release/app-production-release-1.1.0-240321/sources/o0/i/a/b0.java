package o0.i.a;

import java.io.PrintWriter;
import o0.b.a.a.a;

public class b0 {
    public final int a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final int k;
    public final int l;
    public final int m;
    public final long n;

    public b0(int i2, int i3, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, int i4, int i5, int i6, long j10) {
        this.a = i2;
        this.b = i3;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.i = j8;
        this.j = j9;
        this.k = i4;
        this.l = i5;
        this.m = i6;
        this.n = j10;
    }

    public void a(PrintWriter printWriter) {
        printWriter.println("===============BEGIN PICASSO STATS ===============");
        printWriter.println("Memory Cache Stats");
        printWriter.print("  Max Cache Size: ");
        printWriter.println(this.a);
        printWriter.print("  Cache Size: ");
        printWriter.println(this.b);
        printWriter.print("  Cache % Full: ");
        printWriter.println((int) Math.ceil((double) ((((float) this.b) / ((float) this.a)) * 100.0f)));
        printWriter.print("  Cache Hits: ");
        printWriter.println(this.c);
        printWriter.print("  Cache Misses: ");
        printWriter.println(this.d);
        printWriter.println("Network Stats");
        printWriter.print("  Download Count: ");
        printWriter.println(this.k);
        printWriter.print("  Total Download Size: ");
        printWriter.println(this.e);
        printWriter.print("  Average Download Size: ");
        printWriter.println(this.h);
        printWriter.println("Bitmap Stats");
        printWriter.print("  Total Bitmaps Decoded: ");
        printWriter.println(this.l);
        printWriter.print("  Total Bitmap Size: ");
        printWriter.println(this.f);
        printWriter.print("  Total Transformed Bitmaps: ");
        printWriter.println(this.m);
        printWriter.print("  Total Transformed Bitmap Size: ");
        printWriter.println(this.g);
        printWriter.print("  Average Bitmap Size: ");
        printWriter.println(this.i);
        printWriter.print("  Average Transformed Bitmap Size: ");
        printWriter.println(this.j);
        printWriter.println("===============END PICASSO STATS ===============");
        printWriter.flush();
    }

    public String toString() {
        StringBuilder s = a.s("StatsSnapshot{maxSize=");
        s.append(this.a);
        s.append(", size=");
        s.append(this.b);
        s.append(", cacheHits=");
        s.append(this.c);
        s.append(", cacheMisses=");
        s.append(this.d);
        s.append(", downloadCount=");
        s.append(this.k);
        s.append(", totalDownloadSize=");
        s.append(this.e);
        s.append(", averageDownloadSize=");
        s.append(this.h);
        s.append(", totalOriginalBitmapSize=");
        s.append(this.f);
        s.append(", totalTransformedBitmapSize=");
        s.append(this.g);
        s.append(", averageOriginalBitmapSize=");
        s.append(this.i);
        s.append(", averageTransformedBitmapSize=");
        s.append(this.j);
        s.append(", originalBitmapCount=");
        s.append(this.l);
        s.append(", transformedBitmapCount=");
        s.append(this.m);
        s.append(", timeStamp=");
        s.append(this.n);
        s.append('}');
        return s.toString();
    }
}
