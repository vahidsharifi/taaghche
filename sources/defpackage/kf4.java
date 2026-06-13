package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class kf4 extends yf4 {
    public final /* synthetic */ bf4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kf4(bf4 bf4Var) {
        super(bf4Var);
        this.b = bf4Var;
    }

    @Override // defpackage.yf4, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new jf4(this.b);
    }
}
