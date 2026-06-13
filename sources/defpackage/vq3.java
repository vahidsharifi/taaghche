package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public final class vq3 extends tj1 {
    public final /* synthetic */ Method b;

    public vq3(Method method) {
        this.b = method;
    }

    @Override // defpackage.tj1
    public final <T> T e(Class<T> cls) {
        tj1.a(cls);
        return (T) this.b.invoke(null, cls, Object.class);
    }
}
