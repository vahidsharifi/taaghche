package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class rm4 extends gl4 {
    public final byte[] b;

    public rm4(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.b = bArr;
    }

    @Override // defpackage.gl4
    public final byte[] s0() {
        return this.b;
    }
}
