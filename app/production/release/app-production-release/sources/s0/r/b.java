package s0.r;

import android.annotation.TargetApi;
import android.media.AudioAttributes;
import m0.b.a.a.a;

@TargetApi(21)
public class b implements a {
    public AudioAttributes a;
    public int b = -1;

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        return this.a.equals(((b) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        StringBuilder s = a.s("AudioAttributesCompat: audioattributes=");
        s.append(this.a);
        return s.toString();
    }
}
