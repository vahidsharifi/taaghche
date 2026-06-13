package defpackage;

import android.os.Looper;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.internal.location.zzba;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x34 implements RemoteCall {
    public final Object a;
    public final Object b;
    public final Object c;

    public /* synthetic */ x34(Object obj, Object obj2, Object obj3) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public final Method a(Class cls) {
        Method method;
        Class cls2;
        String str = (String) this.b;
        if (str == null) {
            return null;
        }
        try {
            method = cls.getMethod(str, (Class[]) this.c);
        } catch (NoSuchMethodException unused) {
        }
        if ((method.getModifiers() & 1) == 0) {
            method = null;
        }
        if (method == null || (cls2 = (Class) this.a) == null || cls2.isAssignableFrom(method.getReturnType())) {
            return method;
        }
        return null;
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final void accept(Object obj, Object obj2) {
        FusedLocationProviderClient fusedLocationProviderClient = (FusedLocationProviderClient) this.a;
        CancellationToken cancellationToken = (CancellationToken) this.b;
        zzba zzbaVar = (zzba) this.c;
        final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        fusedLocationProviderClient.getClass();
        j54 j54Var = new j54(fusedLocationProviderClient, taskCompletionSource);
        if (cancellationToken != null) {
            cancellationToken.onCanceledRequested(new q92(fusedLocationProviderClient, j54Var));
        }
        fusedLocationProviderClient.c(zzbaVar, j54Var, Looper.getMainLooper(), new y54(taskCompletionSource) { // from class: au4
            public final TaskCompletionSource a;

            {
                this.a = taskCompletionSource;
            }

            @Override // defpackage.y54
            public final void zza() {
                this.a.trySetResult(null);
            }
        }, 2437).continueWithTask(new fx3(taskCompletionSource));
    }

    public final Object b(Object obj, Object... objArr) {
        Method methodA = a(obj.getClass());
        if (methodA == null) {
            StringBuilder sbA = p12.a("Method ");
            sbA.append((String) this.b);
            sbA.append(" not supported for object ");
            sbA.append(obj);
            throw new AssertionError(sbA.toString());
        }
        try {
            return methodA.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            AssertionError assertionError = new AssertionError("Unexpectedly could not call: " + methodA);
            assertionError.initCause(e);
            throw assertionError;
        }
    }

    public final Object c(Object obj, Object... objArr) {
        try {
            Method methodA = a(obj.getClass());
            if (methodA == null) {
                return null;
            }
            try {
                return methodA.invoke(obj, objArr);
            } catch (IllegalAccessException unused) {
                return null;
            }
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    public final Object d(Object obj, Object... objArr) {
        try {
            return b(obj, objArr);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }
}
