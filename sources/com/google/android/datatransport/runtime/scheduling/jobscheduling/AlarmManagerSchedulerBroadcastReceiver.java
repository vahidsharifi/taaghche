package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import com.google.firebase.messaging.Constants;
import defpackage.eh;
import defpackage.lr3;
import defpackage.mo3;
import defpackage.qr3;
import defpackage.ro3;
import defpackage.wk2;

/* JADX INFO: loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter(NotificationCompat.MessagingStyle.Message.KEY_EXTRAS_BUNDLE);
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter(Constants.FirelogAnalytics.PARAM_PRIORITY)).intValue();
        int i = intent.getExtras().getInt("attemptNumber");
        ro3.b(context);
        mo3.a aVarA = mo3.a();
        aVarA.b(queryParameter);
        aVarA.c(wk2.b(iIntValue));
        if (queryParameter2 != null) {
            ((eh.a) aVarA).b = Base64.decode(queryParameter2, 0);
        }
        qr3 qr3Var = ro3.a().d;
        qr3Var.e.execute(new lr3(qr3Var, aVarA.a(), i, new Runnable() { // from class: r4
            @Override // java.lang.Runnable
            public final void run() {
                int i2 = AlarmManagerSchedulerBroadcastReceiver.a;
            }
        }));
    }
}
