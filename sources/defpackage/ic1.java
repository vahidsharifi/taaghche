package defpackage;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.CallSuper;
import ir.taaghche.downloader.service.HiltBroadcastReceiver;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ic1 extends HiltBroadcastReceiver {
    public volatile boolean a = false;
    public final Object b = new Object();

    @Override // ir.taaghche.downloader.service.HiltBroadcastReceiver, android.content.BroadcastReceiver
    @CallSuper
    public void onReceive(Context context, Intent intent) {
        if (!this.a) {
            synchronized (this.b) {
                if (!this.a) {
                    ((ba2) t81.d(context)).d();
                    this.a = true;
                }
            }
        }
        super.onReceive(context, intent);
    }
}
