package defpackage;

import com.google.android.gms.internal.measurement.zzkh;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class vo4 {
    public static final to4 b = new to4();
    public final uo4 a;

    public vo4() {
        ip4 ip4Var;
        ip4[] ip4VarArr = new ip4[2];
        ip4VarArr[0] = tn4.a;
        try {
            ip4Var = (ip4) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            ip4Var = b;
        }
        ip4VarArr[1] = ip4Var;
        uo4 uo4Var = new uo4(ip4VarArr);
        Charset charset = zzkh.a;
        this.a = uo4Var;
    }
}
