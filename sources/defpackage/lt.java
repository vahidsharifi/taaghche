package defpackage;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class lt implements xw2<byte[]> {
    public final byte[] a;

    public lt(byte[] bArr) {
        jk2.f(bArr);
        this.a = bArr;
    }

    @Override // defpackage.xw2
    @NonNull
    public final Class<byte[]> c() {
        return byte[].class;
    }

    @Override // defpackage.xw2
    @NonNull
    public final byte[] get() {
        return this.a;
    }

    @Override // defpackage.xw2
    public final int getSize() {
        return this.a.length;
    }

    @Override // defpackage.xw2
    public final void recycle() {
    }
}
