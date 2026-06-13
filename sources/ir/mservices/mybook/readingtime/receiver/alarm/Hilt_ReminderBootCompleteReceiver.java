package ir.mservices.mybook.readingtime.receiver.alarm;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.CallSuper;
import defpackage.hu2;
import defpackage.t81;
import ir.taaghche.downloader.service.HiltBroadcastReceiver;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Hilt_ReminderBootCompleteReceiver extends HiltBroadcastReceiver {
    public volatile boolean a = false;
    public final Object b = new Object();

    @Override // ir.taaghche.downloader.service.HiltBroadcastReceiver, android.content.BroadcastReceiver
    @CallSuper
    public void onReceive(Context context, Intent intent) {
        if (!this.a) {
            synchronized (this.b) {
                if (!this.a) {
                    ((hu2) t81.d(context)).e((ReminderBootCompleteReceiver) this);
                    this.a = true;
                }
            }
        }
        super.onReceive(context, intent);
    }
}
