package defpackage;

import android.app.Application;
import com.google.firebase.messaging.FirebaseMessaging;
import com.webengage.sdk.android.User;
import com.webengage.sdk.android.WebEngage;
import com.webengage.sdk.android.WebEngageActivityLifeCycleCallbacks;
import com.webengage.sdk.android.WebEngageConfig;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public final class tw3 {
    public static void a(Application application, g60 g60Var, n51 n51Var) {
        application.registerActivityLifecycleCallbacks(new WebEngageActivityLifeCycleCallbacks(application, new WebEngageConfig.Builder().setWebEngageKey("82617894").setPushSmallIcon(R.drawable.notif_icon).setPushLargeIcon(R.mipmap.ic_launcher_round).build()));
        WebEngage.registerPushNotificationCallback(new rm2(g60Var, n51Var));
        FirebaseMessaging.getInstance().getToken().addOnCompleteListener(v6.c);
    }

    public static void b(String str, String str2) {
        User user = WebEngage.get().user();
        user.login(str);
        if (str2 == null || str2.length() == 0) {
            return;
        }
        user.setEmail(str2);
    }

    public static void c() {
        pa.c("MyBookApplication::logoutWebengagePush:");
        WebEngage.get().user().logout();
    }
}
