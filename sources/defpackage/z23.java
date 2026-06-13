package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class z23 {
    private final List<String> categories;
    private final int defaultIndex;

    public z23(List<String> list, int i) {
        kb.f(list, jp.COL_CATEGORIES);
        this.categories = list;
        this.defaultIndex = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ z23 copy$default(z23 z23Var, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = z23Var.categories;
        }
        if ((i2 & 2) != 0) {
            i = z23Var.defaultIndex;
        }
        return z23Var.copy(list, i);
    }

    public final List<String> component1() {
        return this.categories;
    }

    public final int component2() {
        return this.defaultIndex;
    }

    public final z23 copy(List<String> list, int i) {
        kb.f(list, jp.COL_CATEGORIES);
        return new z23(list, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z23)) {
            return false;
        }
        z23 z23Var = (z23) obj;
        return kb.a(this.categories, z23Var.categories) && this.defaultIndex == z23Var.defaultIndex;
    }

    public final List<String> getCategories() {
        return this.categories;
    }

    public final int getDefaultIndex() {
        return this.defaultIndex;
    }

    public int hashCode() {
        return (this.categories.hashCode() * 31) + this.defaultIndex;
    }

    public String toString() {
        StringBuilder sbA = p12.a("SearchCategory(categories=");
        sbA.append(this.categories);
        sbA.append(", defaultIndex=");
        return ui1.a(sbA, this.defaultIndex, ')');
    }
}
