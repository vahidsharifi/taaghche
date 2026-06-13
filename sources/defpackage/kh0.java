package defpackage;

import io.realm.l;

/* JADX INFO: loaded from: classes3.dex */
public final class kh0 extends cj {
    public kh0() {
        super(0);
    }

    /* JADX WARN: Incorrect return type in method signature: (Lio/realm/l;[ILrt0;Lx90<-Ljq3;>;)Ljava/lang/Object; */
    @Override // defpackage.cj
    public final void c(l lVar, int[] iArr, rt0 rt0Var) {
        for (int i : iArr) {
            vr2 vr2VarM0 = lVar.m0(jp.class);
            vr2VarM0.h("id", Integer.valueOf(i));
            jp jpVar = (jp) vr2VarM0.p();
            if (jpVar != null) {
                jpVar.delete(rt0Var);
                vr2 vr2VarK = k(lVar);
                vr2VarK.h("bookId", Integer.valueOf(i));
                vr2VarK.g(Cdo.COL_IS_CHANGES_COMMITTED, Boolean.TRUE);
                vr2VarK.m().a();
            }
        }
    }
}
