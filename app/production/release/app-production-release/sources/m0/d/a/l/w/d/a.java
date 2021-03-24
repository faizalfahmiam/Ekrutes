package m0.d.a.l.w.d;

import java.nio.ByteBuffer;
import m0.d.a.l.t.e;

public class a implements e<ByteBuffer> {
    public final ByteBuffer a;

    /* renamed from: m0.d.a.l.w.d.a$a  reason: collision with other inner class name */
    public static class C0042a implements e.a<ByteBuffer> {
        @Override // m0.d.a.l.t.e.a
        public Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }

        /* Return type fixed from 'm0.d.a.l.t.e' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // m0.d.a.l.t.e.a
        public e<ByteBuffer> b(ByteBuffer byteBuffer) {
            return new a(byteBuffer);
        }
    }

    public a(ByteBuffer byteBuffer) {
        this.a = byteBuffer;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // m0.d.a.l.t.e
    public ByteBuffer a() {
        this.a.position(0);
        return this.a;
    }

    @Override // m0.d.a.l.t.e
    public void b() {
    }
}
