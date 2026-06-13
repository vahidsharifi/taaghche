package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class u62 extends ca2 {
    public static u62 h;

    public u62(Context context, rm0 rm0Var, oi3 oi3Var) {
        super(context, rm0Var, oi3Var);
    }

    @Override // defpackage.ca2
    public final PendingIntent d(Context context, jp jpVar) {
        if (jpVar == null) {
            jpVar = new jp();
            jpVar.setId(-1);
        }
        if (jpVar.isAudioBook()) {
            jpVar.setDefaultTab(2);
        }
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        launchIntentForPackage.addFlags(32768);
        launchIntentForPackage.putExtra("FIRST_FRAGMENT", 1004);
        launchIntentForPackage.putExtra("FRAGMENT_BOOK_DETAILS_ECOMMERCE_LIST", "downloadNotif");
        launchIntentForPackage.putExtras(jpVar.serialize(new Bundle()));
        return Build.VERSION.SDK_INT >= 23 ? PendingIntent.getActivity(context, jpVar.getId(), launchIntentForPackage, 201326592) : PendingIntent.getActivity(context, jpVar.getId(), launchIntentForPackage, 134217728);
    }

    @Override // defpackage.ca2
    public final PendingIntent e(Context context) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        launchIntentForPackage.addFlags(32768);
        launchIntentForPackage.putExtra("FIRST_FRAGMENT", 1022);
        return Build.VERSION.SDK_INT >= 23 ? PendingIntent.getActivity(context, -3, launchIntentForPackage, 201326592) : PendingIntent.getActivity(context, -3, launchIntentForPackage, 134217728);
    }
}
