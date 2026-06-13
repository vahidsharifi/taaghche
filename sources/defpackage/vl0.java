package defpackage;

import io.reactivex.exceptions.ProtocolViolationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class vl0 implements sl0 {
    public static final vl0 a;
    public static final /* synthetic */ vl0[] b;

    static {
        vl0 vl0Var = new vl0();
        a = vl0Var;
        b = new vl0[]{vl0Var};
    }

    public static boolean a(AtomicReference<sl0> atomicReference) {
        sl0 andSet;
        sl0 sl0Var = atomicReference.get();
        vl0 vl0Var = a;
        if (sl0Var == vl0Var || (andSet = atomicReference.getAndSet(vl0Var)) == vl0Var) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.dispose();
        return true;
    }

    public static boolean b(sl0 sl0Var) {
        return sl0Var == a;
    }

    public static boolean c(AtomicReference<sl0> atomicReference, sl0 sl0Var) {
        sl0 sl0Var2;
        do {
            sl0Var2 = atomicReference.get();
            if (sl0Var2 == a) {
                if (sl0Var == null) {
                    return false;
                }
                sl0Var.dispose();
                return false;
            }
        } while (!atomicReference.compareAndSet(sl0Var2, sl0Var));
        return true;
    }

    public static boolean d(AtomicReference<sl0> atomicReference, sl0 sl0Var) {
        sl0 sl0Var2;
        do {
            sl0Var2 = atomicReference.get();
            if (sl0Var2 == a) {
                sl0Var.dispose();
                return false;
            }
        } while (!atomicReference.compareAndSet(sl0Var2, sl0Var));
        if (sl0Var2 == null) {
            return true;
        }
        sl0Var2.dispose();
        return true;
    }

    public static boolean h(AtomicReference<sl0> atomicReference, sl0 sl0Var) {
        if (sl0Var == null) {
            throw new NullPointerException("d is null");
        }
        if (atomicReference.compareAndSet(null, sl0Var)) {
            return true;
        }
        sl0Var.dispose();
        if (atomicReference.get() == a) {
            return false;
        }
        j03.b(new ProtocolViolationException("Disposable already set!"));
        return false;
    }

    public static boolean i(sl0 sl0Var, sl0 sl0Var2) {
        if (sl0Var2 == null) {
            j03.b(new NullPointerException("next is null"));
            return false;
        }
        if (sl0Var == null) {
            return true;
        }
        sl0Var2.dispose();
        j03.b(new ProtocolViolationException("Disposable already set!"));
        return false;
    }

    public static vl0 valueOf(String str) {
        return (vl0) Enum.valueOf(vl0.class, str);
    }

    public static vl0[] values() {
        return (vl0[]) b.clone();
    }

    @Override // defpackage.sl0
    public final void dispose() {
    }
}
