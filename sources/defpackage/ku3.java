package defpackage;

import butterknife.internal.ListenerClass;
import butterknife.internal.ListenerMethod;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ku3 {
    public final int a;
    public final Set<wt3> b = new LinkedHashSet();
    public final Map<ListenerClass, Map<ListenerMethod, yt1>> c = new LinkedHashMap();

    public ku3(int i) {
        this.a = i;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.LinkedHashMap, java.util.Map<butterknife.internal.ListenerClass, java.util.Map<butterknife.internal.ListenerMethod, yt1>>] */
    public final List<ol> a() {
        ArrayList arrayList = new ArrayList();
        for (wt3 wt3Var : this.b) {
            if (wt3Var.c) {
                arrayList.add(wt3Var);
            }
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            for (yt1 yt1Var : ((Map) it.next()).values()) {
                if (yt1Var.c) {
                    arrayList.add(yt1Var);
                }
            }
        }
        return arrayList;
    }
}
