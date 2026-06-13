package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.webengage.sdk.android.actions.render.PushNotificationData;
import com.webengage.sdk.android.callbacks.PushNotificationCallbacks;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class rm2 implements PushNotificationCallbacks {
    public final n51 a;
    public final g60 b;

    public rm2(g60 g60Var, n51 n51Var) {
        this.a = n51Var;
        this.b = g60Var;
    }

    public final d92 a(PushNotificationData pushNotificationData) {
        d92 d92Var = new d92();
        d92Var.setTitle(pushNotificationData.getTitle());
        d92Var.setDescription(pushNotificationData.getContentText());
        d92Var.setUserId(this.b.e());
        if (pushNotificationData.getPrimeCallToAction() != null && pushNotificationData.getPrimeCallToAction().getAction() != null) {
            d92Var.setUrl(pushNotificationData.getPrimeCallToAction().getAction());
        }
        if (pushNotificationData.getCustomData() != null && !ma0.m(pushNotificationData.getCustomData().getString("msg"))) {
            d92Var.setMsg(pushNotificationData.getCustomData().getString("msg"));
        }
        return d92Var;
    }

    @Override // com.webengage.sdk.android.callbacks.PushNotificationCallbacks
    public final boolean onPushNotificationActionClicked(Context context, PushNotificationData pushNotificationData, String str) {
        return false;
    }

    @Override // com.webengage.sdk.android.callbacks.PushNotificationCallbacks
    public final boolean onPushNotificationClicked(Context context, PushNotificationData pushNotificationData) {
        if (pushNotificationData == null) {
            return false;
        }
        d92 d92VarA = a(pushNotificationData);
        if (ma0.m(d92VarA.getMsg())) {
            return false;
        }
        this.a.getClass();
        kb.f(context, "context");
        Intent intent = new Intent(context, (Class<?>) MainActivity.class);
        intent.putExtra("FIRST_FRAGMENT", 1018);
        intent.putExtra("NOTIFY_ID", 0);
        intent.putExtras(d92VarA.getDestination().serialize());
        intent.setFlags(402653184);
        context.startActivity(intent);
        return true;
    }

    @Override // com.webengage.sdk.android.callbacks.PushNotificationCallbacks
    public final void onPushNotificationDismissed(Context context, PushNotificationData pushNotificationData) {
    }

    @Override // com.webengage.sdk.android.callbacks.PushNotificationCallbacks
    public final PushNotificationData onPushNotificationReceived(Context context, PushNotificationData pushNotificationData) {
        return pushNotificationData;
    }

    @Override // com.webengage.sdk.android.callbacks.PushNotificationCallbacks
    public final void onPushNotificationShown(Context context, PushNotificationData pushNotificationData) {
        if (pushNotificationData == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new wu1(this, a(pushNotificationData), 3));
    }
}
