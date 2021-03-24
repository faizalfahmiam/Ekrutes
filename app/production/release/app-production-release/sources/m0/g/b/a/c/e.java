package m0.g.b.a.c;

import java.util.ArrayList;
import java.util.List;

public class e extends b {
    public f[] e = new f[0];
    public c f = c.LEFT;
    public EnumC0050e g = EnumC0050e.BOTTOM;
    public d h = d.HORIZONTAL;
    public a i = a.LEFT_TO_RIGHT;
    public b j = b.SQUARE;
    public float k = 8.0f;
    public float l = 3.0f;
    public float m = 6.0f;
    public float n = 5.0f;
    public float o = 3.0f;
    public float p = 0.95f;
    public float q = 0.0f;
    public float r = 0.0f;
    public float s = 0.0f;
    public List<m0.g.b.a.j.b> t = new ArrayList(16);
    public List<Boolean> u = new ArrayList(16);
    public List<m0.g.b.a.j.b> v = new ArrayList(16);

    public enum a {
        LEFT_TO_RIGHT,
        RIGHT_TO_LEFT
    }

    public enum b {
        NONE,
        EMPTY,
        DEFAULT,
        SQUARE,
        CIRCLE,
        LINE
    }

    public enum c {
        LEFT,
        CENTER,
        RIGHT
    }

    public enum d {
        HORIZONTAL,
        VERTICAL
    }

    /* renamed from: m0.g.b.a.c.e$e  reason: collision with other inner class name */
    public enum EnumC0050e {
        TOP,
        CENTER,
        BOTTOM
    }

    public e() {
        this.c = m0.g.b.a.j.e.d(10.0f);
        this.a = m0.g.b.a.j.e.d(5.0f);
        this.b = m0.g.b.a.j.e.d(3.0f);
    }
}
