package defpackage;

import defpackage.qa0;
import qa0.a;

/* JADX INFO: loaded from: classes3.dex */
public abstract class q<B extends qa0.a, E extends B> implements qa0.b<E> {
    public final y31<qa0.a, E> a;
    public final qa0.b<?> b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [qa0$b<?>] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, y31<? super qa0$a, ? extends E extends B>, y31<qa0$a, E extends B>] */
    public q(qa0.b<B> bVar, y31<? super qa0.a, ? extends E> y31Var) {
        kb.f(bVar, "baseKey");
        kb.f(y31Var, "safeCast");
        this.a = y31Var;
        this.b = bVar instanceof q ? (qa0.b<B>) ((q) bVar).b : bVar;
    }
}
