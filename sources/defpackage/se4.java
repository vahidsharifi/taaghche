package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class se4 {
    public int a;
    public final Object b;

    public /* synthetic */ se4(String str) {
        this.b = str;
        this.a = 0;
    }

    public final int a() {
        if ((this.a & 128) != 0) {
            return ((int[]) this.b)[7];
        }
        return 65535;
    }

    public final int b() {
        String str = (String) this.b;
        int i = this.a;
        this.a = i + 1;
        char cCharAt = str.charAt(i);
        if (cCharAt < 55296) {
            return cCharAt;
        }
        int i2 = cCharAt & 8191;
        int i3 = 13;
        while (true) {
            String str2 = (String) this.b;
            int i4 = this.a;
            this.a = i4 + 1;
            char cCharAt2 = str2.charAt(i4);
            if (cCharAt2 < 55296) {
                return i2 | (cCharAt2 << i3);
            }
            i2 |= (cCharAt2 & 8191) << i3;
            i3 += 13;
        }
    }

    public final se4 c(int i, int i2) {
        if (i >= 0) {
            Object obj = this.b;
            if (i < ((int[]) obj).length) {
                this.a = (1 << i) | this.a;
                ((int[]) obj)[i] = i2;
            }
        }
        return this;
    }
}
