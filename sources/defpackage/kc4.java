package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class kc4 extends bd4 {
    public final /* synthetic */ vb4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc4(vb4 vb4Var) {
        super(vb4Var);
        this.b = vb4Var;
    }

    @Override // defpackage.bd4, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new cc4(this.b);
    }
}
