package defpackage;

import com.google.android.gms.internal.measurement.zzjz;

/* JADX INFO: loaded from: classes2.dex */
public final class tn4 implements ip4 {
    public static final tn4 a = new tn4();

    @Override // defpackage.ip4
    public final hp4 zzb(Class<?> cls) {
        if (!zzjz.class.isAssignableFrom(cls)) {
            String name = cls.getName();
            throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
        }
        try {
            return (hp4) zzjz.h(cls.asSubclass(zzjz.class)).j(3);
        } catch (Exception e) {
            String name2 = cls.getName();
            throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
        }
    }

    @Override // defpackage.ip4
    public final boolean zzc(Class<?> cls) {
        return zzjz.class.isAssignableFrom(cls);
    }
}
