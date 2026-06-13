package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public final class tq3 extends tj1 {
    public final /* synthetic */ Method b;
    public final /* synthetic */ Object c;

    public tq3(Method method, Object obj) {
        this.b = method;
        this.c = obj;
    }

    @Override // defpackage.tj1
    public final <T> T e(Class<T> cls) {
        tj1.a(cls);
        return (T) this.b.invoke(this.c, cls);
    }
}
