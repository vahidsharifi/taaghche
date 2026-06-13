package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ce<T> extends lc2 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(ce.class, Object.class, "_consensus");
    private volatile /* synthetic */ Object _consensus = h61.a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.lc2
    public final Object a(Object obj) {
        boolean z;
        Object obj2 = this._consensus;
        di3 di3Var = h61.a;
        if (obj2 == di3Var) {
            Object objC = c(obj);
            obj2 = this._consensus;
            if (obj2 == di3Var) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, di3Var, objC)) {
                        z = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != di3Var) {
                        z = false;
                        break;
                    }
                }
                obj2 = z ? objC : this._consensus;
            }
        }
        b(obj, obj2);
        return obj2;
    }

    public abstract void b(T t, Object obj);

    public abstract Object c(T t);
}
