package defpackage;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.CallSuper;
import ir.taaghche.core.session.HiltBroadcastReceiver;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ua1 extends HiltBroadcastReceiver {
    public volatile boolean a = false;
    public final Object b = new Object();

    @Override // ir.taaghche.core.session.HiltBroadcastReceiver, android.content.BroadcastReceiver
    @CallSuper
    public void onReceive(Context context, Intent intent) {
        if (!this.a) {
            synchronized (this.b) {
                if (!this.a) {
                    ((g80) t81.d(context)).j();
                    this.a = true;
                }
            }
        }
        super.onReceive(context, intent);
    }
}
