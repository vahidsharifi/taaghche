package defpackage;

import io.reactivex.exceptions.CompositeException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class tt1 implements sl0, tl0 {
    public List<sl0> a;
    public volatile boolean b;

    @Override // defpackage.tl0
    public final boolean a(sl0 sl0Var) {
        if (!this.b) {
            synchronized (this) {
                if (!this.b) {
                    List linkedList = this.a;
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                        this.a = linkedList;
                    }
                    linkedList.add(sl0Var);
                    return true;
                }
            }
        }
        sl0Var.dispose();
        return false;
    }

    @Override // defpackage.tl0
    public final boolean b(sl0 sl0Var) {
        if (!c(sl0Var)) {
            return false;
        }
        ((u13) sl0Var).dispose();
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.LinkedList, java.util.List<sl0>] */
    @Override // defpackage.tl0
    public final boolean c(sl0 sl0Var) {
        if (sl0Var == null) {
            throw new NullPointerException("Disposable item is null");
        }
        if (this.b) {
            return false;
        }
        synchronized (this) {
            if (this.b) {
                return false;
            }
            ?? r0 = this.a;
            if (r0 != 0 && r0.remove(sl0Var)) {
                return true;
            }
            return false;
        }
    }

    @Override // defpackage.sl0
    public final void dispose() {
        if (this.b) {
            return;
        }
        synchronized (this) {
            if (this.b) {
                return;
            }
            this.b = true;
            List<sl0> list = this.a;
            ArrayList arrayList = null;
            this.a = null;
            if (list == null) {
                return;
            }
            Iterator<sl0> it = list.iterator();
            while (it.hasNext()) {
                try {
                    it.next().dispose();
                } catch (Throwable th) {
                    ic.m(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
            }
            if (arrayList != null) {
                if (arrayList.size() != 1) {
                    throw new CompositeException(arrayList);
                }
                throw ku0.a((Throwable) arrayList.get(0));
            }
        }
    }
}
