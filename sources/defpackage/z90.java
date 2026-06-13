package defpackage;

import defpackage.aa0;
import defpackage.qa0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z90 extends zi {
    private final qa0 _context;
    private transient x90<Object> intercepted;

    public z90(x90<Object> x90Var, qa0 qa0Var) {
        super(x90Var);
        this._context = qa0Var;
    }

    @Override // defpackage.x90
    public qa0 getContext() {
        qa0 qa0Var = this._context;
        kb.c(qa0Var);
        return qa0Var;
    }

    public final x90<Object> intercepted() {
        x90<Object> x90VarInterceptContinuation = this.intercepted;
        if (x90VarInterceptContinuation == null) {
            qa0 context = getContext();
            int i = aa0.u;
            aa0 aa0Var = (aa0) context.get(aa0.a.a);
            if (aa0Var == null || (x90VarInterceptContinuation = aa0Var.interceptContinuation(this)) == null) {
                x90VarInterceptContinuation = this;
            }
            this.intercepted = x90VarInterceptContinuation;
        }
        return x90VarInterceptContinuation;
    }

    @Override // defpackage.zi
    public void releaseIntercepted() {
        x90<?> x90Var = this.intercepted;
        if (x90Var != null && x90Var != this) {
            qa0 context = getContext();
            int i = aa0.u;
            qa0.a aVar = context.get(aa0.a.a);
            kb.c(aVar);
            ((aa0) aVar).releaseInterceptedContinuation(x90Var);
        }
        this.intercepted = t60.a;
    }

    public z90(x90<Object> x90Var) {
        this(x90Var, x90Var != null ? x90Var.getContext() : null);
    }
}
