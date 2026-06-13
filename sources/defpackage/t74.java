package defpackage;

import com.google.android.gms.internal.places.zzbc;

/* JADX INFO: loaded from: classes2.dex */
public final class t74 implements ba4 {
    public static final t74 a = new t74();

    @Override // defpackage.ba4
    public final boolean zzb(Class<?> cls) {
        return zzbc.class.isAssignableFrom(cls);
    }

    @Override // defpackage.ba4
    public final da4 zzc(Class<?> cls) {
        if (!zzbc.class.isAssignableFrom(cls)) {
            String name = cls.getName();
            throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
        }
        try {
            return (da4) zzbc.g(cls.asSubclass(zzbc.class)).c(zzbc.zze.zzin);
        } catch (Exception e) {
            String name2 = cls.getName();
            throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
        }
    }
}
