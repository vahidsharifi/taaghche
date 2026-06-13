package defpackage;

import defpackage.dg1;
import io.realm.l;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class os1 extends b72<vr1> {
    public final /* synthetic */ ps1 a;

    public os1(ps1 ps1Var) {
        this.a = ps1Var;
    }

    @Override // defpackage.b72
    public final void a(String str) {
        ps1 ps1Var = this.a;
        ps1Var.b = false;
        ps1.a(ps1Var, ps1Var.a);
    }

    @Override // defpackage.b72
    public final void b(vr1 vr1Var) {
        final ur1 ur1Var = vr1Var.libDiff;
        dg1 dg1Var = this.a.e.c;
        final ns1 ns1Var = new ns1(this, ur1Var);
        final he0 he0Var = (he0) dg1Var;
        synchronized (he0Var) {
            if (wv2.l()) {
                final l lVarB = he0Var.a.b();
                lVarB.f0(new l.a() { // from class: wd0
                    @Override // io.realm.l.a
                    public final void e(l lVar) {
                        he0 he0Var2 = he0Var;
                        ur1 ur1Var2 = ur1Var;
                        he0 he0Var3 = he0Var;
                        dg1.a aVar = ns1Var;
                        he0Var2.getClass();
                        ep1 ep1Var = ur1Var2.shelfListDiff;
                        if (ep1Var != null) {
                            List<pl3> list = ep1Var.toModify;
                            if (list != null) {
                                he0Var3.getClass();
                                for (pl3 pl3Var : list) {
                                    qs1 qs1Var = new qs1();
                                    qs1Var.setId(pl3Var.id);
                                    qs1Var.setTitle(pl3Var.title);
                                    lVar.k0(qs1Var);
                                }
                            }
                            int[] iArr = ur1Var2.shelfListDiff.toRemove;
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
                        if (ur1Var2.items != null) {
                            int i2 = 0;
                            while (true) {
                                gr1[] gr1VarArr = ur1Var2.items;
                                if (i2 >= gr1VarArr.length) {
                                    break;
                                }
                                gr1 gr1Var = gr1VarArr[i2];
                                jp jpVar = gr1Var.book;
                                jp jpVarR = he0Var3.r(lVar, jpVar.getId());
                                if (jpVarR == null) {
                                    jpVarR = jpVar;
                                } else {
                                    jpVarR.copyServerObject(jpVar);
                                }
                                jpVarR.setOwnershipState(gr1Var.status);
                                if (gr1Var.book.getLastReadingTime() > jpVarR.getLastReadingTime()) {
                                    jpVarR.setLastReadingTime(gr1Var.book.getLastReadingTime());
                                }
                                if (gr1Var.lastActivityTime > jpVarR.getLastActivityTime()) {
                                    jpVarR.setLastActivityTime(gr1Var.lastActivityTime);
                                }
                                if (gr1Var.book.getReadPortion() > jpVarR.getReadPortion()) {
                                    jpVarR.setReadPortion(gr1Var.book.getReadPortion());
                                }
                                jpVarR.setDoneDate(gr1Var.finishDate);
                                jpVarR.setDoneTime(gr1Var.finishTime);
                                jpVarR.setRead(gr1Var.isRead);
                                jpVarR.setCreationTime(gr1Var.creationTime);
                                if (jpVarR.matchWithFilter(2)) {
                                    jpVarR.deleteReaderFiles(he0Var2.b);
                                }
                                jpVarR.prepareForSaveToDB(lVar);
                                lVar.k0(jpVarR);
                                if (gr1Var.shelves == null) {
                                    gr1Var.shelves = new int[0];
                                }
                                int[] iArr2 = gr1Var.shelves;
                                jp jpVarR2 = he0Var3.r(lVar, jpVar.getId());
                                if (jpVarR2 != null) {
                                    jpVarR2.removeAllUserCategory();
                                    for (int i3 : iArr2) {
                                        qs1 qs1VarS = he0Var3.s(lVar, i3);
                                        if (qs1VarS != null) {
                                            jpVarR2.addLibraryUserCategory(qs1VarS);
                                        }
                                    }
                                }
                                i2++;
                            }
                        }
                        int[] iArr3 = ur1Var2.archivedBookIds;
                        if (iArr3 != null) {
                            for (int i4 : iArr3) {
                                jp jpVarR3 = he0Var3.r(lVar, i4);
                                if (jpVarR3 != null) {
                                    jpVarR3.delete(he0Var2.b);
                                    vr2 vr2VarM02 = lVar.m0(Cdo.class);
                                    vr2VarM02.h("bookId", Integer.valueOf(i4));
                                    vr2VarM02.g(Cdo.COL_IS_CHANGES_COMMITTED, Boolean.TRUE);
                                    vr2VarM02.m().a();
                                }
                            }
                        }
                        cx3 cx3Var = ur1Var2.wishlistDiff;
                        if (cx3Var != null) {
                            int[] iArr4 = cx3Var.toAdd;
                            if (iArr4 != null) {
                                he0Var3.g(lVar, iArr4);
                            }
                            int[] iArr5 = ur1Var2.wishlistDiff.toRemove;
                            if (iArr5 != null) {
                                for (int i5 : iArr5) {
                                    vr2 vr2VarM03 = lVar.m0(bx3.class);
                                    vr2VarM03.h("bookId", Integer.valueOf(i5));
                                    bx3 bx3Var = (bx3) vr2VarM03.p();
                                    if (bx3Var != null) {
                                        bx3Var.deleteFromRealm();
                                    }
                                }
                            }
                        }
                        int i6 = ur1Var2.activeBorrowedBookId;
                        if (i6 >= 0) {
                            if (aVar != null) {
                                ((ns1) aVar).b.a.h.h(i6);
                            }
                            if (he0Var2.O(lVar, ur1Var2.activeBorrowedBookId)) {
                                return;
                            }
                            ur1Var2.activeBorrowedBookId = -1;
                        }
                    }
                }, new cg0(lVarB, ns1Var, ur1Var), new l.a.InterfaceC0144a() { // from class: ud0
                    @Override // io.realm.l.a.InterfaceC0144a
                    public final void onError(Throwable th) {
                        l lVar = lVarB;
                        dg1.a aVar = ns1Var;
                        lVar.close();
                        if (aVar != null) {
                            ps1 ps1Var = ((ns1) aVar).b.a;
                            ps1Var.b = false;
                            ps1.a(ps1Var, ps1Var.a);
                        }
                    }
                });
            }
        }
    }
}
