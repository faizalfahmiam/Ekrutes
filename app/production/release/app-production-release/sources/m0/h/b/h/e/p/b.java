package m0.h.b.h.e.p;

import com.karumi.dexter.BuildConfig;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;

public class b extends FileOutputStream {
    public static final FilenameFilter i = new a();
    public final String f;
    public File g;
    public boolean h = false;

    public class a implements FilenameFilter {
        public boolean accept(File file, String str) {
            return str.endsWith(".cls_temp");
        }
    }

    public b(File file, String str) {
        super(new File(file, m0.b.a.a.a.h(str, ".cls_temp")));
        StringBuilder sb = new StringBuilder();
        sb.append(file);
        String l = m0.b.a.a.a.l(sb, File.separator, str);
        this.f = l;
        this.g = new File(m0.b.a.a.a.h(l, ".cls_temp"));
    }

    public void a() {
        if (!this.h) {
            this.h = true;
            flush();
            super.close();
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.io.FileOutputStream, java.lang.AutoCloseable
    public synchronized void close() {
        if (!this.h) {
            this.h = true;
            flush();
            super.close();
            File file = new File(this.f + ".cls");
            if (this.g.renameTo(file)) {
                this.g = null;
                return;
            }
            String str = BuildConfig.FLAVOR;
            if (file.exists()) {
                str = " (target already exists)";
            } else if (!this.g.exists()) {
                str = " (source does not exist)";
            }
            throw new IOException("Could not rename temp file: " + this.g + " -> " + file + str);
        }
    }
}
