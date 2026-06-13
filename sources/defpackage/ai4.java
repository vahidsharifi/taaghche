package defpackage;

import com.google.android.gms.internal.auth.zzeq;
import com.google.android.gms.internal.auth.zzev;
import com.google.firebase.messaging.Constants;
import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
public final class ai4 {
    public static final ai4 c = new ai4();
    public final ConcurrentMap<Class<?>, ni4<?>> b = new ConcurrentHashMap();
    public final bh4 a = new bh4();

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final <T> ni4<T> a(Class<T> cls) {
        rh4 rh4Var;
        Class<?> cls2;
        Charset charset = zzev.a;
        if (cls == null) {
            throw new NullPointerException(Constants.FirelogAnalytics.PARAM_MESSAGE_TYPE);
        }
        ni4<T> ni4VarP = (ni4) this.b.get(cls);
        if (ni4VarP == null) {
            bh4 bh4Var = this.a;
            bh4Var.getClass();
            Class<?> cls3 = qi4.a;
            if (!zzeq.class.isAssignableFrom(cls) && (cls2 = qi4.a) != null && !cls2.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            }
            hh4 hh4VarZzb = bh4Var.a.zzb(cls);
            if (hh4VarZzb.zzb()) {
                if (zzeq.class.isAssignableFrom(cls)) {
                    ij4<?, ?> ij4Var = qi4.d;
                    af4<?> af4Var = gf4.a;
                    rh4Var = new rh4(ij4Var, gf4.a, hh4VarZzb.zza());
                } else {
                    ij4<?, ?> ij4Var2 = qi4.b;
                    af4<?> af4Var2 = gf4.b;
                    if (af4Var2 == null) {
                        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                    }
                    rh4Var = new rh4(ij4Var2, af4Var2, hh4VarZzb.zza());
                }
                ni4VarP = rh4Var;
            } else {
                if (zzeq.class.isAssignableFrom(cls)) {
                    if (hh4VarZzb.zzc() == 1) {
                        th4 th4Var = vh4.b;
                        tg4 tg4Var = vg4.b;
                        ij4<?, ?> ij4Var3 = qi4.d;
                        af4<?> af4Var3 = gf4.a;
                        ni4VarP = ph4.p(hh4VarZzb, th4Var, tg4Var, ij4Var3, gf4.a, fh4.b);
                    } else {
                        ni4VarP = ph4.p(hh4VarZzb, vh4.b, vg4.b, qi4.d, null, fh4.b);
                    }
                } else {
                    if (hh4VarZzb.zzc() == 1) {
                        th4 th4Var2 = vh4.a;
                        rg4 rg4Var = vg4.a;
                        ij4<?, ?> ij4Var4 = qi4.b;
                        af4<?> af4Var4 = gf4.b;
                        if (af4Var4 == null) {
                            throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                        }
                        ni4VarP = ph4.p(hh4VarZzb, th4Var2, rg4Var, ij4Var4, af4Var4, fh4.a);
                    } else {
                        ni4VarP = ph4.p(hh4VarZzb, vh4.a, vg4.a, qi4.c, null, fh4.a);
                    }
                }
            }
            ni4<T> ni4Var = (ni4) this.b.putIfAbsent((Class<?>) cls, (ni4<?>) ni4VarP);
            if (ni4Var != null) {
                return ni4Var;
            }
        }
        return ni4VarP;
    }
}
