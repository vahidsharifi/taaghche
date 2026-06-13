package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class g52<V> implements sh3<List<V>>, Serializable {
    public final int a;

    public g52(int i) {
        b50.c(i, "expectedValuesPerKey");
        this.a = i;
    }

    @Override // defpackage.sh3
    public final Object get() {
        return new ArrayList(this.a);
    }
}
