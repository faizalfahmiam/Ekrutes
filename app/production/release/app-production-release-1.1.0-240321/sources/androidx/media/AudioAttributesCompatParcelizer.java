package androidx.media;

import java.util.Objects;
import u0.z.a;

public final class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(a aVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        Object obj = audioAttributesCompat.a;
        if (aVar.i(1)) {
            obj = aVar.o();
        }
        audioAttributesCompat.a = (u0.r.a) obj;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, a aVar) {
        Objects.requireNonNull(aVar);
        u0.r.a aVar2 = audioAttributesCompat.a;
        aVar.p(1);
        aVar.w(aVar2);
    }
}
