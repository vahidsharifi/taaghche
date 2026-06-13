package defpackage;

import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.google.firebase.crashlytics.internal.settings.SettingsJsonConstants;

/* JADX INFO: loaded from: classes3.dex */
public class gk2 {

    @j83(SettingsJsonConstants.SESSION_KEY)
    private final String session;

    @j83("systemNotifications")
    private final ki3[] systemNotifications;

    @j83(CrashlyticsController.FIREBASE_TIMESTAMP)
    private final long timestamp;

    @j83("websiteSession")
    private final String websiteSession;

    public gk2(String str, String str2, long j, ki3[] ki3VarArr) {
        this.session = str;
        this.websiteSession = str2;
        this.timestamp = j;
        this.systemNotifications = ki3VarArr;
    }

    public final String getSession() {
        return this.session;
    }

    public final ki3[] getSystemNotifications() {
        return this.systemNotifications;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getWebsiteSession() {
        return this.websiteSession;
    }
}
