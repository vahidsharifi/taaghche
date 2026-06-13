package com.webengage.sdk.android.utils.htmlspanner.j;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class e {
    private List<f> a;
    private List<d> b;

    public e() {
        this(new ArrayList());
    }

    public e(List<f> list) {
        this.a = list;
        this.b = new ArrayList();
    }

    private String a(List<f> list) {
        StringBuilder sb = new StringBuilder();
        Iterator<f> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    public List<d> a() {
        return this.b;
    }

    public void a(d dVar) {
        this.b.add(dVar);
    }

    public void a(f fVar) {
        this.a.add(fVar);
    }

    public List<f> b() {
        return this.a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(a(this.a) + " {\n");
        Iterator<d> it = this.b.iterator();
        while (it.hasNext()) {
            sb.append("\t" + it.next() + ";\n");
        }
        sb.append("}\n");
        return sb.toString();
    }
}
