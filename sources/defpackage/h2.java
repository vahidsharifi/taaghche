package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class h2 implements Runnable {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;

    public h2(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Method method = i2.d;
            if (method != null) {
                method.invoke(this.a, this.b, Boolean.FALSE, "AppCompat recreation");
            } else {
                i2.e.invoke(this.a, this.b, Boolean.FALSE);
            }
        } catch (RuntimeException e) {
            if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                throw e;
            }
        } catch (Throwable unused) {
        }
    }
}
