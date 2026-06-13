package defpackage;

import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import defpackage.bh1;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(21)
public final class ye2 implements bx2<ParcelFileDescriptor, Bitmap> {
    public final jn0 a;

    public ye2(jn0 jn0Var) {
        this.a = jn0Var;
    }

    @Override // defpackage.bx2
    public final boolean a(@NonNull ParcelFileDescriptor parcelFileDescriptor, @NonNull sc2 sc2Var) {
        this.a.getClass();
        return ParcelFileDescriptorRewinder.c();
    }

    @Override // defpackage.bx2
    @Nullable
    public final xw2<Bitmap> b(@NonNull ParcelFileDescriptor parcelFileDescriptor, int i, int i2, @NonNull sc2 sc2Var) {
        jn0 jn0Var = this.a;
        return jn0Var.a(new bh1.b(parcelFileDescriptor, jn0Var.d, jn0Var.c), i, i2, sc2Var, jn0.k);
    }
}
