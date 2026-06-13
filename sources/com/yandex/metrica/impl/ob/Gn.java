package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class Gn extends Fn<byte[]> {
    public Gn(int i, @NonNull String str, @NonNull Lm lm) {
        super(i, str, lm);
    }

    @Override // com.yandex.metrica.impl.ob.Sn
    @Nullable
    public Object a(@Nullable Object obj) {
        byte[] bArr = (byte[]) obj;
        if (bArr == null || bArr.length <= super.b()) {
            return bArr;
        }
        byte[] bArr2 = new byte[super.b()];
        System.arraycopy(bArr, 0, bArr2, 0, super.b());
        if (this.c.c()) {
            this.c.c("\"%s\" %s exceeded limit of %d bytes", super.a(), bArr, Integer.valueOf(super.b()));
        }
        return bArr2;
    }
}
