package com.webengage.sdk.android;

import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import io.adtrace.sdk.Constants;

/* JADX INFO: loaded from: classes2.dex */
public class n implements InstallReferrerStateListener {
    private Context a;
    private InstallReferrerClient b;

    public n(Context context) {
        this.a = context;
    }

    public void a() {
        InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(this.a).build();
        this.b = installReferrerClientBuild;
        installReferrerClientBuild.startConnection(this);
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public void onInstallReferrerServiceDisconnected() {
        Logger.w("WebEngage", "onInstallReferrerService Disconnected");
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public void onInstallReferrerSetupFinished(int i) {
        String str;
        if (i != 0) {
            if (i == 1) {
                str = "Connection couldn't be established";
            } else if (i != 2) {
                return;
            } else {
                str = "API not available on the current Play Store app";
            }
            Logger.e("WebEngage", str);
            return;
        }
        try {
            String installReferrer = this.b.getInstallReferrer().getInstallReferrer();
            Logger.d("WebEngage", "Referrer Url: " + installReferrer);
            Intent intent = new Intent();
            intent.putExtra(Constants.REFERRER, installReferrer);
            WebEngage.get().analytics().installed(intent);
        } catch (RemoteException e) {
            Logger.e("WebEngage", "Exception while getting install-referrer", e);
        }
        this.b.endConnection();
    }
}
