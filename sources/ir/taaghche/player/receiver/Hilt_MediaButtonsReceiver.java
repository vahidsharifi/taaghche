package ir.taaghche.player.receiver;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.CallSuper;
import defpackage.q12;
import defpackage.t81;
import ir.taaghche.downloader.service.HiltBroadcastReceiver;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Hilt_MediaButtonsReceiver extends HiltBroadcastReceiver {
    public volatile boolean a = false;
    public final Object b = new Object();

    @Override // ir.taaghche.downloader.service.HiltBroadcastReceiver, android.content.BroadcastReceiver
    @CallSuper
    public void onReceive(Context context, Intent intent) {
        if (!this.a) {
            synchronized (this.b) {
                if (!this.a) {
                    ((q12) t81.d(context)).c();
                    this.a = true;
                }
            }
        }
        super.onReceive(context, intent);
    }
}
