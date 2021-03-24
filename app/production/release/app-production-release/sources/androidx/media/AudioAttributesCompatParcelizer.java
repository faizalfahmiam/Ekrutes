package androidx.media;

import java.util.Objects;
import s0.z.a;
import s0.z.c;

public final class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(a aVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        c cVar = audioAttributesCompat.a;
        if (aVar.i(1)) {
            cVar = aVar.o();
        }
        audioAttributesCompat.a = (s0.r.a) cVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, a aVar) {
        Objects.requireNonNull(aVar);
        s0.r.a aVar2 = audioAttributesCompat.a;
        aVar.p(1);
        aVar.w(aVar2);
    }
}
