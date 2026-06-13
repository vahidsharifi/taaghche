package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zo4 extends bo4 {
    public final char a;

    public zo4(char c) {
        this.a = c;
    }

    public final String toString() {
        int i = this.a;
        char[] cArr = {'\\', 'u', 0, 0, 0, 0};
        for (int i2 = 0; i2 < 4; i2++) {
            cArr[5 - i2] = "0123456789ABCDEF".charAt(i & 15);
            i >>= 4;
        }
        String strCopyValueOf = String.copyValueOf(cArr);
        return th.g(new StringBuilder(String.valueOf(strCopyValueOf).length() + 18), "CharMatcher.is('", strCopyValueOf, "')");
    }

    @Override // com.google.android.gms.internal.common.zzo
    public final boolean zza(char c) {
        return c == this.a;
    }
}
