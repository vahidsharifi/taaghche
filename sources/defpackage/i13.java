package defpackage;

import defpackage.jp;
import io.realm.l;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i13 implements jp.a, l.a.InterfaceC0144a, l.a.b {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i13(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override // io.realm.l.a.b
    public final void m() {
        he0 he0Var = (he0) this.a;
        l lVar = (l) this.b;
        int i = he0.f;
        he0Var.getClass();
        lVar.close();
        he0Var.b.d(new v2());
    }

    @Override // jp.a
    public final void onDeleteAudioFiles(zn znVar, boolean z) {
        j13 j13Var = (j13) this.a;
        uc2 uc2Var = (uc2) this.b;
        kb.f(j13Var, "this$0");
        kb.f(uc2Var, "$orderBookResponse");
        if (((he0) j13Var.b.c).c0(znVar) && z) {
            dg1 dg1Var = j13Var.b.c;
            jp jpVarH = j13Var.h();
            he0 he0Var = (he0) dg1Var;
            synchronized (he0Var) {
                l lVarB = he0Var.a.b();
                try {
                    try {
                        vr2 vr2VarM0 = lVarB.m0(jp.class);
                        vr2VarM0.h("id", Integer.valueOf(jpVarH.getId()));
                        jp jpVar = (jp) vr2VarM0.p();
                        if (jpVar == null) {
                            lVarB.close();
                        } else {
                            lVarB.beginTransaction();
                            jpVar.deleteAudioFiles(he0Var.b);
                            jp jpVar2 = (jp) lVarB.Z(jpVar);
                            jpVar2.setFiles(jpVarH.getFiles());
                            jpVar2.swapSampleAudioFiles(uc2Var.tracks);
                            j13Var.t(jpVar2);
                            lVarB.g();
                            lVarB.close();
                        }
                    } catch (Exception e) {
                        pa.d(e);
                        pa.i(e);
                        lVarB.a();
                        lVarB.close();
                    }
                } catch (Throwable th) {
                    lVarB.close();
                    throw th;
                }
            }
        }
    }

    @Override // io.realm.l.a.InterfaceC0144a
    public final void onError(Throwable th) {
        l lVar = (l) this.a;
        Runnable runnable = (Runnable) this.b;
        int i = he0.f;
        lVar.close();
        if (runnable != null) {
            runnable.run();
        }
    }
}
