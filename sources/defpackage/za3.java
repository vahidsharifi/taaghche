package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class za3 {
    private final ArrayList<ab3> items;

    public za3(ArrayList<ab3> arrayList) {
        kb.f(arrayList, FirebaseAnalytics.Param.ITEMS);
        this.items = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ za3 copy$default(za3 za3Var, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            arrayList = za3Var.items;
        }
        return za3Var.copy(arrayList);
    }

    public final ArrayList<ab3> component1() {
        return this.items;
    }

    public final za3 copy(ArrayList<ab3> arrayList) {
        kb.f(arrayList, FirebaseAnalytics.Param.ITEMS);
        return new za3(arrayList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof za3) && kb.a(this.items, ((za3) obj).items);
    }

    public final ArrayList<ab3> getItems() {
        return this.items;
    }

    public int hashCode() {
        return this.items.hashCode();
    }

    public String toString() {
        StringBuilder sbA = p12.a("ShortcutData(items=");
        sbA.append(this.items);
        sbA.append(')');
        return sbA.toString();
    }
}
