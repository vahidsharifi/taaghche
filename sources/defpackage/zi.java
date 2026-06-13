package defpackage;

import com.google.firebase.messaging.Constants;
import defpackage.b42;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zi implements x90<Object>, za0, Serializable {
    private final x90<Object> completion;

    public zi(x90<Object> x90Var) {
        this.completion = x90Var;
    }

    public x90<jq3> create(x90<?> x90Var) {
        kb.f(x90Var, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public za0 getCallerFrame() {
        x90<Object> x90Var = this.completion;
        if (x90Var instanceof za0) {
            return (za0) x90Var;
        }
        return null;
    }

    public final x90<Object> getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int iIntValue;
        String strC;
        ie0 ie0Var = (ie0) getClass().getAnnotation(ie0.class);
        String str = null;
        if (ie0Var == null) {
            return null;
        }
        int iV = ie0Var.v();
        if (iV > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + iV + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField(Constants.ScionAnalytics.PARAM_LABEL);
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i = iIntValue >= 0 ? ie0Var.l()[iIntValue] : -1;
        b42.a aVar = b42.b;
        if (aVar == null) {
            try {
                b42.a aVar2 = new b42.a(Class.class.getDeclaredMethod("getModule", new Class[0]), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", new Class[0]));
                b42.b = aVar2;
                aVar = aVar2;
            } catch (Exception unused2) {
                aVar = b42.a;
                b42.b = aVar;
            }
        }
        if (aVar != b42.a) {
            Method method = aVar.a;
            Object objInvoke = method != null ? method.invoke(getClass(), new Object[0]) : null;
            if (objInvoke != null) {
                Method method2 = aVar.b;
                Object objInvoke2 = method2 != null ? method2.invoke(objInvoke, new Object[0]) : null;
                if (objInvoke2 != null) {
                    Method method3 = aVar.c;
                    Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, new Object[0]) : null;
                    if (objInvoke3 instanceof String) {
                        str = (String) objInvoke3;
                    }
                }
            }
        }
        if (str == null) {
            strC = ie0Var.c();
        } else {
            strC = str + '/' + ie0Var.c();
        }
        return new StackTraceElement(strC, ie0Var.m(), ie0Var.f(), i);
    }

    public abstract Object invokeSuspend(Object obj);

    public void releaseIntercepted() {
    }

    @Override // defpackage.x90
    public final void resumeWith(Object obj) {
        x90<Object> x90Var = this;
        while (true) {
            zi ziVar = (zi) x90Var;
            x90<Object> x90Var2 = ziVar.completion;
            kb.c(x90Var2);
            try {
                obj = ziVar.invokeSuspend(obj);
                if (obj == ya0.COROUTINE_SUSPENDED) {
                    return;
                }
            } catch (Throwable th) {
                obj = jk2.k(th);
            }
            ziVar.releaseIntercepted();
            if (!(x90Var2 instanceof zi)) {
                x90Var2.resumeWith(obj);
                return;
            }
            x90Var = x90Var2;
        }
    }

    public String toString() {
        StringBuilder sbA = p12.a("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sbA.append(stackTraceElement);
        return sbA.toString();
    }

    public x90<jq3> create(Object obj, x90<?> x90Var) {
        kb.f(x90Var, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }
}
