package p0.a.a.a.u0.h;

import java.io.IOException;
import java.io.InputStream;
import p0.a.a.a.u0.h.a;
import p0.a.a.a.u0.h.p;

public abstract class b<MessageType extends p> implements r<MessageType> {
    static {
        f fVar = f.b;
    }

    public final MessageType b(MessageType messagetype) {
        v vVar;
        if (messagetype == null || messagetype.k()) {
            return messagetype;
        }
        if (messagetype instanceof a) {
            a aVar = (a) messagetype;
            vVar = new v();
        } else {
            vVar = new v();
        }
        j jVar = new j(vVar.getMessage());
        jVar.f = messagetype;
        throw jVar;
    }

    public Object c(InputStream inputStream, f fVar) {
        MessageType messagetype;
        try {
            int read = inputStream.read();
            if (read == -1) {
                messagetype = null;
            } else {
                if ((read & 128) != 0) {
                    read &= 127;
                    int i = 7;
                    while (true) {
                        if (i < 32) {
                            int read2 = inputStream.read();
                            if (read2 != -1) {
                                read |= (read2 & 127) << i;
                                if ((read2 & 128) == 0) {
                                    break;
                                }
                                i += 7;
                            } else {
                                throw j.d();
                            }
                        } else {
                            while (i < 64) {
                                int read3 = inputStream.read();
                                if (read3 == -1) {
                                    throw j.d();
                                } else if ((read3 & 128) != 0) {
                                    i += 7;
                                }
                            }
                            throw new j("CodedInputStream encountered a malformed varint.");
                        }
                    }
                }
                messagetype = d(new a.AbstractC0180a.C0181a(inputStream, read), fVar);
            }
            b(messagetype);
            return messagetype;
        } catch (IOException e) {
            throw new j(e.getMessage());
        }
    }

    public MessageType d(InputStream inputStream, f fVar) {
        d dVar = new d(inputStream);
        MessageType messagetype = (MessageType) ((p) a(dVar, fVar));
        try {
            dVar.a(0);
            return messagetype;
        } catch (j e) {
            e.f = messagetype;
            throw e;
        }
    }
}
