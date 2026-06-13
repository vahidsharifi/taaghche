package defpackage;

import com.google.android.gms.internal.places.c;
import com.google.android.gms.internal.places.d;
import com.google.android.gms.internal.places.zzbc;
import com.google.android.gms.internal.places.zzbd;
import com.google.firebase.messaging.Constants;
import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
public final class xa4 {
    public static final xa4 c = new xa4();
    public final ConcurrentMap<Class<?>, sb4<?>> b = new ConcurrentHashMap();
    public final b94 a = new b94();

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final <T> sb4<T> a(Class<T> cls) {
        sb4<T> sb4VarT;
        c cVar;
        Class<?> cls2;
        Charset charset = zzbd.a;
        if (cls == null) {
            throw new NullPointerException(Constants.FirelogAnalytics.PARAM_MESSAGE_TYPE);
        }
        sb4<T> sb4Var = (sb4) this.b.get(cls);
        if (sb4Var != null) {
            return sb4Var;
        }
        b94 b94Var = this.a;
        b94Var.getClass();
        Class<?> cls3 = zb4.a;
        if (!zzbc.class.isAssignableFrom(cls) && (cls2 = zb4.a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        da4 da4VarZzc = b94Var.a.zzc(cls);
        if (da4VarZzc.a()) {
            if (zzbc.class.isAssignableFrom(cls)) {
                md4<?, ?> md4Var = zb4.d;
                k64<?> k64Var = o64.a;
                cVar = new c(md4Var, o64.a, da4VarZzc.b());
            } else {
                md4<?, ?> md4Var2 = zb4.b;
                k64<?> k64Var2 = o64.b;
                if (k64Var2 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                cVar = new c(md4Var2, k64Var2, da4VarZzc.b());
            }
            sb4VarT = cVar;
        } else {
            if (zzbc.class.isAssignableFrom(cls)) {
                if (da4VarZzc.c() == zzbc.zze.zzit) {
                    d dVar = ua4.b;
                    y84 y84Var = w84.b;
                    md4<?, ?> md4Var3 = zb4.d;
                    k64<?> k64Var3 = o64.a;
                    sb4VarT = ia4.t(da4VarZzc, dVar, y84Var, md4Var3, o64.a, y94.b);
                } else {
                    sb4VarT = ia4.t(da4VarZzc, ua4.b, w84.b, zb4.d, null, y94.b);
                }
            } else {
                if (da4VarZzc.c() == zzbc.zze.zzit) {
                    na4 na4Var = ua4.a;
                    z84 z84Var = w84.a;
                    md4<?, ?> md4Var4 = zb4.b;
                    k64<?> k64Var4 = o64.b;
                    if (k64Var4 == null) {
                        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                    }
                    sb4VarT = ia4.t(da4VarZzc, na4Var, z84Var, md4Var4, k64Var4, y94.a);
                } else {
                    sb4VarT = ia4.t(da4VarZzc, ua4.a, w84.a, zb4.c, null, y94.a);
                }
            }
        }
        sb4<T> sb4Var2 = (sb4) this.b.putIfAbsent((Class<?>) cls, (sb4<?>) sb4VarT);
        return sb4Var2 != null ? sb4Var2 : sb4VarT;
    }

    public final <T> sb4<T> b(T t) {
        return a(t.getClass());
    }
}
