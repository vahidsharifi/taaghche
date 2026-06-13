package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class x43 {
    private int defaultIndex;
    private ArrayList<bp1> labels;

    /* JADX WARN: Multi-variable type inference failed */
    public x43() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }

    public x43(ArrayList<bp1> arrayList, int i) {
        kb.f(arrayList, jp.COL_LABELS);
        this.labels = arrayList;
        this.defaultIndex = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ x43 copy$default(x43 x43Var, ArrayList arrayList, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            arrayList = x43Var.labels;
        }
        if ((i2 & 2) != 0) {
            i = x43Var.defaultIndex;
        }
        return x43Var.copy(arrayList, i);
    }

    public final ArrayList<bp1> component1() {
        return this.labels;
    }

    public final int component2() {
        return this.defaultIndex;
    }

    public final x43 copy(ArrayList<bp1> arrayList, int i) {
        kb.f(arrayList, jp.COL_LABELS);
        return new x43(arrayList, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x43)) {
            return false;
        }
        x43 x43Var = (x43) obj;
        return kb.a(this.labels, x43Var.labels) && this.defaultIndex == x43Var.defaultIndex;
    }

    public final int getDefaultIndex() {
        return this.defaultIndex;
    }

    public final ArrayList<bp1> getLabels() {
        return this.labels;
    }

    public int hashCode() {
        return (this.labels.hashCode() * 31) + this.defaultIndex;
    }

    public final void setDefaultIndex(int i) {
        this.defaultIndex = i;
    }

    public final void setLabels(ArrayList<bp1> arrayList) {
        kb.f(arrayList, "<set-?>");
        this.labels = arrayList;
    }

    public String toString() {
        StringBuilder sbA = p12.a("SearchResponse(labels=");
        sbA.append(this.labels);
        sbA.append(", defaultIndex=");
        return ui1.a(sbA, this.defaultIndex, ')');
    }

    public /* synthetic */ x43(ArrayList arrayList, int i, int i2, ah0 ah0Var) {
        this((i2 & 1) != 0 ? new ArrayList() : arrayList, (i2 & 2) != 0 ? 0 : i);
    }
}
