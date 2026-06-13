package androidx.navigation;

import android.os.Bundle;
import androidx.navigation.NavArgs;
import defpackage.bq1;
import defpackage.kb;
import defpackage.un1;
import defpackage.w31;
import defpackage.y53;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.TypeCastException;

/* JADX INFO: loaded from: classes.dex */
public final class NavArgsLazy<Args extends NavArgs> implements bq1<Args> {
    private final w31<Bundle> argumentProducer;
    private Args cached;
    private final un1<Args> navArgsClass;

    public NavArgsLazy(un1<Args> un1Var, w31<Bundle> w31Var) {
        kb.g(un1Var, "navArgsClass");
        kb.g(w31Var, "argumentProducer");
        this.navArgsClass = un1Var;
        this.argumentProducer = w31Var;
    }

    public boolean isInitialized() {
        return this.cached != null;
    }

    @Override // defpackage.bq1
    public Args getValue() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Args args = this.cached;
        if (args != null) {
            return args;
        }
        Bundle bundleInvoke = this.argumentProducer.invoke();
        Method method = NavArgsLazyKt.getMethodMap().get(this.navArgsClass);
        if (method == null) {
            Class clsE = y53.e(this.navArgsClass);
            Class<Bundle>[] methodSignature = NavArgsLazyKt.getMethodSignature();
            method = clsE.getMethod("fromBundle", (Class[]) Arrays.copyOf(methodSignature, methodSignature.length));
            NavArgsLazyKt.getMethodMap().put(this.navArgsClass, method);
            kb.b(method, "navArgsClass.java.getMet…hod\n                    }");
        }
        Object objInvoke = method.invoke(null, bundleInvoke);
        if (objInvoke == null) {
            throw new TypeCastException("null cannot be cast to non-null type Args");
        }
        Args args2 = (Args) objInvoke;
        this.cached = args2;
        return args2;
    }
}
