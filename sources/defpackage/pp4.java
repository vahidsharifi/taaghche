package defpackage;

import com.google.android.gms.internal.measurement.zzjz;
import com.google.android.gms.internal.measurement.zzkh;
import com.google.firebase.messaging.Constants;
import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
public final class pp4 {
    public static final pp4 c = new pp4();
    public final ConcurrentMap<Class<?>, sp4<?>> b = new ConcurrentHashMap();
    public final vo4 a = new vo4();

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final <T> sp4<T> a(Class<T> cls) {
        lp4 lp4Var;
        Class<?> cls2;
        Charset charset = zzkh.a;
        if (cls == null) {
            throw new NullPointerException(Constants.FirelogAnalytics.PARAM_MESSAGE_TYPE);
        }
        sp4<T> sp4VarW = (sp4) this.b.get(cls);
        if (sp4VarW == null) {
            vo4 vo4Var = this.a;
            vo4Var.getClass();
            Class<?> cls3 = tp4.a;
            if (!zzjz.class.isAssignableFrom(cls) && (cls2 = tp4.a) != null && !cls2.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            }
            hp4 hp4VarZzb = vo4Var.a.zzb(cls);
            if (hp4VarZzb.zzb()) {
                if (zzjz.class.isAssignableFrom(cls)) {
                    lq4<?, ?> lq4Var = tp4.d;
                    jn4<?> jn4Var = ln4.a;
                    lp4Var = new lp4(lq4Var, ln4.a, hp4VarZzb.zza());
                } else {
                    lq4<?, ?> lq4Var2 = tp4.b;
                    jn4<?> jn4Var2 = ln4.b;
                    if (jn4Var2 == null) {
                        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                    }
                    lp4Var = new lp4(lq4Var2, jn4Var2, hp4VarZzb.zza());
                }
                sp4VarW = lp4Var;
            } else {
                if (zzjz.class.isAssignableFrom(cls)) {
                    if (hp4VarZzb.zzc() == 1) {
                        mp4 mp4Var = np4.b;
                        no4 no4Var = po4.b;
                        lq4<?, ?> lq4Var3 = tp4.d;
                        jn4<?> jn4Var3 = ln4.a;
                        sp4VarW = kp4.w(hp4VarZzb, mp4Var, no4Var, lq4Var3, ln4.a, gp4.b);
                    } else {
                        sp4VarW = kp4.w(hp4VarZzb, np4.b, po4.b, tp4.d, null, gp4.b);
                    }
                } else {
                    if (hp4VarZzb.zzc() == 1) {
                        mp4 mp4Var2 = np4.a;
                        lo4 lo4Var = po4.a;
                        lq4<?, ?> lq4Var4 = tp4.b;
                        jn4<?> jn4Var4 = ln4.b;
                        if (jn4Var4 == null) {
                            throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                        }
                        sp4VarW = kp4.w(hp4VarZzb, mp4Var2, lo4Var, lq4Var4, jn4Var4, gp4.a);
                    } else {
                        sp4VarW = kp4.w(hp4VarZzb, np4.a, po4.a, tp4.c, null, gp4.a);
                    }
                }
            }
            sp4<T> sp4Var = (sp4) this.b.putIfAbsent((Class<?>) cls, (sp4<?>) sp4VarW);
            if (sp4Var != null) {
                return sp4Var;
            }
        }
        return sp4VarW;
    }
}
