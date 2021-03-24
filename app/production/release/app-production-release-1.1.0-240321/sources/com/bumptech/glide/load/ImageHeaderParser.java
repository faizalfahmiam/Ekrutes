package com.bumptech.glide.load;

import java.io.InputStream;
import java.nio.ByteBuffer;
import o0.d.a.l.u.c0.b;

public interface ImageHeaderParser {

    public enum ImageType {
        GIF(true),
        JPEG(false),
        RAW(false),
        PNG_A(true),
        PNG(false),
        WEBP_A(true),
        WEBP(false),
        UNKNOWN(false);
        
        public final boolean f;

        /* access modifiers changed from: public */
        ImageType(boolean z) {
            this.f = z;
        }

        public boolean hasAlpha() {
            return this.f;
        }
    }

    ImageType a(ByteBuffer byteBuffer);

    int b(InputStream inputStream, b bVar);

    ImageType c(InputStream inputStream);
}
