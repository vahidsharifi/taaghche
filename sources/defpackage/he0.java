package defpackage;

import defpackage.dg1;
import defpackage.yc2;
import io.realm.RealmFieldType;
import io.realm.a;
import io.realm.internal.UncheckedRow;
import io.realm.l;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class he0 implements dg1 {
    public static final /* synthetic */ int f = 0;
    public final dr2 a;
    public final rt0 b;
    public ArrayList<dg1.b> c = new ArrayList<>();
    public ArrayList<dg1.c> d = new ArrayList<>();
    public final g60 e;

    public he0(dr2 dr2Var, g60 g60Var, rt0 rt0Var) {
        this.a = dr2Var;
        this.b = rt0Var;
        this.e = g60Var;
    }

    public final synchronized Cdo A(int i, ak2 ak2Var) {
        if (!wv2.l()) {
            return null;
        }
        int iE = this.e.e();
        l lVarB = this.a.b();
        try {
            String[] strArr = {Cdo.COL_CHAPTER_INDEX, Cdo.COL_START_ATOM_ID, Cdo.COL_START_OFFSET};
            cd3 cd3Var = cd3.ASCENDING;
            cd3[] cd3VarArr = {cd3Var, cd3Var, cd3Var};
            vr2 vr2VarM0 = lVarB.m0(Cdo.class);
            vr2VarM0.h("bookId", Integer.valueOf(i));
            vr2VarM0.h("accountId", Integer.valueOf(iE));
            vr2VarM0.h("state", 0);
            vr2VarM0.a();
            vr2VarM0.w();
            vr2VarM0.r(Cdo.COL_CHAPTER_INDEX, ak2Var.a);
            vr2VarM0.y();
            vr2VarM0.h(Cdo.COL_CHAPTER_INDEX, Integer.valueOf(ak2Var.a));
            vr2VarM0.w();
            long j = ak2Var.b;
            vr2VarM0.b.b();
            yx0 yx0VarJ = vr2VarM0.d.j(Cdo.COL_START_ATOM_ID, RealmFieldType.INTEGER);
            vr2VarM0.c.j(yx0VarJ.d(), yx0VarJ.e(), j);
            vr2VarM0.y();
            vr2VarM0.h(Cdo.COL_CHAPTER_INDEX, Integer.valueOf(ak2Var.a));
            vr2VarM0.i(Cdo.COL_START_ATOM_ID, Long.valueOf(ak2Var.b));
            vr2VarM0.w();
            vr2VarM0.r(Cdo.COL_START_OFFSET, ak2Var.c);
            vr2VarM0.f();
            wr2 wr2VarO = vr2VarM0.o(strArr, cd3VarArr);
            if (wr2VarO.size() == 0) {
                return null;
            }
            UncheckedRow uncheckedRowF = wr2VarO.d.f();
            if (uncheckedRowF == null) {
                throw new IndexOutOfBoundsException("No results were found.");
            }
            return (Cdo) lVarB.Z((Cdo) wr2VarO.a.E(wr2VarO.b, wr2VarO.c, uncheckedRowF));
        } finally {
            lVarB.close();
        }
    }

    public final synchronized uu2 B() {
        try {
            l lVarB = this.a.b();
            try {
                vr2 vr2VarM0 = lVarB.m0(uu2.class);
                vr2VarM0.h("id", 0);
                uu2 uu2Var = (uu2) vr2VarM0.p();
                if (uu2Var == null) {
                    lVarB.close();
                    return null;
                }
                uu2 uu2Var2 = (uu2) lVarB.Z(uu2Var);
                lVarB.close();
                return uu2Var2;
            } catch (Throwable th) {
                if (lVarB != null) {
                    try {
                        lVarB.close();
                    } catch (Throwable unused) {
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
            e.printStackTrace();
            return null;
        }
    }

    public final synchronized void C(List<em1> list) {
        if (list == null) {
            return;
        }
        if (wv2.l()) {
            int i = list.size() > 0 ? list.get(0).bookId : -1;
            l lVarB = this.a.b();
            try {
                try {
                    lVarB.beginTransaction();
                    O(lVarB, i);
                    lVarB.g();
                } catch (Exception e) {
                    pa.d(e);
                    pa.i(e);
                    lVarB.a();
                }
            } finally {
                lVarB.close();
            }
        }
    }

    public final boolean D(int i) {
        l lVarB = this.a.b();
        try {
            vr2 vr2VarM0 = lVarB.m0(jp.class);
            vr2VarM0.h("id", Integer.valueOf(i));
            boolean z = vr2VarM0.d() != 0;
            lVarB.close();
            return z;
        } catch (Throwable th) {
            if (lVarB != null) {
                try {
                    lVarB.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    public final synchronized boolean E(int i) {
        boolean z;
        try {
            l lVarB = this.a.b();
            try {
                vr2 vr2VarM0 = lVarB.m0(bx3.class);
                vr2VarM0.h("bookId", Integer.valueOf(i));
                z = vr2VarM0.d() > 0;
                lVarB.close();
            } catch (Throwable th) {
                if (lVarB != null) {
                    try {
                        lVarB.close();
                    } catch (Throwable unused) {
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
            e.printStackTrace();
            return false;
        }
        return z;
    }

    public final void F(int i, int i2) {
        G(p(i), i2);
    }

    public final void G(jp jpVar, int i) {
        Iterator<dg1.b> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().K0(jpVar, i);
        }
    }

    public final void H(d92 d92Var, int i) {
        Iterator<dg1.c> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().S0(d92Var, i);
        }
    }

    public final void I(dg1.c cVar) {
        ArrayList<dg1.c> arrayList = new ArrayList<>();
        this.d = arrayList;
        if (arrayList.contains(cVar)) {
            return;
        }
        this.d.add(cVar);
    }

    public final boolean J(jp jpVar, dg1.d dVar) {
        l lVarB = this.a.b();
        try {
            vr2 vr2VarM0 = lVarB.m0(jp.class);
            vr2VarM0.h("id", Integer.valueOf(jpVar.getId()));
            jp jpVar2 = (jp) vr2VarM0.p();
            if (jpVar2 == null) {
                return true;
            }
            lVarB.beginTransaction();
            int iDelete = jpVar2.delete(this.b);
            vr2 vr2VarM02 = lVarB.m0(Cdo.class);
            vr2VarM02.h("bookId", Integer.valueOf(jpVar.getId()));
            vr2VarM02.g(Cdo.COL_IS_CHANGES_COMMITTED, Boolean.TRUE);
            vr2VarM02.m().a();
            dVar.c(jpVar.getId());
            lVarB.g();
            if (iDelete != -1) {
                G(jpVar, 3);
                this.b.d(new rm(jpVar, true));
            }
            return iDelete != -1;
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
            lVarB.a();
            return false;
        } finally {
            lVarB.close();
        }
    }

    public final synchronized boolean K(jp jpVar, dg1.d dVar) {
        int iDeleteAudioFiles;
        l lVarB = this.a.b();
        try {
            try {
                vr2 vr2VarM0 = lVarB.m0(jp.class);
                vr2VarM0.h("id", Integer.valueOf(jpVar.getId()));
                jp jpVar2 = (jp) vr2VarM0.p();
                if (jpVar2 == null) {
                    return true;
                }
                if (jpVar2.getOwnershipState() == 0) {
                    return J(jpVar, dVar);
                }
                lVarB.beginTransaction();
                if (jpVar2.isAudioBook()) {
                    iDeleteAudioFiles = jpVar2.deleteAudioFiles(this.b);
                } else {
                    int iDeleteReaderFiles = jpVar2.deleteReaderFiles(this.b);
                    jpVar2.setHighlightVersionNumber("");
                    vr2 vr2VarM02 = lVarB.m0(Cdo.class);
                    vr2VarM02.h("bookId", Integer.valueOf(jpVar.getId()));
                    vr2VarM02.g(Cdo.COL_IS_CHANGES_COMMITTED, Boolean.TRUE);
                    vr2VarM02.m().a();
                    iDeleteAudioFiles = iDeleteReaderFiles;
                }
                lVarB.g();
                if (iDeleteAudioFiles != -1) {
                    G((jp) lVarB.Z(jpVar2), 1);
                    this.b.d(new rm((jp) lVarB.Z(jpVar2), false));
                }
                return iDeleteAudioFiles != -1;
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
                lVarB.a();
                return false;
            }
        } finally {
            lVarB.close();
        }
    }

    public final synchronized void L(jp jpVar) {
        rt0 rt0Var;
        dp dpVar;
        l lVarB = this.a.b();
        try {
            try {
                lVarB.beginTransaction();
                vr2 vr2VarM0 = lVarB.m0(bx3.class);
                vr2VarM0.h("bookId", Integer.valueOf(jpVar.getId()));
                bx3 bx3Var = (bx3) vr2VarM0.p();
                if (bx3Var != null) {
                    bx3Var.deleteFromRealm();
                }
                lVarB.g();
                lVarB.close();
                rt0Var = this.b;
                dpVar = new dp(jpVar);
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
                e.printStackTrace();
                lVarB.a();
                lVarB.close();
                rt0Var = this.b;
                dpVar = new dp(jpVar);
            }
            rt0Var.e(dpVar);
        } catch (Throwable th) {
            lVarB.close();
            this.b.e(new dp(jpVar));
            throw th;
        }
    }

    public final void M(jp jpVar, Runnable runnable) {
        rt0 rt0Var;
        dp dpVar;
        l lVarB = this.a.b();
        try {
            try {
                lVarB.beginTransaction();
                vr2 vr2VarM0 = lVarB.m0(bx3.class);
                vr2VarM0.h("bookId", Integer.valueOf(jpVar.getId()));
                bx3 bx3Var = (bx3) vr2VarM0.p();
                if (bx3Var != null) {
                    bx3Var.deleteFromRealm();
                    runnable.run();
                }
                lVarB.g();
                lVarB.close();
                rt0Var = this.b;
                dpVar = new dp(jpVar);
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
                e.printStackTrace();
                lVarB.a();
                lVarB.close();
                rt0Var = this.b;
                dpVar = new dp(jpVar);
            }
            rt0Var.e(dpVar);
        } catch (Throwable th) {
            lVarB.close();
            this.b.e(new dp(jpVar));
            throw th;
        }
    }

    public final void N(final d92 d92Var, final Runnable runnable) {
        final l lVarB = this.a.b();
        final boolean[] zArr = {false};
        lVarB.f0(new dg0(d92Var, zArr, 3), new l.a.b() { // from class: ce0
            @Override // io.realm.l.a.b
            public final void m() {
                he0 he0Var = this.a;
                l lVar = lVarB;
                boolean[] zArr2 = zArr;
                d92 d92Var2 = d92Var;
                Runnable runnable2 = runnable;
                he0Var.getClass();
                lVar.close();
                if (zArr2[0]) {
                    he0Var.H(d92Var2, 2);
                } else {
                    he0Var.H(d92Var2, 1);
                }
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        }, new i13(lVarB, runnable));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean O(l lVar, int i) {
        vr2 vr2VarM0 = lVar.m0(jp.class);
        vr2VarM0.h(jp.COL_OWNERSHIP_STATE, 11);
        vr2VarM0.x("id", Integer.valueOf(i));
        boolean z = false;
        vr2VarM0.x(jp.COL_PRESENT_FILE_FILTER, 0);
        yc2.a aVar = new yc2.a();
        while (aVar.hasNext()) {
            if (((jp) aVar.next()).matchWithFilter(5)) {
                z = true;
            }
        }
        return z;
    }

    public final void P(int i, Runnable runnable) {
        vr2 vr2VarM0;
        l lVarB = this.a.b();
        try {
            try {
                lVarB.beginTransaction();
                vr2VarM0 = lVarB.m0(bx3.class);
                vr2VarM0.h("bookId", Integer.valueOf(i));
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
                e.printStackTrace();
                lVarB.a();
            }
            if (((bx3) vr2VarM0.p()) != null) {
                lVarB.a();
                return;
            }
            bx3 bx3Var = new bx3();
            bx3Var.setBookId(i);
            lVarB.k0(bx3Var);
            lVarB.g();
            runnable.run();
        } finally {
            lVarB.close();
        }
    }

    public final synchronized void Q(int i, boolean z) {
        jp jpVar;
        l lVarB = this.a.b();
        try {
            try {
                vr2 vr2VarM0 = lVarB.m0(jp.class);
                vr2VarM0.h("id", Integer.valueOf(i));
                jpVar = (jp) vr2VarM0.p();
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
                e.printStackTrace();
                if (lVarB != null && lVarB.N()) {
                    lVarB.a();
                }
            }
            if (jpVar == null) {
                lVarB.a();
                return;
            }
            lVarB.beginTransaction();
            jpVar.setOnDesk(z);
            lVarB.g();
        } finally {
            lVarB.close();
        }
    }

    public final synchronized void R(int i, long j) {
        jp jpVar;
        l lVarB = this.a.b();
        try {
            try {
                vr2 vr2VarM0 = lVarB.m0(jp.class);
                vr2VarM0.h("id", Integer.valueOf(i));
                jpVar = (jp) vr2VarM0.p();
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
                e.printStackTrace();
                if (lVarB != null && lVarB.N()) {
                    lVarB.a();
                }
            }
            if (jpVar == null) {
                lVarB.a();
                return;
            }
            lVarB.beginTransaction();
            jpVar.setLastReadingTime(j);
            jpVar.setLastActivityTime(j);
            lVarB.g();
        } finally {
            lVarB.close();
        }
    }

    public final synchronized void S(int i, boolean z) {
        jp jpVar;
        l lVarB = this.a.b();
        try {
            try {
                vr2 vr2VarM0 = lVarB.m0(jp.class);
                vr2VarM0.h("id", Integer.valueOf(i));
                jpVar = (jp) vr2VarM0.p();
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
                e.printStackTrace();
                if (lVarB != null && lVarB.N()) {
                    lVarB.a();
                }
            }
            if (jpVar == null) {
                lVarB.a();
                return;
            }
            lVarB.beginTransaction();
            jpVar.setPinnedToDesk(z);
            lVarB.g();
        } finally {
            lVarB.close();
        }
    }

    public final synchronized void T(int i, boolean z, ap2 ap2Var) {
        U(i, z, ap2Var, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v1, types: [io.realm.a] */
    /* JADX WARN: Type inference failed for: r0v3, types: [io.realm.a, io.realm.l] */
    public final synchronized void U(int i, boolean z, ap2 ap2Var, Runnable runnable) {
        jp jpVar;
        ?? L = wv2.l();
        if (L == 0) {
            return;
        }
        try {
            L = this.a.b();
            try {
                L.beginTransaction();
                vr2 vr2VarM0 = L.m0(jp.class);
                vr2VarM0.h("id", Integer.valueOf(i));
                jpVar = (jp) vr2VarM0.p();
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
                e.printStackTrace();
                if (L != 0 && L.N()) {
                    L.a();
                }
            }
            if (jpVar == null) {
                L.a();
                return;
            }
            if (z) {
                jpVar.setRead(true);
                if (ap2Var != null) {
                    jpVar.setDoneDate(ap2Var.finishDate);
                    jpVar.setDoneTime(ap2Var.finishTime);
                }
            } else {
                jpVar.setRead(false);
            }
            L.k0(jpVar);
            L.g();
            if (runnable != null) {
                runnable.run();
            }
            F(i, 1);
        } finally {
            L.close();
        }
    }

    public final wr2<jp> V(int i, vr2<jp> vr2Var) {
        cd3 cd3Var = cd3.DESCENDING;
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? vr2Var.m() : vr2Var.n(jp.COL_LAST_ACTIVITY_TIME, cd3Var) : vr2Var.n(jp.COL_READ_PORTION, cd3Var) : vr2Var.n("title", cd3.ASCENDING) : vr2Var.n(jp.COL_LAST_READING_TIME, cd3Var) : vr2Var.n(jp.COL_CREATION_TIME, cd3Var);
    }

    public final synchronized void W(int i, int i2, int i3) {
        jp jpVarR;
        l lVarB = this.a.b();
        try {
            try {
                jpVarR = r(lVarB, i);
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
                lVarB.a();
            }
            if (jpVarR == null) {
                return;
            }
            lVarB.beginTransaction();
            jpVarR.setLastAudioFileIndex(i2);
            jpVarR.setLastAudioFilePosition(i3);
            lVarB.k0(jpVarR);
            lVarB.g();
        } finally {
            lVarB.close();
        }
    }

    public final synchronized void X(int i, int i2, int i3) {
        jp jpVarR;
        l lVarB = this.a.b();
        try {
            try {
                jpVarR = r(lVarB, i);
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
                lVarB.a();
            }
            if (jpVarR == null) {
                return;
            }
            lVarB.beginTransaction();
            if (i2 > 0) {
                i2--;
            }
            jpVarR.setReadPortion((jpVarR.getPassedDuration(i2) + ((long) i3)) / jpVarR.getTotalDuration(false));
            lVarB.k0(jpVarR);
            lVarB.g();
        } finally {
            lVarB.close();
        }
    }

    public final synchronized void Y(int i) {
        l lVarB = this.a.b();
        try {
            try {
                jp jpVarR = r(lVarB, i);
                if (jpVarR == null) {
                    return;
                }
                lVarB.beginTransaction();
                jpVarR.setLastReadingTime(System.currentTimeMillis());
                jpVarR.setLastActivityTime(System.currentTimeMillis());
                lVarB.k0(jpVarR);
                lVarB.g();
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
                lVarB.a();
            }
        } finally {
            lVarB.close();
        }
    }

    public final synchronized void Z(jp jpVar, int i) {
        if (wv2.l()) {
            jpVar.setDownloadDate(new Date());
            jpVar.setOwnershipState(i);
            l lVarB = this.a.b();
            vr2 vr2VarM0 = lVarB.m0(jp.class);
            vr2VarM0.h("id", Integer.valueOf(jpVar.getId()));
            boolean z = false;
            z = false;
            if (((jp) vr2VarM0.p()) == null) {
                jpVar.setLastOpenedDate();
                for (int i2 = 0; i2 < jpVar.getAudioFileOnServer().size(); i2++) {
                    jpVar.getAudioFileOnServer().get(i2).setDownloadId(-4);
                }
                jpVar.addFiles(lVarB, jpVar.getAudioFileOnServer());
                z = true;
            } else if (jpVar.hasAnyReaderFile()) {
                try {
                    try {
                        lVarB.beginTransaction();
                        if (jpVar.hasAudioFileOnServer()) {
                            for (int i3 = 0; i3 < jpVar.getAudioFileOnServer().size(); i3++) {
                                jpVar.getAudioFileOnServer().get(i3).setDownloadId(jpVar.getAudioFilesOnLocal().get(i3).getDownloadId());
                            }
                        }
                        lVarB.k0(jpVar);
                        lVarB.g();
                    } catch (Exception unused) {
                        lVarB.a();
                    }
                    lVarB.close();
                } catch (Throwable th) {
                    lVarB.close();
                    throw th;
                }
            } else {
                for (int i4 = 0; i4 < jpVar.getAudioFileOnServer().size(); i4++) {
                    jpVar.getAudioFileOnServer().get(i4).setDownloadId(-4);
                }
                jpVar.addFiles(lVarB, jpVar.getAudioFileOnServer());
            }
            if (i == 10) {
                L(jpVar);
            }
            F(jpVar.getId(), z ? 2 : 1);
            this.b.d(new q82(jpVar.getId(), z));
        }
    }

    @Override // defpackage.dg1
    public final void a(dg1.b bVar) {
        if (this.c.contains(bVar)) {
            this.c.remove(bVar);
        }
    }

    public final void a0(dg1.c cVar) {
        if (this.d.contains(cVar)) {
            this.d.remove(cVar);
        }
    }

    @Override // defpackage.dg1
    public final void b(dg1.b bVar) {
        ArrayList<dg1.b> arrayList = new ArrayList<>();
        this.c = arrayList;
        if (arrayList.contains(bVar)) {
            return;
        }
        this.c.add(bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [io.realm.a, io.realm.l] */
    /* JADX WARN: Type inference failed for: r0v2, types: [io.realm.a] */
    /* JADX WARN: Type inference failed for: r0v3, types: [rt0] */
    public final synchronized void b0(jp jpVar) {
        jpVar.getTitle();
        ?? B = this.a.b();
        try {
            try {
                B.beginTransaction();
                B.k0(jpVar);
                B.g();
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
                e.printStackTrace();
                B.a();
            }
            B.close();
            B = this.b;
            B.d(new go(jpVar.getId(), jpVar.isAudioBook()));
        } finally {
        }
    }

    @Override // defpackage.dg1
    public final synchronized void c(d92 d92Var, Runnable runnable) {
        N(d92Var, runnable);
    }

    public final boolean c0(zn znVar) {
        boolean z;
        l lVarB = this.a.b();
        try {
            try {
                lVarB.beginTransaction();
                lVarB.k0(znVar);
                lVarB.g();
                z = true;
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
                z = false;
            }
            return z;
        } finally {
            lVarB.close();
        }
    }

    @Override // defpackage.dg1
    public final synchronized void d() {
        l lVarB = this.a.b();
        try {
            try {
                lVarB.e0(new g6(lVarB));
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
            }
        } finally {
        }
    }

    public final synchronized void d0(Cdo cdo) {
        if (cdo.getId() <= 0) {
            return;
        }
        l lVarB = this.a.b();
        try {
            try {
                lVarB.beginTransaction();
                cdo.setChangesCommitted(false);
                lVarB.k0(cdo);
                lVarB.g();
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
                e.printStackTrace();
                lVarB.a();
            }
        } finally {
            lVarB.close();
        }
    }

    public final synchronized boolean e(int i, Cdo cdo) {
        if (!wv2.l()) {
            return false;
        }
        l lVarB = this.a.b();
        int iE = this.e.e();
        try {
            try {
                lVarB.beginTransaction();
                cdo.setId(as2.increment(lVarB.m0(Cdo.class).u()));
                cdo.setChangesCommitted(false);
                cdo.setAccountId(iE);
                cdo.setBookId(i);
                cdo.setLocalId(UUID.randomUUID().toString());
                lVarB.k0(cdo);
                lVarB.g();
                return true;
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
                e.printStackTrace();
                lVarB.a();
                return false;
            }
        } finally {
            lVarB.close();
        }
    }

    public final synchronized void e0(uu2 uu2Var) {
        l lVarB;
        try {
            lVarB = this.a.b();
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
            e.printStackTrace();
        }
        try {
            vr2 vr2VarM0 = lVarB.m0(uu2.class);
            vr2VarM0.h("id", Integer.valueOf(uu2Var.getId()));
            uu2 uu2Var2 = (uu2) vr2VarM0.p();
            if (uu2Var2 == null) {
                lVarB.a();
                lVarB.close();
                return;
            }
            lVarB.beginTransaction();
            uu2Var2.setTitle(uu2Var.getTitle());
            uu2Var2.setHour(uu2Var.getHour());
            uu2Var2.setMinute(uu2Var.getMinute());
            uu2Var2.setRepeatingDays(uu2Var.getRepeatingDays());
            uu2Var2.setRepeating(uu2Var.hasRepeating());
            lVarB.g();
            lVarB.close();
        } catch (Throwable th) {
            if (lVarB != null) {
                try {
                    lVarB.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    public final synchronized void f(up2 up2Var) {
        l lVarB = this.a.b();
        try {
            try {
                lVarB.beginTransaction();
                up2Var.setId(as2.increment(lVarB.m0(up2.class).u()));
                lVarB.j0(up2Var);
                lVarB.g();
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
            }
        } finally {
        }
    }

    public final void g(l lVar, int[] iArr) {
        for (int i : iArr) {
            bx3 bx3Var = new bx3();
            bx3Var.setBookId(i);
            lVar.k0(bx3Var);
        }
    }

    /* JADX WARN: Not initialized variable reg: 0, insn: 0x0064: INVOKE (r0 I:io.realm.a) VIRTUAL call: io.realm.a.close():void A[Catch: all -> 0x0068, MD:():void (m), TRY_ENTER] (LINE:20), block:B:24:0x0064 */
    public final synchronized List<jp> h(int i, int i2, boolean z, int i3) {
        a aVarClose;
        try {
            l lVarB = this.a.b();
            try {
                vr2<jp> vr2VarM0 = lVarB.m0(jp.class);
                vr2VarM0.h(jp.COL_OWNERSHIP_STATE, 11);
                if (z) {
                    vr2VarM0.h(jp.COL_PRESENT_FILE_FILTER, 1);
                }
                wr2<jp> wr2VarV = V(i3, vr2VarM0);
                if (i >= wr2VarV.size()) {
                    ArrayList arrayList = new ArrayList();
                    lVarB.close();
                    return arrayList;
                }
                List<jp> listA0 = lVarB.a0(wr2VarV.subList(i, Math.min(wr2VarV.size(), i2 + i)));
                lVarB.close();
                return listA0;
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
                e.printStackTrace();
                ArrayList arrayList2 = new ArrayList();
                lVarB.close();
                return arrayList2;
            }
        } catch (Throwable th) {
            aVarClose.close();
            throw th;
        }
    }

    public final synchronized List<jp> i() {
        List<jp> listA0;
        try {
            l lVarB = this.a.b();
            try {
                vr2 vr2VarM0 = lVarB.m0(jp.class);
                vr2VarM0.g(jp.COL_IS_ON_DESK, Boolean.TRUE);
                listA0 = lVarB.a0(vr2VarM0.n(jp.COL_LAST_READING_TIME, cd3.DESCENDING));
                lVarB.close();
            } catch (Throwable th) {
                if (lVarB != null) {
                    try {
                        lVarB.close();
                    } catch (Throwable unused) {
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
            e.printStackTrace();
            return new ArrayList();
        }
        return listA0;
    }

    /* JADX WARN: Not initialized variable reg: 0, insn: 0x0062: INVOKE (r0 I:io.realm.a) VIRTUAL call: io.realm.a.close():void A[Catch: all -> 0x0066, MD:():void (m), TRY_ENTER] (LINE:20), block:B:21:0x0062 */
    public final synchronized List<jp> j(int i, int i2) {
        a aVarClose;
        try {
            l lVarB = this.a.b();
            try {
                vr2 vr2VarM0 = lVarB.m0(jp.class);
                vr2VarM0.g(jp.COL_READ, Boolean.TRUE);
                vr2VarM0.x(jp.COL_OWNERSHIP_STATE, 0);
                wr2 wr2VarN = vr2VarM0.n(jp.COL_DONE_TIME, cd3.DESCENDING);
                if (i >= wr2VarN.size()) {
                    ArrayList arrayList = new ArrayList();
                    lVarB.close();
                    return arrayList;
                }
                List<jp> listA0 = lVarB.a0(wr2VarN.subList(i, Math.min(wr2VarN.size(), i2 + i)));
                lVarB.close();
                return listA0;
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
                e.printStackTrace();
                ArrayList arrayList2 = new ArrayList();
                lVarB.close();
                return arrayList2;
            }
        } catch (Throwable th) {
            aVarClose.close();
            throw th;
        }
    }

    public final synchronized long k() {
        vr2 vr2VarM0;
        l lVarB = this.a.b();
        try {
            vr2VarM0 = lVarB.m0(jp.class);
            vr2VarM0.j("type", "Audio");
        } finally {
            lVarB.close();
        }
        return vr2VarM0.d();
    }

    /* JADX WARN: Not initialized variable reg: 0, insn: 0x009d: INVOKE (r0 I:io.realm.a) VIRTUAL call: io.realm.a.close():void A[Catch: all -> 0x00a1, MD:():void (m), TRY_ENTER] (LINE:28), block:B:34:0x009d */
    public final synchronized List<jp> l(int i, int i2, int i3, boolean z, int i4) {
        a aVarClose;
        try {
            l lVarB = this.a.b();
            String str = lVarB.b.c;
            try {
                vr2<jp> vr2VarM0 = lVarB.m0(jp.class);
                vr2VarM0.x(jp.COL_OWNERSHIP_STATE, 0);
                if (i3 == 1) {
                    vr2VarM0.j("type", "Text");
                } else if (i3 == 2) {
                    vr2VarM0.j("type", "Audio");
                } else if (i3 == 4) {
                    vr2VarM0.g(jp.COL_IS_ON_DESK, Boolean.TRUE);
                }
                if (z) {
                    if (i3 == 4) {
                        vr2VarM0.g(jp.COL_ARE_AUDIO_FILSE_DOWNLOADED, Boolean.TRUE);
                        vr2VarM0.y();
                        vr2VarM0.h(jp.COL_PRESENT_FILE_FILTER, 1);
                    } else {
                        vr2VarM0.h(jp.COL_PRESENT_FILE_FILTER, 1);
                    }
                }
                wr2<jp> wr2VarV = V(i4, vr2VarM0);
                if (i >= wr2VarV.size()) {
                    ArrayList arrayList = new ArrayList();
                    lVarB.close();
                    return arrayList;
                }
                List<jp> listA0 = lVarB.a0(wr2VarV.subList(i, Math.min(wr2VarV.size(), i2 + i)));
                lVarB.close();
                return listA0;
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
                e.printStackTrace();
                ArrayList arrayList2 = new ArrayList();
                lVarB.close();
                return arrayList2;
            }
        } catch (Throwable th) {
            aVarClose.close();
            throw th;
        }
    }

    public final synchronized long m() {
        vr2 vr2VarM0;
        l lVarB = this.a.b();
        try {
            vr2VarM0 = lVarB.m0(jp.class);
            vr2VarM0.j("type", "Text");
            vr2VarM0.x(jp.COL_OWNERSHIP_STATE, 0);
        } finally {
            lVarB.close();
        }
        return vr2VarM0.d();
    }

    /* JADX WARN: Not initialized variable reg: 0, insn: 0x005e: INVOKE (r0 I:io.realm.a) VIRTUAL call: io.realm.a.close():void A[Catch: all -> 0x0062, MD:():void (m), TRY_ENTER] (LINE:20), block:B:21:0x005e */
    public final synchronized List<jp> n(int i, int i2, int i3) {
        a aVarClose;
        try {
            l lVarB = this.a.b();
            try {
                vr2<jp> vr2VarM0 = lVarB.m0(jp.class);
                vr2VarM0.g(jp.COL_READ, Boolean.FALSE);
                vr2VarM0.x(jp.COL_OWNERSHIP_STATE, 0);
                wr2<jp> wr2VarV = V(i3, vr2VarM0);
                if (i >= wr2VarV.size()) {
                    ArrayList arrayList = new ArrayList();
                    lVarB.close();
                    return arrayList;
                }
                List<jp> listA0 = lVarB.a0(wr2VarV.subList(i, Math.min(wr2VarV.size(), i2 + i)));
                lVarB.close();
                return listA0;
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
                e.printStackTrace();
                ArrayList arrayList2 = new ArrayList();
                lVarB.close();
                return arrayList2;
            }
        } catch (Throwable th) {
            aVarClose.close();
            throw th;
        }
    }

    public final synchronized List<jp> o(int i, int i2) {
        l lVarB = this.a.b();
        try {
            vr2 vr2VarM0 = lVarB.m0(jp.class);
            vr2VarM0.h(jp.COL_PRESENT_FILE_FILTER, 2);
            wr2 wr2VarN = vr2VarM0.n(jp.COL_LAST_READING_TIME, cd3.DESCENDING);
            if (i >= wr2VarN.size()) {
                return new ArrayList();
            }
            return lVarB.a0(wr2VarN.subList(i, Math.min(wr2VarN.size(), i2 + i)));
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
            e.printStackTrace();
            return new ArrayList();
        } finally {
            lVarB.close();
        }
    }

    public final synchronized jp p(int i) {
        try {
            l lVarB = this.a.b();
            try {
                jp jpVarR = r(lVarB, i);
                if (jpVarR == null) {
                    lVarB.close();
                    return null;
                }
                jp jpVar = (jp) lVarB.Z(jpVarR);
                lVarB.close();
                return jpVar;
            } catch (Throwable th) {
                if (lVarB != null) {
                    try {
                        lVarB.close();
                    } catch (Throwable unused) {
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
            e.printStackTrace();
            return null;
        }
    }

    public final synchronized zn q(int i) {
        try {
            l lVarB = this.a.b();
            try {
                vr2 vr2VarM0 = lVarB.m0(zn.class);
                vr2VarM0.h("id", Integer.valueOf(i));
                zn znVar = (zn) vr2VarM0.p();
                if (znVar == null) {
                    lVarB.close();
                    return null;
                }
                zn znVar2 = (zn) lVarB.Z(znVar);
                lVarB.close();
                return znVar2;
            } catch (Throwable th) {
                if (lVarB != null) {
                    try {
                        lVarB.close();
                    } catch (Throwable unused) {
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
            e.printStackTrace();
            return null;
        }
    }

    public final jp r(l lVar, int i) {
        vr2 vr2VarM0 = lVar.m0(jp.class);
        vr2VarM0.h("id", Integer.valueOf(i));
        return (jp) vr2VarM0.p();
    }

    public final qs1 s(l lVar, int i) {
        vr2 vr2VarM0 = lVar.m0(qs1.class);
        vr2VarM0.h("id", Integer.valueOf(i));
        return (qs1) vr2VarM0.p();
    }

    public final synchronized Cdo t(int i) {
        try {
            l lVarB = this.a.b();
            try {
                vr2 vr2VarM0 = lVarB.m0(Cdo.class);
                vr2VarM0.h("id", Integer.valueOf(i));
                Cdo cdo = (Cdo) vr2VarM0.p();
                if (cdo == null) {
                    lVarB.close();
                    return null;
                }
                Cdo cdo2 = (Cdo) lVarB.Z(cdo);
                lVarB.close();
                return cdo2;
            } catch (Throwable th) {
                if (lVarB != null) {
                    try {
                        lVarB.close();
                    } catch (Throwable unused) {
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
            e.printStackTrace();
            return null;
        }
    }

    public final synchronized Cdo[] u(int i) {
        if (!wv2.l()) {
            return new Cdo[0];
        }
        int iE = this.e.e();
        l lVarB = this.a.b();
        try {
            String[] strArr = {Cdo.COL_CHAPTER_INDEX, Cdo.COL_START_ATOM_ID, Cdo.COL_START_OFFSET};
            cd3 cd3Var = cd3.ASCENDING;
            cd3[] cd3VarArr = {cd3Var, cd3Var, cd3Var};
            vr2 vr2VarM0 = lVarB.m0(Cdo.class);
            vr2VarM0.h("bookId", Integer.valueOf(i));
            vr2VarM0.h("accountId", Integer.valueOf(iE));
            vr2VarM0.h("state", 0);
            List listA0 = lVarB.a0(vr2VarM0.o(strArr, cd3VarArr));
            Cdo[] cdoArr = new Cdo[listA0.size()];
            listA0.toArray(cdoArr);
            return cdoArr;
        } finally {
            lVarB.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized List<qs1> v() {
        ArrayList arrayList;
        l lVarB = this.a.b();
        try {
            try {
                wr2 wr2VarB = lVarB.m0(qs1.class).m().b();
                arrayList = new ArrayList();
                yc2.a aVar = new yc2.a();
                while (aVar.hasNext()) {
                    qs1 qs1Var = (qs1) aVar.next();
                    qs1 qs1Var2 = (qs1) lVarB.Z(qs1Var);
                    qs1Var2.setBookCount(qs1Var.getBooks().size());
                    arrayList.add(qs1Var2);
                }
            } catch (Exception e) {
                pa.d(e);
                e.printStackTrace();
                lVarB.close();
                return new ArrayList();
            }
        } finally {
            lVarB.close();
        }
        return arrayList;
    }

    /* JADX WARN: Not initialized variable reg: 0, insn: 0x0062: INVOKE (r0 I:io.realm.a) VIRTUAL call: io.realm.a.close():void A[Catch: all -> 0x0066, MD:():void (m), TRY_ENTER] (LINE:20), block:B:24:0x0062 */
    public final synchronized List<jp> w(int i, int i2, int i3, boolean z, int i4) {
        a aVarClose;
        try {
            l lVarB = this.a.b();
            try {
                vr2<jp> vr2VarM0 = lVarB.m0(jp.class);
                vr2VarM0.h("libraryUserCategories.id", Integer.valueOf(i));
                if (z) {
                    vr2VarM0.h(jp.COL_PRESENT_FILE_FILTER, 1);
                }
                wr2<jp> wr2VarV = V(i4, vr2VarM0);
                if (i2 >= wr2VarV.size()) {
                    ArrayList arrayList = new ArrayList();
                    lVarB.close();
                    return arrayList;
                }
                List<jp> listA0 = lVarB.a0(wr2VarV.subList(i2, Math.min(wr2VarV.size(), i3 + i2)));
                lVarB.close();
                return listA0;
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
                e.printStackTrace();
                ArrayList arrayList2 = new ArrayList();
                lVarB.close();
                return arrayList2;
            }
        } catch (Throwable th) {
            aVarClose.close();
            throw th;
        }
    }

    public final synchronized Cdo x(int i, ak2 ak2Var) {
        if (!wv2.l()) {
            return null;
        }
        int iE = this.e.e();
        l lVarB = this.a.b();
        try {
            String[] strArr = {Cdo.COL_CHAPTER_INDEX, Cdo.COL_START_ATOM_ID, Cdo.COL_START_OFFSET};
            cd3 cd3Var = cd3.ASCENDING;
            cd3[] cd3VarArr = {cd3Var, cd3Var, cd3Var};
            vr2 vr2VarM0 = lVarB.m0(Cdo.class);
            vr2VarM0.h("bookId", Integer.valueOf(i));
            vr2VarM0.h("accountId", Integer.valueOf(iE));
            vr2VarM0.h("state", 0);
            vr2VarM0.a();
            int i2 = ak2Var.a;
            vr2VarM0.b.b();
            yx0 yx0VarJ = vr2VarM0.d.j(Cdo.COL_CHAPTER_INDEX, RealmFieldType.INTEGER);
            vr2VarM0.c.i(yx0VarJ.d(), yx0VarJ.e(), i2);
            vr2VarM0.y();
            vr2VarM0.h(Cdo.COL_CHAPTER_INDEX, Integer.valueOf(ak2Var.a));
            vr2VarM0.q(Cdo.COL_START_ATOM_ID, ak2Var.b);
            vr2VarM0.y();
            vr2VarM0.h(Cdo.COL_CHAPTER_INDEX, Integer.valueOf(ak2Var.a));
            vr2VarM0.i(Cdo.COL_START_ATOM_ID, Long.valueOf(ak2Var.b));
            vr2VarM0.r(Cdo.COL_START_OFFSET, ak2Var.c);
            vr2VarM0.f();
            wr2 wr2VarO = vr2VarM0.o(strArr, cd3VarArr);
            if (wr2VarO.size() == 0) {
                return null;
            }
            UncheckedRow uncheckedRowD = wr2VarO.d.d();
            if (uncheckedRowD == null) {
                throw new IndexOutOfBoundsException("No results were found.");
            }
            return (Cdo) lVarB.Z((Cdo) wr2VarO.a.E(wr2VarO.b, wr2VarO.c, uncheckedRowD));
        } finally {
            lVarB.close();
        }
    }

    public final synchronized d92 y(int i) {
        l lVarB = this.a.b();
        try {
            try {
                vr2 vr2VarM0 = lVarB.m0(d92.class);
                vr2VarM0.h("id", Integer.valueOf(i));
                d92 d92Var = (d92) vr2VarM0.p();
                if (d92Var == null) {
                    return null;
                }
                return (d92) lVarB.Z(d92Var);
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
                e.printStackTrace();
                return null;
            }
        } finally {
            lVarB.close();
        }
        lVarB.close();
    }

    public final synchronized int z(int i) {
        vr2 vr2VarM0;
        l lVarB = this.a.b();
        try {
            vr2VarM0 = lVarB.m0(d92.class);
            if (i == -1) {
                vr2VarM0.s(d92.COL_USER_ID, new Integer[]{0, -1});
            } else {
                vr2VarM0.s(d92.COL_USER_ID, new Integer[]{0, -1, Integer.valueOf(i)});
            }
            vr2VarM0.g(d92.COL_SEEN, Boolean.FALSE);
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
            e.printStackTrace();
            return 0;
        } finally {
            lVarB.close();
        }
        return (int) vr2VarM0.d();
    }
}
