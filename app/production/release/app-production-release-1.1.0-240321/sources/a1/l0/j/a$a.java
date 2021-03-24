package a1.l0.j;

import b1.x;
import b1.z;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import p0.a.a.a.u0.m.o1.c;
import p0.z.c.i;

public final class a$a implements b {
    @Override // a1.l0.j.b
    public void a(File file) {
        if (file == null) {
            i.f("file");
            throw null;
        } else if (!file.delete() && file.exists()) {
            throw new IOException("failed to delete " + file);
        }
    }

    @Override // a1.l0.j.b
    public z b(File file) {
        if (file != null) {
            return c.l0(new FileInputStream(file));
        }
        i.f("file");
        throw null;
    }

    @Override // a1.l0.j.b
    public x c(File file) {
        if (file != null) {
            try {
                return c.k0(file, false, 1);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return c.k0(file, false, 1);
            }
        } else {
            i.f("file");
            throw null;
        }
    }

    @Override // a1.l0.j.b
    public void d(File file) {
        if (file != null) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    i.b(file2, "file");
                    if (file2.isDirectory()) {
                        d(file2);
                    }
                    if (!file2.delete()) {
                        throw new IOException("failed to delete " + file2);
                    }
                }
                return;
            }
            throw new IOException("not a readable directory: " + file);
        }
        i.f("directory");
        throw null;
    }

    @Override // a1.l0.j.b
    public x e(File file) {
        if (file != null) {
            try {
                return c.f(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return c.f(file);
            }
        } else {
            i.f("file");
            throw null;
        }
    }

    @Override // a1.l0.j.b
    public boolean f(File file) {
        if (file != null) {
            return file.exists();
        }
        i.f("file");
        throw null;
    }

    @Override // a1.l0.j.b
    public void g(File file, File file2) {
        if (file == null) {
            i.f("from");
            throw null;
        } else if (file2 != null) {
            a(file2);
            if (!file.renameTo(file2)) {
                throw new IOException("failed to rename " + file + " to " + file2);
            }
        } else {
            i.f("to");
            throw null;
        }
    }

    @Override // a1.l0.j.b
    public long h(File file) {
        if (file != null) {
            return file.length();
        }
        i.f("file");
        throw null;
    }
}
