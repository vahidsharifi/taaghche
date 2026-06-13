package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class y43 {
    public static final z23 toSearchCategory(x43 x43Var, int i) {
        kb.f(x43Var, "<this>");
        ArrayList<bp1> labels = x43Var.getLabels();
        ArrayList arrayList = new ArrayList(g50.s(labels, 10));
        Iterator<T> it = labels.iterator();
        while (it.hasNext()) {
            arrayList.add(((bp1) it.next()).getText());
        }
        return new z23(arrayList, i);
    }
}
