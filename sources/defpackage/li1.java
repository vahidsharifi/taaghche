package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class li1<T> implements bq1<T>, Serializable {
    public final T a;

    public li1(T t) {
        this.a = t;
    }

    @Override // defpackage.bq1
    public final T getValue() {
        return this.a;
    }

    public final String toString() {
        return String.valueOf(this.a);
    }
}
