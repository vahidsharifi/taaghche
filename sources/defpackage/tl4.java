package defpackage;

import com.google.android.gms.internal.measurement.zzib;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class tl4<T> implements Serializable, zzib {
    public final T a;

    public tl4(T t) {
        this.a = t;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof tl4)) {
            return false;
        }
        T t = this.a;
        T t2 = ((tl4) obj).a;
        return t == t2 || t.equals(t2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        return th.g(new StringBuilder(strValueOf.length() + 22), "Suppliers.ofInstance(", strValueOf, ")");
    }

    @Override // com.google.android.gms.internal.measurement.zzib
    public final T zza() {
        return this.a;
    }
}
