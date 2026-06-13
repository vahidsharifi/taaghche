package defpackage;

import com.google.android.gms.internal.clearcut.zzcg;

/* JADX INFO: loaded from: classes2.dex */
public final class x94 implements dd4 {
    public static final x94 a = new x94();

    @Override // defpackage.dd4
    public final boolean zza(Class<?> cls) {
        return zzcg.class.isAssignableFrom(cls);
    }

    @Override // defpackage.dd4
    public final cd4 zzb(Class<?> cls) {
        if (!zzcg.class.isAssignableFrom(cls)) {
            String name = cls.getName();
            throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
        }
        try {
            return (cd4) zzcg.f(cls.asSubclass(zzcg.class)).c(zzcg.zzg.zzkf, null);
        } catch (Exception e) {
            String name2 = cls.getName();
            throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
        }
    }
}
