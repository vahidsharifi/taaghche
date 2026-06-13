package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.k60;
import defpackage.ky2;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Ordering<T> implements Comparator<T> {

    public static class IncomparableValueException extends ClassCastException {
    }

    public static <T> Ordering<T> a(Comparator<T> comparator) {
        return comparator instanceof Ordering ? (Ordering) comparator : new k60(comparator);
    }

    public <S extends T> Ordering<S> b() {
        return new ky2(this);
    }

    @Override // java.util.Comparator
    @CanIgnoreReturnValue
    public abstract int compare(T t, T t2);
}
