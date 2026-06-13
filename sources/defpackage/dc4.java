package defpackage;

import com.google.android.gms.internal.clearcut.zzcg;
import com.google.android.gms.internal.clearcut.zzci;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class dc4 implements we4 {
    public static final gc4 b = new gc4();
    public final dd4 a;

    public dc4() {
        dd4 dd4Var;
        dd4[] dd4VarArr = new dd4[2];
        dd4VarArr[0] = x94.a;
        try {
            dd4Var = (dd4) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            dd4Var = b;
        }
        dd4VarArr[1] = dd4Var;
        hc4 hc4Var = new hc4(dd4VarArr);
        Charset charset = zzci.a;
        this.a = hc4Var;
    }

    @Override // defpackage.we4
    public final <T> te4<T> a(Class<T> cls) {
        vd4 vd4Var;
        eb4 eb4Var;
        v84<?> v84Var;
        dg4<?, ?> dg4Var;
        dg4<?, ?> dg4Var2;
        rc4 rc4Var;
        v84<?> v84Var2;
        v84<?> v84Var3;
        dg4<?, ?> dg4Var3;
        Class<?> cls2;
        Class<?> cls3 = xe4.a;
        if (!zzcg.class.isAssignableFrom(cls) && (cls2 = xe4.a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        cd4 cd4VarZzb = this.a.zzb(cls);
        boolean zB = cd4VarZzb.b();
        boolean zIsAssignableFrom = zzcg.class.isAssignableFrom(cls);
        if (zB) {
            if (zIsAssignableFrom) {
                dg4<?, ?> dg4Var4 = xe4.d;
                v84<?> v84Var4 = c94.a;
                return new sd4(dg4Var4, c94.a, cd4VarZzb.c());
            }
            dg4<?, ?> dg4Var5 = xe4.b;
            v84<?> v84Var5 = c94.b;
            if (v84Var5 != null) {
                return new sd4(dg4Var5, v84Var5, cd4VarZzb.c());
            }
            throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
        }
        if (zIsAssignableFrom) {
            if (cd4VarZzb.a() == zzcg.zzg.zzkl) {
                vd4Var = ae4.b;
                eb4Var = eb4.b;
                dg4Var3 = xe4.d;
                v84<?> v84Var6 = c94.a;
                v84Var3 = c94.a;
            } else {
                vd4Var = ae4.b;
                eb4Var = eb4.b;
                v84Var3 = null;
                dg4Var3 = xe4.d;
            }
            dg4Var2 = dg4Var3;
            v84Var2 = v84Var3;
            rc4Var = zc4.b;
        } else {
            if (cd4VarZzb.a() == zzcg.zzg.zzkl) {
                vd4Var = ae4.a;
                eb4Var = eb4.a;
                dg4Var = xe4.b;
                v84Var = c94.b;
                if (v84Var == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
            } else {
                vd4Var = ae4.a;
                eb4Var = eb4.a;
                v84Var = null;
                dg4Var = xe4.c;
            }
            dg4Var2 = dg4Var;
            rc4Var = zc4.a;
            v84Var2 = v84Var;
        }
        return kd4.q(cd4VarZzb, vd4Var, eb4Var, dg4Var2, v84Var2, rc4Var);
    }
}
