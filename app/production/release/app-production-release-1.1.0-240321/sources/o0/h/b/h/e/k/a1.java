package o0.h.b.h.e.k;

import android.os.Looper;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import o0.h.a.b.h.h;

public final class a1 {
    public static final FilenameFilter a = new a();
    public static final ExecutorService b = o0.h.a.c.a.a("awaitEvenIfOnMainThread task continuation executor");

    public class a implements FilenameFilter {
        public boolean accept(File file, String str) {
            return true;
        }
    }

    public class b implements o0.h.a.b.h.a<T, Object> {
        public final /* synthetic */ CountDownLatch a;

        public b(CountDownLatch countDownLatch) {
            this.a = countDownLatch;
        }

        @Override // o0.h.a.b.h.a
        public Object a(h<T> hVar) {
            this.a.countDown();
            return null;
        }
    }

    public static <T> T a(h<T> hVar) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        hVar.f(b, new b(countDownLatch));
        if (Looper.getMainLooper() == Looper.myLooper()) {
            countDownLatch.await(4, TimeUnit.SECONDS);
        } else {
            countDownLatch.await();
        }
        if (hVar.l()) {
            return hVar.i();
        }
        throw new TimeoutException();
    }

    public static int b(File file, FilenameFilter filenameFilter, int i, Comparator<File> comparator) {
        File[] listFiles = file.listFiles(filenameFilter);
        if (listFiles == null) {
            return 0;
        }
        return c(Arrays.asList(listFiles), i, comparator);
    }

    public static int c(List<File> list, int i, Comparator<File> comparator) {
        int size = list.size();
        Collections.sort(list, comparator);
        for (File file : list) {
            if (size <= i) {
                return size;
            }
            d(file);
            size--;
        }
        return size;
    }

    public static void d(File file) {
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                d(file2);
            }
        }
        file.delete();
    }
}
