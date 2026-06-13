package defpackage;

import com.google.android.gms.internal.auth.zzeq;

/* JADX INFO: loaded from: classes2.dex */
public final class rf4 implements kh4 {
    public static final rf4 a = new rf4();

    @Override // defpackage.kh4
    public final hh4 zzb(Class<?> cls) {
        if (!zzeq.class.isAssignableFrom(cls)) {
            String name = cls.getName();
            throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
        }
        try {
            return (hh4) zzeq.a(cls.asSubclass(zzeq.class)).d(3);
        } catch (Exception e) {
            String name2 = cls.getName();
            throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
        }
    }

    @Override // defpackage.kh4
    public final boolean zzc(Class<?> cls) {
        return zzeq.class.isAssignableFrom(cls);
    }
}
