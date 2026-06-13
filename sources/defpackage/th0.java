package defpackage;

import io.realm.l;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class th0 extends cj {
    public th0() {
        super(3);
    }

    /* JADX WARN: Incorrect return type in method signature: (Lio/realm/l;[Lgr1;Lrt0;Lx90<-Ljq3;>;)Ljava/lang/Object; */
    @Override // defpackage.cj
    public final void h(l lVar, gr1[] gr1VarArr, rt0 rt0Var) {
        for (gr1 gr1Var : gr1VarArr) {
            jp jpVar = gr1Var.book;
            jp jpVarL = l(lVar, jpVar.getId());
            jq3 jq3Var = null;
            if (jpVarL != null) {
                jpVarL.copyServerObject(jpVar);
                jq3Var = jq3.a;
            } else {
                jpVarL = null;
            }
            if (jq3Var != null) {
                jpVar = jpVarL;
            }
            kb.c(jpVar);
            jpVar.setOwnershipState(gr1Var.status);
            if (gr1Var.book.getLastReadingTime() > jpVar.getLastReadingTime()) {
                jpVar.setLastReadingTime(gr1Var.book.getLastReadingTime());
            }
            if (gr1Var.lastActivityTime > jpVar.getLastActivityTime()) {
                jpVar.setLastActivityTime(gr1Var.lastActivityTime);
            }
            if (gr1Var.book.getReadPortion() > jpVar.getReadPortion()) {
                jpVar.setReadPortion(gr1Var.book.getReadPortion());
            }
            jpVar.setDoneDate(gr1Var.finishDate);
            jpVar.setDoneTime(gr1Var.finishTime);
            jpVar.setRead(gr1Var.isRead);
            jpVar.setCreationTime(gr1Var.creationTime);
            if (jpVar.matchWithFilter(2)) {
                jpVar.deleteReaderFiles(rt0Var);
            }
            jpVar.prepareForSaveToDB(lVar);
            lVar.k0(jpVar);
            if (gr1Var.shelves == null) {
                gr1Var.shelves = new int[0];
            }
            jp jpVar2 = gr1Var.book;
            kb.e(jpVar2, "currentItem.book");
            int[] iArr = gr1Var.shelves;
            kb.e(iArr, "currentItem.shelves");
            jp jpVarL2 = l(lVar, jpVar2.getId());
            if (jpVarL2 != null) {
                jpVarL2.removeAllUserCategory();
                int length = iArr.length;
                for (int i = 0; i < length; i++) {
                    int id = jpVarL2.getId();
                    vr2 vr2VarM0 = lVar.m0(qs1.class);
                    vr2VarM0.h("id", Integer.valueOf(id));
                    qs1 qs1Var = (qs1) vr2VarM0.p();
                    if (qs1Var != null) {
                        jpVarL2.addLibraryUserCategory(qs1Var);
                    }
                }
            }
        }
    }

    /* JADX WARN: Incorrect return type in method signature: (Lio/realm/l;Lep1;Lx90<-Ljq3;>;)Ljava/lang/Object; */
    @Override // defpackage.cj
    public final void i(l lVar, ep1 ep1Var) {
        if (ep1Var != null) {
            List<pl3> list = ep1Var.toModify;
            if (list != null) {
                for (pl3 pl3Var : list) {
                    qs1 qs1Var = new qs1();
                    qs1Var.setId(pl3Var.id);
                    qs1Var.setTitle(pl3Var.title);
                    lVar.k0(qs1Var);
                }
            }
            int[] iArr = ep1Var.toRemove;
            if (iArr != null) {
                for (int i : iArr) {
                    vr2 vr2VarM0 = lVar.m0(qs1.class);
                    vr2VarM0.h("id", Integer.valueOf(i));
                    qs1 qs1Var2 = (qs1) vr2VarM0.p();
                    if (qs1Var2 != null) {
                        qs1Var2.deleteFromRealm();
                    }
                }
            }
        }
    }

    public final jp l(l lVar, int i) {
        vr2 vr2VarM0 = lVar.m0(jp.class);
        vr2VarM0.h("id", Integer.valueOf(i));
        return (jp) vr2VarM0.p();
    }
}
