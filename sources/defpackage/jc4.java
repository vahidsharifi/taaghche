package defpackage;

import com.google.android.gms.internal.auth.zzde;

/* JADX INFO: loaded from: classes2.dex */
public final class jc4<T> extends zzde<T> {
    public final T a;

    public jc4(T t) {
        this.a = t;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jc4) {
            return this.a.equals(((jc4) obj).a);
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

    @Override // com.google.android.gms.internal.auth.zzde
    public final T zza() {
        return this.a;
    }

    @Override // com.google.android.gms.internal.auth.zzde
    public final boolean zzb() {
        return true;
    }
}
