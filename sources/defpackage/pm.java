package defpackage;

import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.Uri;
import defpackage.om;
import io.realm.l;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public final class pm implements Runnable {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ om.b b;

    public class a implements Runnable {
        public final /* synthetic */ File a;

        public a(File file) {
            this.a = file;
        }

        @Override // java.lang.Runnable
        public final void run() {
            zn znVar;
            int i = om.f;
            om.b bVar = pm.this.b;
            dg1 dg1Var = om.this.e;
            int i2 = bVar.d;
            String path = this.a.getPath();
            he0 he0Var = (he0) dg1Var;
            synchronized (he0Var) {
                znVar = new zn(-2, 6, path, null);
                l lVarB = he0Var.a.b();
                try {
                    vr2 vr2VarM0 = lVarB.m0(jp.class);
                    vr2VarM0.h("id", Integer.valueOf(i2));
                    jp jpVar = (jp) vr2VarM0.p();
                    if (jpVar == null) {
                        znVar = null;
                    } else {
                        jpVar.addFile(lVarB, znVar, true);
                    }
                } finally {
                    lVarB.close();
                }
            }
            if (znVar != null) {
                om.this.a.put(znVar.getBook().getId(), Uri.parse(znVar.getStoragePath()));
                l2.c(om.this.a.get(znVar.getBook().getId()));
            }
        }
    }

    public class b implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            System.exit(0);
        }
    }

    public pm(om.b bVar, Bitmap bitmap) {
        this.b = bVar;
        this.a = bitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm.run():void");
    }
}
