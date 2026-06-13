package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.g;
import defpackage.i22;

/* JADX INFO: loaded from: classes.dex */
public final class zx1 extends xx1<fo1, xw2<?>> implements i22 {
    public i22.a d;

    public zx1(long j) {
        super(j);
    }

    @Override // defpackage.xx1
    public final int b(@Nullable xw2<?> xw2Var) {
        xw2<?> xw2Var2 = xw2Var;
        if (xw2Var2 == null) {
            return 1;
        }
        return xw2Var2.getSize();
    }

    @Override // defpackage.xx1
    public final void c(@NonNull fo1 fo1Var, @Nullable xw2<?> xw2Var) {
        xw2<?> xw2Var2 = xw2Var;
        i22.a aVar = this.d;
        if (aVar == null || xw2Var2 == null) {
            return;
        }
        ((g) aVar).e.a(xw2Var2, true);
    }
}
