package ir.mservices.mybook.readingtime.service;

import android.app.Service;
import androidx.annotation.CallSuper;
import defpackage.fu2;
import defpackage.i51;
import defpackage.r83;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Hilt_ReminderAlarmService extends Service implements i51 {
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
            ((fu2) i()).b((ReminderAlarmService) this);
        }
        super.onCreate();
    }
}
