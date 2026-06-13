package defpackage;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import defpackage.bh1;
import defpackage.it;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class dt implements bx2<ByteBuffer, Bitmap> {
    public final jn0 a;

    public dt(jn0 jn0Var) {
        this.a = jn0Var;
    }

    @Override // defpackage.bx2
    public final boolean a(@NonNull ByteBuffer byteBuffer, @NonNull sc2 sc2Var) {
        this.a.getClass();
        return true;
    }

    @Override // defpackage.bx2
    public final xw2<Bitmap> b(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull sc2 sc2Var) {
        AtomicReference<byte[]> atomicReference = it.a;
        it.a aVar = new it.a(byteBuffer);
        jn0 jn0Var = this.a;
        return jn0Var.a(new bh1.a(aVar, jn0Var.d, jn0Var.c), i, i2, sc2Var, jn0.k);
    }
}
