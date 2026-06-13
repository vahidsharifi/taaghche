package defpackage;

import com.google.android.gms.internal.places.zzbd;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class b94 {
    public static final r94 b = new r94();
    public final ba4 a;

    public b94() {
        ba4 ba4Var;
        ba4[] ba4VarArr = new ba4[2];
        ba4VarArr[0] = t74.a;
        try {
            ba4Var = (ba4) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            ba4Var = b;
        }
        ba4VarArr[1] = ba4Var;
        f94 f94Var = new f94(ba4VarArr);
        Charset charset = zzbd.a;
        this.a = f94Var;
    }
}
