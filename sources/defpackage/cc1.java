package defpackage;

import androidx.annotation.CallSuper;
import defpackage.vc0;
import ir.mservices.mybook.core.MyBookApplication;
import ir.taaghche.core.app.TaaghcheBaseApplication;

/* JADX INFO: loaded from: classes.dex */
public abstract class cc1 extends TaaghcheBaseApplication implements i51 {
    public boolean d = false;
    public final pc e = new pc(new a());

    public class a implements k70 {
        public a() {
        }

        public final Object a() {
            vc0.e eVarA = vc0.a();
            eVarA.a(new qc(cc1.this));
            return eVarA.b();
        }
    }

    @Override // defpackage.i51
    public final Object i() {
        return this.e.i();
    }

    @Override // android.app.Application
    @CallSuper
    public void onCreate() {
        if (!this.d) {
            this.d = true;
            ((f62) i()).h((MyBookApplication) this);
        }
        super.onCreate();
    }
}
