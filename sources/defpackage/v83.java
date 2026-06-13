package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class v83 {
    public List<jb> a = new ArrayList();
    public List<jb> b = new ArrayList();
    public int c;
    public ge d;
    public String e;

    public v83(ge geVar, String str) {
        this.d = geVar;
        this.e = str;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<jb>] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList, java.util.List<jb>] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<jb>] */
    public final synchronized void a(jb jbVar) {
        if (this.a.size() + this.b.size() >= 1000) {
            this.c++;
        } else {
            this.a.add(jbVar);
        }
    }

    public final synchronized List<jb> b() {
        List<jb> list;
        list = this.a;
        this.a = new ArrayList();
        return list;
    }
}
