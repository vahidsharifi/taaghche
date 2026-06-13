package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class fp2 {
    private final List<cp2> items;

    public fp2(List<cp2> list) {
        kb.f(list, FirebaseAnalytics.Param.ITEMS);
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ fp2 copy$default(fp2 fp2Var, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = fp2Var.items;
        }
        return fp2Var.copy(list);
    }

    public final List<cp2> component1() {
        return this.items;
    }

    public final fp2 copy(List<cp2> list) {
        kb.f(list, FirebaseAnalytics.Param.ITEMS);
        return new fp2(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fp2) && kb.a(this.items, ((fp2) obj).items);
    }

    public final List<cp2> getItems() {
        return this.items;
    }

    public int hashCode() {
        return this.items.hashCode();
    }

    public String toString() {
        StringBuilder sbA = p12.a("ReadingDeskUpdateBody(items=");
        sbA.append(this.items);
        sbA.append(')');
        return sbA.toString();
    }
}
