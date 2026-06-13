package defpackage;

import android.content.BroadcastReceiver;

/* JADX INFO: loaded from: classes.dex */
public final class q94 implements Runnable {
    public final /* synthetic */ BroadcastReceiver.PendingResult a;

    public q94(BroadcastReceiver.PendingResult pendingResult) {
        this.a = pendingResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BroadcastReceiver.PendingResult pendingResult = this.a;
        if (pendingResult != null) {
            pendingResult.finish();
        }
    }
}
