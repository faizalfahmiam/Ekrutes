package m0.c;

import android.hardware.Camera;
import java.util.Comparator;

public class f implements Comparator<Camera.Size> {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // java.util.Comparator
    public int compare(Camera.Size size, Camera.Size size2) {
        Camera.Size size3 = size;
        Camera.Size size4 = size2;
        return (size4.height * size4.width) - (size3.height * size3.width);
    }
}
