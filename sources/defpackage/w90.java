package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class w90 implements xa0 {
    public final qa0 a;

    public w90(qa0 qa0Var) {
        this.a = qa0Var;
    }

    @Override // defpackage.xa0
    public final qa0 getCoroutineContext() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("CoroutineScope(coroutineContext=");
        sbA.append(this.a);
        sbA.append(')');
        return sbA.toString();
    }
}
