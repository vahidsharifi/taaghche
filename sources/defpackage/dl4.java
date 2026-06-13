package defpackage;

import com.google.android.gms.internal.measurement.zzhz;

/* JADX INFO: loaded from: classes2.dex */
public final class dl4<T> extends zzhz<T> {
    public static final dl4<Object> a = new dl4<>();

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return 2040732332;
    }

    public final String toString() {
        return "Optional.absent()";
    }

    @Override // com.google.android.gms.internal.measurement.zzhz
    public final T zza() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // com.google.android.gms.internal.measurement.zzhz
    public final boolean zzb() {
        return false;
    }
}
