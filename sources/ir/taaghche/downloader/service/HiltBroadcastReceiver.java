package ir.taaghche.downloader.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.CallSuper;
import defpackage.kb;

/* JADX INFO: loaded from: classes3.dex */
public abstract class HiltBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    @CallSuper
    public void onReceive(Context context, Intent intent) {
        kb.f(context, "context");
        kb.f(intent, "intent");
    }
}
