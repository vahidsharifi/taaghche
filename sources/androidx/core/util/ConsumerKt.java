package androidx.core.util;

import androidx.annotation.RequiresApi;
import defpackage.kb;
import defpackage.x90;
import defpackage.y90;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(24)
public final class ConsumerKt {
    @RequiresApi(24)
    public static final <T> java.util.function.Consumer<T> asConsumer(x90<? super T> x90Var) {
        kb.f(x90Var, "<this>");
        return new y90(x90Var);
    }
}
