package defpackage;

import android.widget.RemoteViewsService;
import androidx.annotation.CallSuper;
import ir.mservices.mybook.widget.TextWidgetService;

/* JADX INFO: loaded from: classes2.dex */
public abstract class rd1 extends RemoteViewsService implements i51 {
    public volatile r83 a;
    public final Object b = new Object();
    public boolean c = false;

    @Override // defpackage.i51
    public final Object i() {
        if (this.a == null) {
            synchronized (this.b) {
                if (this.a == null) {
                    this.a = new r83(this);
                }
            }
        }
        return this.a.i();
    }

    @Override // android.app.Service
    @CallSuper
    public final void onCreate() {
        if (!this.c) {
            this.c = true;
            ((nk3) i()).c((TextWidgetService) this);
        }
        super.onCreate();
    }
}
