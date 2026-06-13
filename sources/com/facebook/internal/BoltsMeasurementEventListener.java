package com.facebook.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.facebook.c;
import defpackage.p12;
import defpackage.xb;

/* JADX INFO: loaded from: classes.dex */
public class BoltsMeasurementEventListener extends BroadcastReceiver {
    public static BoltsMeasurementEventListener b;
    public Context a;

    public BoltsMeasurementEventListener(Context context) {
        this.a = context.getApplicationContext();
    }

    public final void finalize() throws Throwable {
        try {
            LocalBroadcastManager.getInstance(this.a).unregisterReceiver(this);
        } finally {
            super.finalize();
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        xb xbVar = new xb(context, (String) null);
        StringBuilder sbA = p12.a("bf_");
        sbA.append(intent.getStringExtra("event_name"));
        String string = sbA.toString();
        Bundle bundleExtra = intent.getBundleExtra("event_args");
        Bundle bundle = new Bundle();
        for (String str : bundleExtra.keySet()) {
            bundle.putString(str.replaceAll("[^0-9a-zA-Z _-]", "-").replaceAll("^[ -]*", "").replaceAll("[ -]*$", ""), (String) bundleExtra.get(str));
        }
        if (c.a()) {
            xbVar.d(string, bundle);
        }
    }
}
