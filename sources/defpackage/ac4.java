package defpackage;

import com.google.android.gms.internal.auth.zzde;

/* JADX INFO: loaded from: classes2.dex */
public final class ac4<T> extends zzde<T> {
    public static final ac4<Object> a = new ac4<>();

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return 2040732332;
    }

    public final String toString() {
        return "Optional.absent()";
    }

    @Override // com.google.android.gms.internal.auth.zzde
    public final T zza() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // com.google.android.gms.internal.auth.zzde
    public final boolean zzb() {
        return false;
    }
}
