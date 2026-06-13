package defpackage;

import kotlinx.coroutines.internal.UndeliveredElementException;

/* JADX INFO: loaded from: classes3.dex */
public final class hc2 extends fp1 implements y31<Throwable, jq3> {
    public final /* synthetic */ y31<Object, jq3> a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ qa0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc2(y31<Object, jq3> y31Var, Object obj, qa0 qa0Var) {
        super(1);
        this.a = y31Var;
        this.b = obj;
        this.c = qa0Var;
    }

    @Override // defpackage.y31
    public final jq3 invoke(Throwable th) {
        y31<Object, jq3> y31Var = this.a;
        Object obj = this.b;
        qa0 qa0Var = this.c;
        UndeliveredElementException undeliveredElementExceptionA = b50.a(y31Var, obj, null);
        if (undeliveredElementExceptionA != null) {
            y53.g(qa0Var, undeliveredElementExceptionA);
        }
        return jq3.a;
    }
}
