package androidx.lifecycle;

import defpackage.jq3;
import defpackage.ul0;
import defpackage.x90;

/* JADX INFO: loaded from: classes.dex */
public interface LiveDataScope<T> {
    Object emit(T t, x90<? super jq3> x90Var);

    Object emitSource(LiveData<T> liveData, x90<? super ul0> x90Var);

    T getLatestValue();
}
