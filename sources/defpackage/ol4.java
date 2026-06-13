package defpackage;

import com.google.android.gms.internal.measurement.zzhz;

/* JADX INFO: loaded from: classes2.dex */
public final class ol4<T> extends zzhz<T> {
    public final T a;

    public ol4(T t) {
        this.a = t;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ol4) {
            return this.a.equals(((ol4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        return th.g(new StringBuilder(strValueOf.length() + 13), "Optional.of(", strValueOf, ")");
    }

    @Override // com.google.android.gms.internal.measurement.zzhz
    public final T zza() {
        return this.a;
    }

    @Override // com.google.android.gms.internal.measurement.zzhz
    public final boolean zzb() {
        return true;
    }
}
