package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class ka implements Runnable {
    public final /* synthetic */ Collection a;
    public final /* synthetic */ Collection b;
    public final /* synthetic */ boolean c = true;
    public final /* synthetic */ la d;

    public ka(la laVar, Collection collection, Collection collection2) {
        this.d = laVar;
        this.a = collection;
        this.b = collection2;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList, java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList, java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList, java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList, java.util.List<java.lang.String>] */
    @Override // java.lang.Runnable
    public final void run() {
        la laVar = this.d;
        Collection<ra> collection = this.a;
        Collection<ra> collection2 = this.b;
        boolean z = this.c;
        laVar.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            ((ra) it.next()).e();
        }
        boolean zD = laVar.d();
        for (ra raVar : collection2) {
            Map<String, jv1> mapD = raVar.d();
            if (mapD != null) {
                for (Map.Entry<String, jv1> entry : mapD.entrySet()) {
                    laVar.i.a(entry.getKey(), entry.getValue());
                }
            }
            if (!zD && raVar.h()) {
                raVar.f();
            }
            if (z) {
                raVar.g(laVar.a, laVar.j, laVar.c, laVar.d, true);
            } else {
                raVar.g(laVar.a, laVar.j, null, null, false);
            }
        }
        if (z) {
            for (ra raVar2 : collection) {
                ?? r5 = laVar.f;
                raVar2.c();
                r5.add("Crashes");
            }
            for (ra raVar3 : collection2) {
                ?? r3 = laVar.f;
                raVar3.c();
                r3.add("Crashes");
            }
            if (laVar.f.isEmpty() || !laVar.d()) {
                return;
            }
            ArrayList arrayList = new ArrayList(laVar.f);
            laVar.f.clear();
            oe3 oe3Var = new oe3();
            oe3Var.g = arrayList;
            laVar.j.f(oe3Var, "group_core", 1);
        }
    }
}
