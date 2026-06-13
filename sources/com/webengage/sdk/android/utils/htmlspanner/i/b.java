package com.webengage.sdk.android.utils.htmlspanner.i;

import com.webengage.sdk.android.utils.htmlspanner.c;
import com.webengage.sdk.android.utils.htmlspanner.i.a;
import defpackage.aj3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private List<List<a.a0>> a;
    private List<a.y> b;
    private c c;
    private String d;

    public b(c cVar, List<List<a.a0>> list, List<a.y> list2, String str) {
        this.a = new ArrayList();
        new ArrayList();
        this.c = cVar;
        this.a = list;
        this.b = list2;
        this.d = str;
    }

    private static boolean a(List<a.a0> list, aj3 aj3Var) {
        Iterator<a.a0> it = list.iterator();
        while (it.hasNext()) {
            if (!it.next().a(aj3Var)) {
                return false;
            }
            aj3Var = aj3Var.a();
        }
        return true;
    }

    public com.webengage.sdk.android.utils.htmlspanner.n.a a(com.webengage.sdk.android.utils.htmlspanner.n.a aVar) {
        Iterator<a.y> it = this.b.iterator();
        while (it.hasNext()) {
            aVar = it.next().a(aVar, this.c);
        }
        return aVar;
    }

    public boolean a(aj3 aj3Var) {
        Iterator<List<a.a0>> it = this.a.iterator();
        while (it.hasNext()) {
            if (a(it.next(), aj3Var)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return this.d;
    }
}
