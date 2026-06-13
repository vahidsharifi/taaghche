package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kk4 {
    public static final g61 a;

    static {
        if (wj4.e && wj4.d) {
            int i = gd4.a;
        }
        a = new g61();
    }

    public static /* synthetic */ int a(byte[] bArr, int i, int i2) {
        byte b = bArr[i - 1];
        int i3 = i2 - i;
        if (i3 != 0) {
            if (i3 == 1) {
                byte b2 = bArr[i];
                if (b <= -12 && b2 <= -65) {
                    return b ^ (b2 << 8);
                }
            } else {
                if (i3 != 2) {
                    throw new AssertionError();
                }
                byte b3 = bArr[i];
                byte b4 = bArr[i + 1];
                if (b <= -12 && b3 <= -65 && b4 <= -65) {
                    return ((b3 << 8) ^ b) ^ (b4 << 16);
                }
            }
        } else if (b <= -12) {
            return b;
        }
        return -1;
    }

    public static boolean b(byte[] bArr, int i, int i2) {
        return a.d(bArr, i, i2);
    }
}
