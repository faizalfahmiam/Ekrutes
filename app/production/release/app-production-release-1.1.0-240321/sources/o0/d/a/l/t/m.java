package o0.d.a.l.t;

import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.io.IOException;
import java.util.Objects;
import o0.d.a.l.t.e;

public final class m implements e<ParcelFileDescriptor> {
    public final b a;

    public static final class a implements e.a<ParcelFileDescriptor> {
        @Override // o0.d.a.l.t.e.a
        public Class<ParcelFileDescriptor> a() {
            return ParcelFileDescriptor.class;
        }

        /* Return type fixed from 'o0.d.a.l.t.e' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // o0.d.a.l.t.e.a
        public e<ParcelFileDescriptor> b(ParcelFileDescriptor parcelFileDescriptor) {
            return new m(parcelFileDescriptor);
        }
    }

    public static final class b {
        public final ParcelFileDescriptor a;

        public b(ParcelFileDescriptor parcelFileDescriptor) {
            this.a = parcelFileDescriptor;
        }
    }

    public m(ParcelFileDescriptor parcelFileDescriptor) {
        this.a = new b(parcelFileDescriptor);
    }

    @Override // o0.d.a.l.t.e
    public void b() {
    }

    /* renamed from: c */
    public ParcelFileDescriptor a() {
        b bVar = this.a;
        Objects.requireNonNull(bVar);
        try {
            Os.lseek(bVar.a.getFileDescriptor(), 0, OsConstants.SEEK_SET);
            return bVar.a;
        } catch (ErrnoException e) {
            throw new IOException(e);
        }
    }
}
