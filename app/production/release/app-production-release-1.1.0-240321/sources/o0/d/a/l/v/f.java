package o0.d.a.l.v;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import o0.d.a.l.o;
import o0.d.a.l.t.d;
import o0.d.a.l.v.n;

public class f<Data> implements n<File, Data> {
    public final d<Data> a;

    public static class a<Data> implements o<File, Data> {
        public final d<Data> a;

        public a(d<Data> dVar) {
            this.a = dVar;
        }

        @Override // o0.d.a.l.v.o
        public final n<File, Data> b(r rVar) {
            return new f(this.a);
        }
    }

    public static class b extends a<ParcelFileDescriptor> {

        public class a implements d<ParcelFileDescriptor> {
            @Override // o0.d.a.l.v.f.d
            public Class<ParcelFileDescriptor> a() {
                return ParcelFileDescriptor.class;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // o0.d.a.l.v.f.d
            public ParcelFileDescriptor b(File file) {
                return ParcelFileDescriptor.open(file, 268435456);
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // o0.d.a.l.v.f.d
            public void c(ParcelFileDescriptor parcelFileDescriptor) {
                parcelFileDescriptor.close();
            }
        }

        public b() {
            super(new a());
        }
    }

    public static final class c<Data> implements o0.d.a.l.t.d<Data> {
        public final File f;
        public final d<Data> g;
        public Data h;

        public c(File file, d<Data> dVar) {
            this.f = file;
            this.g = dVar;
        }

        @Override // o0.d.a.l.t.d
        public Class<Data> a() {
            return this.g.a();
        }

        @Override // o0.d.a.l.t.d
        public void b() {
            Data data = this.h;
            if (data != null) {
                try {
                    this.g.c(data);
                } catch (IOException unused) {
                }
            }
        }

        @Override // o0.d.a.l.t.d
        public void cancel() {
        }

        @Override // o0.d.a.l.t.d
        public o0.d.a.l.a e() {
            return o0.d.a.l.a.LOCAL;
        }

        @Override // o0.d.a.l.t.d
        public void f(o0.d.a.e eVar, d.a<? super Data> aVar) {
            try {
                Data b = this.g.b(this.f);
                this.h = b;
                aVar.d(b);
            } catch (FileNotFoundException e) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e);
                }
                aVar.c(e);
            }
        }
    }

    public interface d<Data> {
        Class<Data> a();

        Data b(File file);

        void c(Data data);
    }

    public static class e extends a<InputStream> {

        public class a implements d<InputStream> {
            @Override // o0.d.a.l.v.f.d
            public Class<InputStream> a() {
                return InputStream.class;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // o0.d.a.l.v.f.d
            public InputStream b(File file) {
                return new FileInputStream(file);
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // o0.d.a.l.v.f.d
            public void c(InputStream inputStream) {
                inputStream.close();
            }
        }

        public e() {
            super(new a());
        }
    }

    public f(d<Data> dVar) {
        this.a = dVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, o0.d.a.l.o] */
    @Override // o0.d.a.l.v.n
    public n.a a(File file, int i, int i2, o oVar) {
        File file2 = file;
        return new n.a(new o0.d.a.q.d(file2), new c(file2, this.a));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // o0.d.a.l.v.n
    public /* bridge */ /* synthetic */ boolean b(File file) {
        return true;
    }
}
