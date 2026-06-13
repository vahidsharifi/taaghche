package androidx.activity.contextaware;

import android.content.Context;
import defpackage.je0;
import defpackage.uu;
import defpackage.x90;
import defpackage.y31;

/* JADX INFO: loaded from: classes.dex */
public final class ContextAwareKt {
    public static final <R> Object withContextAvailable(ContextAware contextAware, y31<? super Context, ? extends R> y31Var, x90<? super R> x90Var) {
        Context contextPeekAvailableContext = contextAware.peekAvailableContext();
        if (contextPeekAvailableContext != null) {
            return y31Var.invoke(contextPeekAvailableContext);
        }
        uu uuVar = new uu(je0.t(x90Var), 1);
        uuVar.u();
        ContextAwareKt$withContextAvailable$2$listener$1 contextAwareKt$withContextAvailable$2$listener$1 = new ContextAwareKt$withContextAvailable$2$listener$1(uuVar, y31Var);
        contextAware.addOnContextAvailableListener(contextAwareKt$withContextAvailable$2$listener$1);
        uuVar.i(new ContextAwareKt$withContextAvailable$2$1(contextAware, contextAwareKt$withContextAvailable$2$listener$1));
        return uuVar.t();
    }

    private static final <R> Object withContextAvailable$$forInline(ContextAware contextAware, y31<? super Context, ? extends R> y31Var, x90<? super R> x90Var) {
        Context contextPeekAvailableContext = contextAware.peekAvailableContext();
        if (contextPeekAvailableContext != null) {
            return y31Var.invoke(contextPeekAvailableContext);
        }
        uu uuVar = new uu(je0.t(x90Var), 1);
        uuVar.u();
        ContextAwareKt$withContextAvailable$2$listener$1 contextAwareKt$withContextAvailable$2$listener$1 = new ContextAwareKt$withContextAvailable$2$listener$1(uuVar, y31Var);
        contextAware.addOnContextAvailableListener(contextAwareKt$withContextAvailable$2$listener$1);
        uuVar.i(new ContextAwareKt$withContextAvailable$2$1(contextAware, contextAwareKt$withContextAvailable$2$listener$1));
        return uuVar.t();
    }
}
