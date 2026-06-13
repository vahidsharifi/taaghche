package defpackage;

import com.google.protobuf.b0;

/* JADX INFO: loaded from: classes2.dex */
public final class to2 implements t22 {
    public final b0 a;
    public final String b;
    public final Object[] c;
    public final int d;

    public to2(b0 b0Var, String str, Object[] objArr) {
        this.a = b0Var;
        this.b = str;
        this.c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 < 55296) {
                this.d = i | (cCharAt2 << i2);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }

    @Override // defpackage.t22
    public final boolean a() {
        return (this.d & 2) == 2;
    }

    @Override // defpackage.t22
    public final b0 b() {
        return this.a;
    }

    @Override // defpackage.t22
    public final int c() {
        return (this.d & 1) == 1 ? 1 : 2;
    }
}
