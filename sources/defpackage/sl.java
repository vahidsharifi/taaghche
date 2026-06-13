package defpackage;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class sl implements ix2<Bitmap, byte[]> {
    public final Bitmap.CompressFormat a = Bitmap.CompressFormat.JPEG;
    public final int b = 100;

    @Override // defpackage.ix2
    @Nullable
    public final xw2<byte[]> a(@NonNull xw2<Bitmap> xw2Var, @NonNull sc2 sc2Var) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        xw2Var.get().compress(this.a, this.b, byteArrayOutputStream);
        xw2Var.recycle();
        return new lt(byteArrayOutputStream.toByteArray());
    }
}
