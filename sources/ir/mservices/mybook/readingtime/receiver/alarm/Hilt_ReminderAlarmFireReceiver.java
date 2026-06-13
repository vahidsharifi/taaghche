package ir.mservices.mybook.readingtime.receiver.alarm;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.CallSuper;
import com.google.android.gms.stats.GCoreWakefulBroadcastReceiver;
import defpackage.du2;
import defpackage.t81;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Hilt_ReminderAlarmFireReceiver extends GCoreWakefulBroadcastReceiver {
    public volatile boolean a = false;
    public final Object b = new Object();

    @Override // android.content.BroadcastReceiver
    @CallSuper
    public void onReceive(Context context, Intent intent) {
        if (this.a) {
            return;
        }
        synchronized (this.b) {
            if (!this.a) {
                ((du2) t81.d(context)).b((ReminderAlarmFireReceiver) this);
                this.a = true;
            }
        }
    }
}
