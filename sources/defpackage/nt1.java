package defpackage;

import defpackage.j0;
import java.util.ArrayList;
import kotlinx.coroutines.internal.UndeliveredElementException;

/* JADX INFO: loaded from: classes3.dex */
public final class nt1<E> extends k<E> {
    public nt1(y31<? super E, jq3> y31Var) {
        super(y31Var);
    }

    @Override // defpackage.j0
    public final boolean h() {
        return false;
    }

    @Override // defpackage.j0
    public final boolean i() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.j0
    public final Object j(E e) {
        ds2 ds2Var;
        do {
            Object objJ = super.j(e);
            di3 di3Var = l.b;
            if (objJ == di3Var) {
                return di3Var;
            }
            if (objJ != l.c) {
                if (objJ instanceof n40) {
                    return objJ;
                }
                throw new IllegalStateException(("Invalid offerInternal result " + objJ).toString());
            }
            zu1 zu1Var = this.b;
            j0.a aVar = new j0.a(e);
            while (true) {
                av1 av1VarK = zu1Var.k();
                if (av1VarK instanceof ds2) {
                    ds2Var = (ds2) av1VarK;
                    break;
                }
                if (av1VarK.f(aVar, zu1Var)) {
                    ds2Var = null;
                    break;
                }
            }
            if (ds2Var == null) {
                return l.b;
            }
        } while (!(ds2Var instanceof n40));
        return ds2Var;
    }

    @Override // defpackage.k
    public final boolean n() {
        return true;
    }

    @Override // defpackage.k
    public final boolean o() {
        return true;
    }

    @Override // defpackage.k
    public final void r(Object obj, n40<?> n40Var) {
        UndeliveredElementException undeliveredElementExceptionA = null;
        if (obj != null) {
            if (obj instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) obj;
                UndeliveredElementException undeliveredElementExceptionA2 = null;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    s63 s63Var = (s63) arrayList.get(size);
                    if (s63Var instanceof j0.a) {
                        y31<E, jq3> y31Var = this.a;
                        undeliveredElementExceptionA2 = y31Var != null ? b50.a(y31Var, ((j0.a) s63Var).d, undeliveredElementExceptionA2) : null;
                    } else {
                        s63Var.t(n40Var);
                    }
                }
                undeliveredElementExceptionA = undeliveredElementExceptionA2;
            } else {
                s63 s63Var2 = (s63) obj;
                if (s63Var2 instanceof j0.a) {
                    y31<E, jq3> y31Var2 = this.a;
                    if (y31Var2 != null) {
                        undeliveredElementExceptionA = b50.a(y31Var2, ((j0.a) s63Var2).d, null);
                    }
                } else {
                    s63Var2.t(n40Var);
                }
            }
        }
        if (undeliveredElementExceptionA != null) {
            throw undeliveredElementExceptionA;
        }
    }
}
