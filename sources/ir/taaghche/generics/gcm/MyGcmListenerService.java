package ir.taaghche.generics.gcm;

import androidx.preference.PreferenceManager;
import com.google.firebase.messaging.Constants;
import com.google.firebase.messaging.RemoteMessage;
import com.webengage.sdk.android.WebEngage;
import defpackage.c51;
import defpackage.dc1;
import defpackage.kx3;
import defpackage.ma0;
import defpackage.qm2;
import io.adtrace.sdk.AdTrace;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class MyGcmListenerService extends dc1 {
    public kx3 d;

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList, java.util.List<qm2$a>] */
    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onMessageReceived(RemoteMessage remoteMessage) {
        super.onMessageReceived(remoteMessage);
        Map<String, String> data = remoteMessage.getData();
        if (data != null) {
            if (data.containsKey("source") && "webengage".equals(data.get("source"))) {
                WebEngage.get().receive(data);
                return;
            }
            if (qm2.b == null) {
                qm2.b = new qm2();
            }
            qm2 qm2Var = qm2.b;
            data.get(Constants.FirelogAnalytics.PARAM_MESSAGE_ID);
            String str = data.get("data");
            qm2Var.getClass();
            Iterator it = qm2.a.iterator();
            while (it.hasNext()) {
                ((qm2.a) it.next()).a(str);
            }
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onNewToken(String str) {
        try {
            WebEngage.get().setRegistrationID(str);
            if (ma0.m(str)) {
                return;
            }
            String strA = c51.a(this);
            PreferenceManager.getDefaultSharedPreferences(this).edit().putString("token", str).apply();
            if (ma0.m(strA) || !strA.equals(str)) {
                this.d.e(true);
                AdTrace.setPushToken(str, this);
            }
        } catch (Exception unused) {
        }
    }
}
