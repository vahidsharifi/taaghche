package defpackage;

import com.google.android.gms.internal.auth.zzev;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class bh4 {
    public static final zg4 b = new zg4();
    public final ah4 a;

    public bh4() {
        kh4 kh4Var;
        kh4[] kh4VarArr = new kh4[2];
        kh4VarArr[0] = rf4.a;
        try {
            kh4Var = (kh4) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            kh4Var = b;
        }
        kh4VarArr[1] = kh4Var;
        ah4 ah4Var = new ah4(kh4VarArr);
        Charset charset = zzev.a;
        this.a = ah4Var;
    }
}
