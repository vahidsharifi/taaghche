package defpackage;

import android.app.Application;
import android.content.Context;
import io.realm.l;
import ir.taaghche.core.utils.StorageNotFoundException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class rm0 implements nm0 {
    public static ArrayList<Integer> h = new ArrayList<>();
    public final Context a;
    public final d82 b;
    public final oi3 c;
    public final g60 d;
    public final om e;
    public final rt0 f;
    public boolean g = false;

    /* JADX INFO: loaded from: classes3.dex */
    public class a implements pm0 {
        public final /* synthetic */ oi3 a;
        public final /* synthetic */ rt0 b;

        public a(oi3 oi3Var, rt0 rt0Var) {
            this.a = oi3Var;
            this.b = rt0Var;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public class b implements gn0 {
        public final OutputStream a(String str, String str2, String str3) {
            try {
                if (!ma0.m(str) && !ma0.m(str2) && !ma0.m(str3)) {
                    String[] strArrSplit = str2.split(":");
                    String[] strArrSplit2 = str3.split(":");
                    if (strArrSplit.length == 2 && strArrSplit2.length == 2) {
                        String str4 = strArrSplit[1];
                        int iIntValue = Integer.valueOf(strArrSplit2[1]).intValue();
                        if (iIntValue != 3 && iIntValue != 4) {
                            return new FileOutputStream(str, true);
                        }
                        return new q53(str, str4);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            try {
                return new FileOutputStream(str, true);
            } catch (FileNotFoundException e2) {
                e2.printStackTrace();
                return null;
            }
        }

        public final int b(String str) {
            int iIntValue;
            if (!ma0.m(str)) {
                String[] strArrSplit = str.split(":");
                if (strArrSplit.length == 2 && ((iIntValue = Integer.valueOf(strArrSplit[1]).intValue()) == 3 || iIntValue == 4)) {
                    return 16;
                }
            }
            return 0;
        }
    }

    public rm0(Application application, oi3 oi3Var, om omVar, rt0 rt0Var) {
        Context applicationContext = application.getApplicationContext();
        this.a = applicationContext;
        this.c = oi3Var;
        this.d = oi3Var.g;
        this.e = omVar;
        this.f = rt0Var;
        d82 d82Var = new d82(applicationContext, i(applicationContext, oi3Var), new a(oi3Var, rt0Var), new b());
        this.b = d82Var;
        d82Var.f(this);
        d82Var.f(i(applicationContext, oi3Var));
    }

    @Override // defpackage.nm0
    public final void G0(wm0 wm0Var) {
    }

    public final int a(jp jpVar, String str, int i, String str2, boolean z) throws StorageNotFoundException {
        l lVarB;
        gf3 gf3Var;
        gf3 gf3Var2;
        jp jpVar2;
        boolean z2;
        wm0 wm0VarD = this.b.d(jpVar.getId() + ":" + str2);
        if (wm0VarD != null) {
            s(((xm0) wm0VarD).a);
        }
        int id = jpVar.getId();
        Context context = this.a;
        String str3 = (i == 1 || i == 2) ? ".pdf" : (i == 3 || i == 4) ? ".epub" : "";
        String string = new File(my0.c(context), id + "_" + i + str3).toString();
        zn znVar = new zn(-1, i, string, str2);
        int i2 = (m() && (i == 3 || i == 1)) ? z ? 11 : 10 : 0;
        he0 he0Var = (he0) this.c.c;
        synchronized (he0Var) {
            lVarB = he0Var.a.b();
            try {
                try {
                    lVarB.beginTransaction();
                    vr2 vr2VarM0 = lVarB.m0(jp.class);
                    vr2VarM0.h("id", Integer.valueOf(jpVar.getId()));
                    jpVar2 = (jp) vr2VarM0.p();
                } finally {
                }
            } catch (Exception e) {
                e = e;
            }
            try {
                if (jpVar2 == null) {
                    jpVar.setOwnershipState(i2);
                    jpVar.setCreationTime(System.currentTimeMillis());
                    jpVar.setReadPortion(-1.0d);
                    if (jpVar.save(lVarB)) {
                        vr2 vr2VarM02 = lVarB.m0(zn.class);
                        vr2VarM02.h("book.id", Integer.valueOf(jpVar.getId()));
                        vr2VarM02.h("type", 6);
                        if (((zn) vr2VarM02.p()) == null) {
                            this.e.a(jpVar, true);
                        }
                        z2 = true;
                    } else {
                        lVarB.a();
                        gf3 gf3Var3 = new gf3(false, true);
                        lVarB.close();
                        gf3Var2 = gf3Var3;
                    }
                } else {
                    jpVar2.setDownloadDate(new Date());
                    jpVar2.setOwnershipState(i2);
                    jpVar2.setReadPortion(-1.0d);
                    jpVar2.copyLastPosition(jpVar);
                    z2 = false;
                }
                if (i2 == 11) {
                    he0Var.O(lVarB, jpVar.getId());
                }
                if (i2 == 10) {
                    vr2 vr2VarM03 = lVarB.m0(bx3.class);
                    vr2VarM03.h("bookId", Integer.valueOf(jpVar.getId()));
                    bx3 bx3Var = (bx3) vr2VarM03.p();
                    if (bx3Var != null) {
                        bx3Var.deleteFromRealm();
                    }
                }
                lVarB.g();
                gf3Var = new gf3(true, z2);
            } catch (Exception e2) {
                e = e2;
                pa.d(e);
                pa.i(e);
                lVarB.a();
                gf3Var = new gf3(false, false);
            }
            gf3Var2 = gf3Var;
        }
        if (!gf3Var2.isSuccess) {
            return -1;
        }
        int i3 = ((xm0) this.b.a(str, string, jpVar.getId() + ":" + str2, jpVar.getId() + ":" + i, 202)).a;
        znVar.setDownloadId(i3);
        dg1 dg1Var = this.c.c;
        int id2 = jpVar.getId();
        boolean z3 = gf3Var2.isNewBook;
        he0 he0Var2 = (he0) dg1Var;
        synchronized (he0Var2) {
            lVarB = he0Var2.a.b();
            try {
                try {
                    lVarB.beginTransaction();
                    vr2 vr2VarM04 = lVarB.m0(jp.class);
                    vr2VarM04.h("id", Integer.valueOf(id2));
                    jp jpVar3 = (jp) vr2VarM04.p();
                    if (jpVar3 == null) {
                        lVarB.close();
                    } else {
                        jpVar3.setDownloadDate(new Date());
                        jpVar3.deleteReaderFiles(he0Var2.b);
                        jpVar3.addFile(lVarB, znVar, false);
                        lVarB.g();
                        he0Var2.G((jp) lVarB.Z(jpVar3), z3 ? 2 : 1);
                    }
                } catch (Exception e3) {
                    pa.d(e3);
                    pa.i(e3);
                    lVarB.a();
                }
            } finally {
            }
        }
        this.f.d(new t82(jpVar.getId(), i, gf3Var2.isNewBook));
        return i3;
    }

    public final boolean b(jp jpVar, zn znVar) {
        int i;
        String string = null;
        wm0 wm0VarF = znVar.getDownloadId() > 0 ? f(znVar.getDownloadId()) : null;
        if (wm0VarF != null && (i = ((xm0) wm0VarF).f) != 130) {
            if (i == 120) {
                this.b.h(znVar.getDownloadId(), this.g ? 202 : 200);
            }
            return false;
        }
        Context context = this.a;
        int id = jpVar.getId();
        int id2 = znVar.getId();
        try {
            string = new File(my0.c(context), id + "_" + id2 + "_8.mp3").toString();
        } catch (StorageNotFoundException e) {
            e.printStackTrace();
        }
        if (string == null) {
            return false;
        }
        String link = znVar.getLink();
        String strC = c(jpVar, znVar);
        if (this.b.d(strC) != null) {
            s(((xm0) this.b.d(strC)).a);
        }
        znVar.setDownloadId(((xm0) this.b.a(link, string, strC, strC, this.g ? 202 : 200)).a);
        znVar.setStoragePath(string);
        ((he0) this.c.c).c0(znVar);
        return true;
    }

    public final String c(jp jpVar, zn znVar) {
        return jpVar.getId() + ":8:" + znVar.getId();
    }

    public final Integer d(wm0 wm0Var) {
        if (Integer.valueOf(wm0Var.e().toString().split(":")[1]).intValue() == 8) {
            return Integer.valueOf(wm0Var.e().toString().split(":")[2]);
        }
        return -1;
    }

    public final Integer e(wm0 wm0Var) {
        return Integer.valueOf(wm0Var.e().toString().split(":")[0]);
    }

    public final wm0 f(int i) {
        return this.b.a.c.c(i);
    }

    public final int g(wm0 wm0Var) {
        long jD = wm0Var.d();
        long jB = wm0Var.b();
        if (jD <= 0 || jB <= 0) {
            return 0;
        }
        int iRound = Math.round((jB / jD) * 100.0f);
        if (iRound > 100) {
            return 100;
        }
        if (iRound < 0) {
            return 0;
        }
        return iRound;
    }

    public final Integer h(wm0 wm0Var) {
        return Integer.valueOf(wm0Var.e().toString().split(":")[1]);
    }

    public abstract ca2 i(Context context, oi3 oi3Var);

    public final String j() {
        return my0.c(this.a) + "//taaghche.apk";
    }

    public final boolean k(jp jpVar) {
        if (!jpVar.hasAudioFileOnLocal()) {
            return false;
        }
        Iterator<zn> it = jpVar.getAudioFilesOnLocal().iterator();
        while (it.hasNext()) {
            wm0 wm0VarF = f(it.next().getDownloadId());
            if (wm0VarF != null && ((xm0) wm0VarF).f == 140) {
                return true;
            }
        }
        return false;
    }

    public final boolean l(jp jpVar) {
        if (!jpVar.hasAudioFileOnLocal()) {
            return false;
        }
        Iterator<zn> it = jpVar.getAudioFilesOnLocal().iterator();
        while (it.hasNext()) {
            wm0 wm0VarF = f(it.next().getDownloadId());
            if (wm0VarF == null || ((xm0) wm0VarF).f != 140) {
                return false;
            }
        }
        return true;
    }

    public final boolean m() {
        g1 g1VarD = this.d.d();
        String str = g1VarD.email;
        if (str == null || str.isEmpty()) {
            String str2 = g1VarD.phone;
            if (str2 == null || str2.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public final boolean n(wm0 wm0Var) {
        return wm0Var != null && Integer.parseInt(wm0Var.e().toString().split(":")[0]) == -3;
    }

    @Override // defpackage.nm0
    public final void n0(wm0 wm0Var, int i) {
        if (wm0Var.getStatus() != 140 || i == 252) {
            return;
        }
        if (h(wm0Var).intValue() == 8) {
            this.f.d(new we(e(wm0Var).intValue(), d(wm0Var).intValue()));
        }
        this.f.e(new yn(e(wm0Var).intValue()));
        h(wm0Var).intValue();
        o();
    }

    public abstract void o();

    public final boolean p(int i) {
        if (f(i) == null) {
            return false;
        }
        return this.b.e(i);
    }

    public final void q(nm0 nm0Var) {
        this.b.f(nm0Var);
    }

    public final boolean r(int i) {
        if (f(i) == null) {
            return false;
        }
        return s(i);
    }

    public final boolean s(int i) {
        if (f(i) == null) {
            return false;
        }
        nene.downloadmanager.core.a aVar = this.b.a;
        aVar.a(aVar.c.c(i));
        nene.downloadmanager.core.a aVar2 = this.b.a;
        aVar2.e(aVar2.c.c(i));
        return true;
    }

    public abstract void t();

    public final void u(nm0 nm0Var) {
        dz dzVar = this.b.a.e;
        int iIndexOf = dzVar.a.indexOf(nm0Var);
        if (iIndexOf == -1) {
            nm0Var.toString();
        } else {
            dzVar.a.remove(iIndexOf);
        }
    }
}
