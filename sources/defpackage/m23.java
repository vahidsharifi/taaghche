package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class m23<T> extends o<T> implements za0 {
    public final x90<T> c;

    /* JADX WARN: Multi-variable type inference failed */
    public m23(qa0 qa0Var, x90<? super T> x90Var) {
        super(qa0Var, true, true);
        this.c = x90Var;
    }

    @Override // defpackage.an1
    public final boolean H() {
        return true;
    }

    @Override // defpackage.o
    public void Z(Object obj) {
        this.c.resumeWith(l.h(obj));
    }

    @Override // defpackage.za0
    public final za0 getCallerFrame() {
        x90<T> x90Var = this.c;
        if (x90Var instanceof za0) {
            return (za0) x90Var;
        }
        return null;
    }

    @Override // defpackage.an1
    public void k(Object obj) {
        da.r(je0.t(this.c), l.h(obj), null);
    }
}
