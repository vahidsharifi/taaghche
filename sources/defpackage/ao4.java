package defpackage;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class ao4 extends gl4 {
    public static final WeakReference<byte[]> c = new WeakReference<>(null);
    public WeakReference<byte[]> b;

    public ao4(byte[] bArr) {
        super(bArr);
        this.b = c;
    }

    @Override // defpackage.gl4
    public final byte[] s0() {
        byte[] bArrT0;
        synchronized (this) {
            bArrT0 = this.b.get();
            if (bArrT0 == null) {
                bArrT0 = t0();
                this.b = new WeakReference<>(bArrT0);
            }
        }
        return bArrT0;
    }

    public abstract byte[] t0();
}
