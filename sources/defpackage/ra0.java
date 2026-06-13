package defpackage;

import defpackage.aa0;
import defpackage.qa0;

/* JADX INFO: loaded from: classes3.dex */
public final class ra0 extends fp1 implements m41<qa0, qa0.a, qa0> {
    public static final ra0 a = new ra0();

    public ra0() {
        super(2);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final qa0 mo4invoke(qa0 qa0Var, qa0.a aVar) {
        s50 s50Var;
        qa0 qa0Var2 = qa0Var;
        qa0.a aVar2 = aVar;
        kb.f(qa0Var2, "acc");
        kb.f(aVar2, "element");
        qa0 qa0VarMinusKey = qa0Var2.minusKey(aVar2.getKey());
        yp0 yp0Var = yp0.a;
        if (qa0VarMinusKey == yp0Var) {
            return aVar2;
        }
        int i = aa0.u;
        aa0.a aVar3 = aa0.a.a;
        aa0 aa0Var = (aa0) qa0VarMinusKey.get(aVar3);
        if (aa0Var == null) {
            s50Var = new s50(qa0VarMinusKey, aVar2);
        } else {
            qa0 qa0VarMinusKey2 = qa0VarMinusKey.minusKey(aVar3);
            if (qa0VarMinusKey2 == yp0Var) {
                return new s50(aVar2, aa0Var);
            }
            s50Var = new s50(new s50(qa0VarMinusKey2, aVar2), aa0Var);
        }
        return s50Var;
    }
}
