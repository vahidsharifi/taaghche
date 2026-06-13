package defpackage;

import android.app.Application;
import android.app.Service;
import defpackage.vc0;

/* JADX INFO: loaded from: classes2.dex */
public final class r83 implements i51<Object> {
    public final Service a;
    public vc0.i b;

    /* JADX INFO: loaded from: classes.dex */
    public interface a {
        q83 a();
    }

    public r83(Service service) {
        this.a = service;
    }

    @Override // defpackage.i51
    public final Object i() {
        if (this.b == null) {
            Application application = this.a.getApplication();
            y53.b(application instanceof i51, "Hilt service must be attached to an @AndroidEntryPoint Application. Found: %s", application.getClass());
            q83 q83VarA = ((a) je0.p(application, a.class)).a();
            Service service = this.a;
            vc0.h hVar = (vc0.h) q83VarA;
            hVar.getClass();
            service.getClass();
            this.b = new vc0.i(hVar.a);
        }
        return this.b;
    }
}
