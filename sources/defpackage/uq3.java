package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public final class uq3 extends tj1 {
    public final /* synthetic */ Method b;
    public final /* synthetic */ int c;

    public uq3(Method method, int i) {
        this.b = method;
        this.c = i;
    }

    @Override // defpackage.tj1
    public final <T> T e(Class<T> cls) {
        tj1.a(cls);
        return (T) this.b.invoke(null, cls, Integer.valueOf(this.c));
    }
}
