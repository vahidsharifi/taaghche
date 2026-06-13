package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.e61;

/* JADX INFO: loaded from: classes.dex */
public final class d61 implements e61.a {
    public final yl a;

    @Nullable
    public final kd b;

    public d61(yl ylVar, @Nullable kd kdVar) {
        this.a = ylVar;
        this.b = kdVar;
    }

    @NonNull
    public final byte[] a(int i) {
        kd kdVar = this.b;
        return kdVar == null ? new byte[i] : (byte[]) kdVar.f(i, byte[].class);
    }
}
