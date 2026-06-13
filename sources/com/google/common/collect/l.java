package com.google.common.collect;

import com.google.common.collect.m;
import defpackage.y;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends y<Object> {
    public final Iterator<Object> c;
    public final /* synthetic */ m.a d;

    public l(m.a aVar) {
        this.d = aVar;
        this.c = aVar.a.iterator();
    }

    @Override // defpackage.y
    public final Object a() {
        while (this.c.hasNext()) {
            Object next = this.c.next();
            if (this.d.b.contains(next)) {
                return next;
            }
        }
        this.a = 3;
        return null;
    }
}
