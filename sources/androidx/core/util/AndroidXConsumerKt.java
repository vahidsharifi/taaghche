package androidx.core.util;

import defpackage.kb;
import defpackage.w5;
import defpackage.x90;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidXConsumerKt {
    public static final <T> Consumer<T> asAndroidXConsumer(x90<? super T> x90Var) {
        kb.f(x90Var, "<this>");
        return new w5(x90Var);
    }
}
