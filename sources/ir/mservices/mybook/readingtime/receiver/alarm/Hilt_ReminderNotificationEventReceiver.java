package ir.mservices.mybook.readingtime.receiver.alarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.CallSuper;
import defpackage.t81;
import defpackage.tu2;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Hilt_ReminderNotificationEventReceiver extends BroadcastReceiver {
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
                ((tu2) t81.d(context)).i((ReminderNotificationEventReceiver) this);
                this.a = true;
            }
        }
    }
}
