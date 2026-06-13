package defpackage;

import com.google.android.gms.internal.auth.zzdg;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class uc4<T> implements Serializable, zzdg {
    public final T a;

    public uc4(T t) {
        this.a = t;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof uc4)) {
            return false;
        }
        T t = this.a;
        T t2 = ((uc4) obj).a;
        return t == t2 || t.equals(t2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        return th.g(new StringBuilder(strValueOf.length() + 22), "Suppliers.ofInstance(", strValueOf, ")");
    }

    @Override // com.google.android.gms.internal.auth.zzdg
    public final T zza() {
        return this.a;
    }
}
