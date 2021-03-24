package androidx.media;

import android.media.AudioAttributes;
import java.util.Objects;
import u0.r.b;
import u0.z.a;

public final class AudioAttributesImplApi21Parcelizer {
    public static b read(a aVar) {
        b bVar = new b();
        bVar.a = (AudioAttributes) aVar.m(bVar.a, 1);
        bVar.b = aVar.k(bVar.b, 2);
        return bVar;
    }

    public static void write(b bVar, a aVar) {
        Objects.requireNonNull(aVar);
        AudioAttributes audioAttributes = bVar.a;
        aVar.p(1);
        aVar.u(audioAttributes);
        int i = bVar.b;
        aVar.p(2);
        aVar.t(i);
    }
}
