package defpackage;

import io.realm.l;
import ir.taaghche.worker.myworkers.HighlightPullWorker;
import java.util.ArrayList;
import java.util.UUID;
import retrofit.Callback;
import retrofit.RetrofitError;
import retrofit.client.Response;

/* JADX INFO: loaded from: classes3.dex */
public final class m91 implements Callback<l91> {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ HighlightPullWorker c;

    public m91(HighlightPullWorker highlightPullWorker, int i, int i2) {
        this.c = highlightPullWorker;
        this.a = i;
        this.b = i2;
    }

    @Override // retrofit.Callback
    public final void failure(RetrofitError retrofitError) {
        pa.c("HighlightPullWorker::failure");
        this.c.a(false);
    }

    @Override // retrofit.Callback
    public final void success(l91 l91Var, Response response) {
        final l91 l91Var2 = l91Var;
        if (l91Var2 != null) {
            dg1 dg1Var = this.c.d;
            final int i = this.a;
            final int i2 = this.b;
            final he0 he0Var = (he0) dg1Var;
            synchronized (he0Var) {
                l lVarB = he0Var.a.b();
                l.a aVar = new l.a() { // from class: ge0
                    @Override // io.realm.l.a
                    public final void e(l lVar) {
                        ArrayList arrayList;
                        int i3;
                        he0 he0Var2 = he0Var;
                        int i4 = i2;
                        l91 l91Var3 = l91Var2;
                        int i5 = i;
                        he0Var2.getClass();
                        vr2 vr2VarM0 = lVar.m0(jp.class);
                        vr2VarM0.h("id", Integer.valueOf(i4));
                        jp jpVar = (jp) vr2VarM0.p();
                        if (jpVar == null) {
                            lVar.a();
                            return;
                        }
                        int iIncrement = as2.increment(lVar.m0(Cdo.class).u());
                        ArrayList arrayList2 = new ArrayList();
                        g91[] g91VarArr = l91Var3.events;
                        if (g91VarArr != null) {
                            int length = g91VarArr.length - 1;
                            while (length >= 0) {
                                g91 g91Var = l91Var3.events[length];
                                String str = g91Var.serverId;
                                if (str == null || arrayList2.contains(str)) {
                                    arrayList = arrayList2;
                                    i3 = length;
                                } else {
                                    f91 f91Var = g91Var.data;
                                    arrayList2.add(g91Var.serverId);
                                    if (g91Var.isUpdateType()) {
                                        vr2 vr2VarM02 = lVar.m0(Cdo.class);
                                        vr2VarM02.h("accountId", Integer.valueOf(i5));
                                        vr2VarM02.h("bookId", Integer.valueOf(i4));
                                        vr2VarM02.j(Cdo.COL_NOTE, f91Var.note);
                                        vr2VarM02.h(Cdo.COL_CHAPTER_INDEX, Integer.valueOf(f91Var.chapterIndex));
                                        arrayList = arrayList2;
                                        i3 = length;
                                        vr2VarM02.i(Cdo.COL_START_ATOM_ID, Long.valueOf(f91Var.startAtomId));
                                        vr2VarM02.h(Cdo.COL_START_OFFSET, Integer.valueOf(f91Var.startOffset));
                                        vr2VarM02.i(Cdo.COL_END_ATOM_ID, Long.valueOf(f91Var.endAtomId));
                                        vr2VarM02.h(Cdo.COL_END_OFFSET, Integer.valueOf(f91Var.endOffset));
                                        vr2VarM02.h(Cdo.COL_COLOR_INDEX, Integer.valueOf(f91Var.colorIndex));
                                        if (((Cdo) vr2VarM02.p()) != null) {
                                            lVar.k0(jpVar);
                                        } else {
                                            vr2 vr2VarM03 = lVar.m0(Cdo.class);
                                            vr2VarM03.j(Cdo.COL_SERVER_ID, g91Var.serverId);
                                            vr2VarM03.h("bookId", Integer.valueOf(i4));
                                            Cdo cdo = (Cdo) vr2VarM03.p();
                                            if (cdo == null) {
                                                Cdo cdo2 = new Cdo();
                                                cdo2.setId(iIncrement);
                                                cdo2.setLocalId(UUID.randomUUID().toString());
                                                cdo2.setServerId(g91Var.serverId);
                                                cdo2.setStartAtomId(f91Var.startAtomId);
                                                cdo2.setStartOffset(f91Var.startOffset);
                                                cdo2.setEndAtomId(f91Var.endAtomId);
                                                cdo2.setEndOffset(f91Var.endOffset);
                                                cdo2.setChapterIndex(f91Var.chapterIndex);
                                                cdo2.setColorIndex(f91Var.colorIndex);
                                                cdo2.setNote(f91Var.note);
                                                cdo2.setCreationDate(f91Var.creationDate);
                                                cdo2.setChangesCommitted(true);
                                                cdo2.setState(0);
                                                cdo2.setAccountId(i5);
                                                cdo2.setBookId(i4);
                                                lVar.k0(cdo2);
                                                iIncrement++;
                                            } else if (cdo.isChangesCommitted()) {
                                                cdo.setServerId(g91Var.serverId);
                                                cdo.setColorIndex(f91Var.colorIndex);
                                                cdo.setChapterIndex(f91Var.chapterIndex);
                                                cdo.setStartAtomId(f91Var.startAtomId);
                                                cdo.setStartOffset(f91Var.startOffset);
                                                cdo.setEndAtomId(f91Var.endAtomId);
                                                cdo.setEndOffset(f91Var.endOffset);
                                                cdo.setNote(f91Var.note);
                                            }
                                        }
                                    } else {
                                        arrayList = arrayList2;
                                        i3 = length;
                                        if (g91Var.isDeleteType()) {
                                            vr2 vr2VarM04 = lVar.m0(Cdo.class);
                                            vr2VarM04.j(Cdo.COL_SERVER_ID, g91Var.serverId);
                                            vr2VarM04.h("bookId", Integer.valueOf(i4));
                                            Cdo cdo3 = (Cdo) vr2VarM04.p();
                                            if (cdo3 != null) {
                                                cdo3.deleteFromRealm();
                                            }
                                        }
                                    }
                                    length = i3 - 1;
                                    arrayList2 = arrayList;
                                }
                                length = i3 - 1;
                                arrayList2 = arrayList;
                            }
                        }
                        jpVar.setHighlightVersionNumber(l91Var3.versionNo);
                        lVar.k0(jpVar);
                    }
                };
                lVarB.getClass();
                lVarB.f0(aVar, new k6(lVarB), new ri(lVarB));
            }
            if (l91Var2.hasMore) {
                this.c.f.g(this.b);
            }
        }
        pa.c("HighlightPullWorker::success");
        this.c.a(true);
    }
}
