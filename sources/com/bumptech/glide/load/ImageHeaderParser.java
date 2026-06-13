package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import defpackage.kd;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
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

        public final boolean a;

        ImageType(boolean z) {
            this.a = z;
        }

        public boolean hasAlpha() {
            return this.a;
        }
    }

    @NonNull
    ImageType a(@NonNull ByteBuffer byteBuffer);

    @NonNull
    ImageType b(@NonNull InputStream inputStream);

    int c(@NonNull InputStream inputStream, @NonNull kd kdVar);
}
