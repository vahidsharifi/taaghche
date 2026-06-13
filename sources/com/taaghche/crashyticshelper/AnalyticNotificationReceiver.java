package com.taaghche.crashyticshelper;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import defpackage.f5;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public class AnalyticNotificationReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        String string;
        String action = intent.getAction();
        if (action == null || !action.equals("ir.mservices.mybook.TG_NOTIFICATION_ACTION_DISMISS") || (extras = intent.getExtras()) == null || (string = extras.getString("ir.mservices.mybook.TG_NOTIFICATION_EXTRA_DISMISS", null)) == null || string.isEmpty()) {
            return;
        }
        f5 f5VarA = f5.a(context);
        context.getString(R.string.notif);
        context.getString(R.string.notif_dismissed);
        f5VarA.getClass();
    }
}
