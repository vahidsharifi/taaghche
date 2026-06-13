package defpackage;

import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class qf1 {
    public final int a;
    public final String b;
    public final Map<String, String> c;

    public qf1(int i, @NonNull String str, @NonNull Map<String, String> map) {
        this.b = str;
        this.a = i;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qf1.class != obj.getClass()) {
            return false;
        }
        qf1 qf1Var = (qf1) obj;
        return this.a == qf1Var.a && this.b.equals(qf1Var.b) && this.c.equals(qf1Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + i0.a(this.b, this.a * 31, 31);
    }
}
