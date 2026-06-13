package androidx.core.graphics;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import androidx.annotation.RequiresApi;
import defpackage.jq3;
import defpackage.kb;
import defpackage.o41;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ClassVerificationFailure"})
public final class ImageDecoderKt {
    @RequiresApi(28)
    public static final Bitmap decodeBitmap(ImageDecoder.Source source, final o41<? super ImageDecoder, ? super ImageDecoder.ImageInfo, ? super ImageDecoder.Source, jq3> o41Var) throws IOException {
        kb.f(source, "<this>");
        kb.f(o41Var, "action");
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new ImageDecoder.OnHeaderDecodedListener() { // from class: androidx.core.graphics.ImageDecoderKt.decodeBitmap.1
            @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
            public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source2) {
                kb.f(imageDecoder, "decoder");
                kb.f(imageInfo, "info");
                kb.f(source2, "source");
                o41Var.invoke(imageDecoder, imageInfo, source2);
            }
        });
        kb.e(bitmapDecodeBitmap, "crossinline action: Imag…ction(info, source)\n    }");
        return bitmapDecodeBitmap;
    }

    @RequiresApi(28)
    public static final Drawable decodeDrawable(ImageDecoder.Source source, final o41<? super ImageDecoder, ? super ImageDecoder.ImageInfo, ? super ImageDecoder.Source, jq3> o41Var) throws IOException {
        kb.f(source, "<this>");
        kb.f(o41Var, "action");
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new ImageDecoder.OnHeaderDecodedListener() { // from class: androidx.core.graphics.ImageDecoderKt.decodeDrawable.1
            @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
            public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source2) {
                kb.f(imageDecoder, "decoder");
                kb.f(imageInfo, "info");
                kb.f(source2, "source");
                o41Var.invoke(imageDecoder, imageInfo, source2);
            }
        });
        kb.e(drawableDecodeDrawable, "crossinline action: Imag…ction(info, source)\n    }");
        return drawableDecodeDrawable;
    }
}
