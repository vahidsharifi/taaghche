package io.adtrace.sdk;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AdTraceInstance {
    private IActivityHandler activityHandler;
    private String basePath;
    private String gdprPath;
    private List<IRunActivityHandler> preLaunchActionsArray;
    private String pushToken;
    private Boolean startEnabled = null;
    private boolean startOffline = false;
    private boolean enableLocation = false;

    public class a implements Runnable {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            new SharedPreferencesManager(this.a).setSendingReferrersAsNotSent();
        }
    }

    public class b implements IRunActivityHandler {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public b(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // io.adtrace.sdk.IRunActivityHandler
        public final void run(ActivityHandler activityHandler) {
            activityHandler.addSessionCallbackParameterI(this.a, this.b);
        }
    }

    public class c implements IRunActivityHandler {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public c(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // io.adtrace.sdk.IRunActivityHandler
        public final void run(ActivityHandler activityHandler) {
            activityHandler.addSessionPartnerParameterI(this.a, this.b);
        }
    }

    public class d implements IRunActivityHandler {
        public final /* synthetic */ String a;

        public d(String str) {
            this.a = str;
        }

        @Override // io.adtrace.sdk.IRunActivityHandler
        public final void run(ActivityHandler activityHandler) {
            activityHandler.removeSessionCallbackParameterI(this.a);
        }
    }

    public class e implements IRunActivityHandler {
        public final /* synthetic */ String a;

        public e(String str) {
            this.a = str;
        }

        @Override // io.adtrace.sdk.IRunActivityHandler
        public final void run(ActivityHandler activityHandler) {
            activityHandler.removeSessionPartnerParameterI(this.a);
        }
    }

    public class f implements IRunActivityHandler {
        @Override // io.adtrace.sdk.IRunActivityHandler
        public final void run(ActivityHandler activityHandler) {
            activityHandler.resetSessionCallbackParametersI();
        }
    }

    public class g implements IRunActivityHandler {
        @Override // io.adtrace.sdk.IRunActivityHandler
        public final void run(ActivityHandler activityHandler) {
            activityHandler.resetSessionPartnerParametersI();
        }
    }

    public class h implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;
        public final /* synthetic */ long c;

        public h(Context context, String str, long j) {
            this.a = context;
            this.b = str;
            this.c = j;
        }

        @Override // java.lang.Runnable
        public final void run() {
            new SharedPreferencesManager(this.a).saveRawReferrer(this.b, this.c);
        }
    }

    public class i implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;

        public i(Context context, String str) {
            this.a = context;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            new SharedPreferencesManager(this.a).savePushToken(this.b);
        }
    }

    public class j implements Runnable {
        public final /* synthetic */ Context a;

        public j(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            new SharedPreferencesManager(this.a).setGdprForgetMe();
        }
    }

    private boolean checkActivityHandler() {
        return checkActivityHandler(null);
    }

    private boolean isInstanceEnabled() {
        Boolean bool = this.startEnabled;
        return bool == null || bool.booleanValue();
    }

    private void saveGdprForgetMe(Context context) {
        Util.runInBackground(new j(context));
    }

    private void savePushToken(String str, Context context) {
        Util.runInBackground(new i(context, str));
    }

    private void saveRawReferrer(String str, long j2, Context context) {
        Util.runInBackground(new h(context, str, j2));
    }

    private void setSendingReferrersAsNotSent(Context context) {
        Util.runInBackground(new a(context));
    }

    public void addSessionCallbackParameter(String str, String str2) {
        if (checkActivityHandler("adding session callback parameter")) {
            this.activityHandler.addSessionCallbackParameter(str, str2);
            return;
        }
        if (this.preLaunchActionsArray == null) {
            this.preLaunchActionsArray = new ArrayList();
        }
        this.preLaunchActionsArray.add(new b(str, str2));
    }

    public void addSessionPartnerParameter(String str, String str2) {
        if (checkActivityHandler("adding session partner parameter")) {
            this.activityHandler.addSessionPartnerParameter(str, str2);
            return;
        }
        if (this.preLaunchActionsArray == null) {
            this.preLaunchActionsArray = new ArrayList();
        }
        this.preLaunchActionsArray.add(new c(str, str2));
    }

    public void appWillOpenUrl(Uri uri) {
        if (checkActivityHandler()) {
            this.activityHandler.readOpenUrl(uri, System.currentTimeMillis());
        }
    }

    public void enableLocation(boolean z) {
        if (checkActivityHandler(z, "location enabled", "location disabled")) {
            this.activityHandler.enableLocation(z);
        } else {
            this.enableLocation = z;
        }
    }

    public void gdprForgetMe(Context context) {
        saveGdprForgetMe(context);
        if (checkActivityHandler("gdpr") && this.activityHandler.isEnabled()) {
            this.activityHandler.gdprForgetMe();
        }
    }

    public String getAdid() {
        if (checkActivityHandler()) {
            return this.activityHandler.getAdid();
        }
        return null;
    }

    public AdTraceAttribution getAttribution() {
        if (checkActivityHandler()) {
            return this.activityHandler.getAttribution();
        }
        return null;
    }

    public String getSdkVersion() {
        return Util.getSdkVersion();
    }

    public boolean isEnabled() {
        return !checkActivityHandler() ? isInstanceEnabled() : this.activityHandler.isEnabled();
    }

    public void onCreate(AdTraceConfig adTraceConfig) {
        if (adTraceConfig == null) {
            AdTraceFactory.getLogger().error("AdTraceConfig missing", new Object[0]);
            return;
        }
        if (!adTraceConfig.isValid()) {
            AdTraceFactory.getLogger().error("AdTraceConfig not initialized correctly", new Object[0]);
            return;
        }
        if (this.activityHandler != null) {
            AdTraceFactory.getLogger().error("AdTrace already initialized", new Object[0]);
            return;
        }
        adTraceConfig.preLaunchActionsArray = this.preLaunchActionsArray;
        adTraceConfig.pushToken = this.pushToken;
        adTraceConfig.startEnabled = this.startEnabled;
        adTraceConfig.startOffline = this.startOffline;
        adTraceConfig.basePath = this.basePath;
        adTraceConfig.gdprPath = this.gdprPath;
        this.activityHandler = AdTraceFactory.getActivityHandler(adTraceConfig);
        setSendingReferrersAsNotSent(adTraceConfig.context);
    }

    public void onPause() {
        if (checkActivityHandler()) {
            this.activityHandler.onPause();
        }
    }

    public void onResume() {
        if (checkActivityHandler()) {
            this.activityHandler.onResume();
        }
    }

    public void removeSessionCallbackParameter(String str) {
        if (checkActivityHandler("removing session callback parameter")) {
            this.activityHandler.removeSessionCallbackParameter(str);
            return;
        }
        if (this.preLaunchActionsArray == null) {
            this.preLaunchActionsArray = new ArrayList();
        }
        this.preLaunchActionsArray.add(new d(str));
    }

    public void removeSessionPartnerParameter(String str) {
        if (checkActivityHandler("removing session partner parameter")) {
            this.activityHandler.removeSessionPartnerParameter(str);
            return;
        }
        if (this.preLaunchActionsArray == null) {
            this.preLaunchActionsArray = new ArrayList();
        }
        this.preLaunchActionsArray.add(new e(str));
    }

    public void resetSessionCallbackParameters() {
        if (checkActivityHandler("resetting session callback parameters")) {
            this.activityHandler.resetSessionCallbackParameters();
            return;
        }
        if (this.preLaunchActionsArray == null) {
            this.preLaunchActionsArray = new ArrayList();
        }
        this.preLaunchActionsArray.add(new f());
    }

    public void resetSessionPartnerParameters() {
        if (checkActivityHandler("resetting session partner parameters")) {
            this.activityHandler.resetSessionPartnerParameters();
            return;
        }
        if (this.preLaunchActionsArray == null) {
            this.preLaunchActionsArray = new ArrayList();
        }
        this.preLaunchActionsArray.add(new g());
    }

    public void sendFirstPackages() {
        if (checkActivityHandler()) {
            this.activityHandler.sendFirstPackages();
        }
    }

    public void sendReferrer(String str, Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || str.length() == 0) {
            return;
        }
        saveRawReferrer(str, jCurrentTimeMillis, context);
        if (checkActivityHandler(Constants.REFERRER) && this.activityHandler.isEnabled()) {
            this.activityHandler.sendReftagReferrer();
        }
    }

    public void setEnabled(boolean z) {
        this.startEnabled = Boolean.valueOf(z);
        if (checkActivityHandler(z, "enabled mode", "disabled mode")) {
            this.activityHandler.setEnabled(z);
        }
    }

    public void setOfflineMode(boolean z) {
        if (checkActivityHandler(z, "offline mode", "online mode")) {
            this.activityHandler.setOfflineMode(z);
        } else {
            this.startOffline = z;
        }
    }

    public void setPushToken(String str) {
        if (checkActivityHandler("push token")) {
            this.activityHandler.setPushToken(str, false);
        } else {
            this.pushToken = str;
        }
    }

    public void setTestOptions(AdTraceTestOptions adTraceTestOptions) {
        String str = adTraceTestOptions.basePath;
        if (str != null) {
            this.basePath = str;
        }
        String str2 = adTraceTestOptions.gdprPath;
        if (str2 != null) {
            this.gdprPath = str2;
        }
        String str3 = adTraceTestOptions.baseUrl;
        if (str3 != null) {
            AdTraceFactory.setBaseUrl(str3);
        }
        String str4 = adTraceTestOptions.gdprUrl;
        if (str4 != null) {
            AdTraceFactory.setGdprUrl(str4);
        }
        Boolean bool = adTraceTestOptions.useTestConnectionOptions;
        if (bool != null && bool.booleanValue()) {
            AdTraceFactory.useTestConnectionOptions();
        }
        Long l = adTraceTestOptions.timerIntervalInMilliseconds;
        if (l != null) {
            AdTraceFactory.setTimerInterval(l.longValue());
        }
        if (adTraceTestOptions.timerStartInMilliseconds != null) {
            AdTraceFactory.setTimerStart(adTraceTestOptions.timerIntervalInMilliseconds.longValue());
        }
        Long l2 = adTraceTestOptions.sessionIntervalInMilliseconds;
        if (l2 != null) {
            AdTraceFactory.setSessionInterval(l2.longValue());
        }
        Long l3 = adTraceTestOptions.subsessionIntervalInMilliseconds;
        if (l3 != null) {
            AdTraceFactory.setSubsessionInterval(l3.longValue());
        }
        Boolean bool2 = adTraceTestOptions.tryInstallReferrer;
        if (bool2 != null) {
            AdTraceFactory.setTryInstallReferrer(bool2.booleanValue());
        }
        if (adTraceTestOptions.noBackoffWait != null) {
            BackoffStrategy backoffStrategy = BackoffStrategy.NO_WAIT;
            AdTraceFactory.setPackageHandlerBackoffStrategy(backoffStrategy);
            AdTraceFactory.setSdkClickBackoffStrategy(backoffStrategy);
        }
    }

    public void teardown() {
        if (checkActivityHandler()) {
            this.activityHandler.teardown();
            this.activityHandler = null;
        }
    }

    public void trackEvent(AdTraceEvent adTraceEvent) {
        if (checkActivityHandler()) {
            this.activityHandler.trackEvent(adTraceEvent);
        }
    }

    private boolean checkActivityHandler(boolean z, String str, String str2) {
        return z ? checkActivityHandler(str) : checkActivityHandler(str2);
    }

    private boolean checkActivityHandler(String str) {
        if (this.activityHandler != null) {
            return true;
        }
        if (str != null) {
            AdTraceFactory.getLogger().warn("AdTrace not initialized, but %s saved for launch", str);
        } else {
            AdTraceFactory.getLogger().error("AdTrace not initialized correctly", new Object[0]);
        }
        return false;
    }

    public void appWillOpenUrl(Uri uri, Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!checkActivityHandler()) {
            new SharedPreferencesManager(context).saveDeeplink(uri, jCurrentTimeMillis);
        } else {
            this.activityHandler.readOpenUrl(uri, jCurrentTimeMillis);
        }
    }

    public void setPushToken(String str, Context context) {
        savePushToken(str, context);
        if (checkActivityHandler("push token") && this.activityHandler.isEnabled()) {
            this.activityHandler.setPushToken(str, true);
        }
    }
}
