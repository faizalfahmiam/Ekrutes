package m0.d.a.l.v;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import m0.d.a.l.o;
import m0.d.a.l.t.d;
import m0.d.a.l.v.n;

public final class e<Model, Data> implements n<Model, Data> {
    public final a<Data> a;

    public interface a<Data> {
    }

    public static final class b<Data> implements d<Data> {
        public final String f;
        public final a<Data> g;
        public Data h;

        public b(String str, a<Data> aVar) {
            this.f = str;
            this.g = aVar;
        }

        @Override // m0.d.a.l.t.d
        public Class<Data> a() {
            Objects.requireNonNull((c.a) this.g);
            return InputStream.class;
        }

        @Override // m0.d.a.l.t.d
        public void b() {
            try {
                a<Data> aVar = this.g;
                Data data = this.h;
                Objects.requireNonNull((c.a) aVar);
                data.close();
            } catch (IOException unused) {
            }
        }

        @Override // m0.d.a.l.t.d
        public void cancel() {
        }

        @Override // m0.d.a.l.t.d
        public m0.d.a.l.a e() {
            return m0.d.a.l.a.LOCAL;
        }

        @Override // m0.d.a.l.t.d
        public void f(m0.d.a.e eVar, d.a<? super Data> aVar) {
            try {
                Data data = (Data) ((c.a) this.g).a(this.f);
                this.h = data;
                aVar.d(data);
            } catch (IllegalArgumentException e) {
                aVar.c(e);
            }
        }
    }

    public static final class c<Model> implements o<Model, InputStream> {
        public final a<InputStream> a = new a(this);

        public class a implements a<InputStream> {
            public a(c cVar) {
            }

            public Object a(String str) {
                if (str.startsWith("data:image")) {
                    int indexOf = str.indexOf(44);
                    if (indexOf == -1) {
                        throw new IllegalArgumentException("Missing comma in data URL.");
                    } else if (str.substring(0, indexOf).endsWith(";base64")) {
                        return new ByteArrayInputStream(Base64.decode(str.substring(indexOf + 1), 0));
                    } else {
                        throw new IllegalArgumentException("Not a base64 image data URL.");
                    }
                } else {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
            }
        }

        @Override // m0.d.a.l.v.o
        public n<Model, InputStream> b(r rVar) {
            return new e(this.a);
        }
    }

    public e(a<Data> aVar) {
        this.a = aVar;
    }

    @Override // m0.d.a.l.v.n
    public n.a<Data> a(Model model, int i, int i2, o oVar) {
        return new n.a<>(new m0.d.a.q.d(model), new b(model.toString(), this.a));
    }

    @Override // m0.d.a.l.v.n
    public boolean b(Model model) {
        return model.toString().startsWith("data:image");
    }
}
