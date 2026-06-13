package androidx.browser.trusted;

import android.app.Notification;
import android.content.ComponentName;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import defpackage.lg1;
import defpackage.th3;

/* JADX INFO: loaded from: classes.dex */
public final class TrustedWebActivityServiceConnection {
    private static final String KEY_ACTIVE_NOTIFICATIONS = "android.support.customtabs.trusted.ACTIVE_NOTIFICATIONS";
    private static final String KEY_CHANNEL_NAME = "android.support.customtabs.trusted.CHANNEL_NAME";
    private static final String KEY_NOTIFICATION = "android.support.customtabs.trusted.NOTIFICATION";
    private static final String KEY_NOTIFICATION_SUCCESS = "android.support.customtabs.trusted.NOTIFICATION_SUCCESS";
    private static final String KEY_PLATFORM_ID = "android.support.customtabs.trusted.PLATFORM_ID";
    private static final String KEY_PLATFORM_TAG = "android.support.customtabs.trusted.PLATFORM_TAG";
    private final ComponentName mComponentName;
    private final lg1 mService;

    public TrustedWebActivityServiceConnection(@NonNull lg1 lg1Var, @NonNull ComponentName componentName) {
        this.mService = lg1Var;
        this.mComponentName = componentName;
    }

    public static void ensureBundleContains(Bundle bundle, String str) {
        if (!bundle.containsKey(str)) {
            throw new IllegalArgumentException(th3.a("Bundle must contain ", str));
        }
    }

    public boolean areNotificationsEnabled(@NonNull String str) {
        Bundle bundle = new Bundle();
        bundle.putString(KEY_CHANNEL_NAME, str);
        Bundle bundleP = this.mService.P(bundle);
        ensureBundleContains(bundleP, KEY_NOTIFICATION_SUCCESS);
        return bundleP.getBoolean(KEY_NOTIFICATION_SUCCESS);
    }

    public void cancel(@NonNull String str, int i) {
        Bundle bundle = new Bundle();
        bundle.putString(KEY_PLATFORM_TAG, str);
        bundle.putInt(KEY_PLATFORM_ID, i);
        this.mService.W(bundle);
    }

    @NonNull
    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Parcelable[] getActiveNotifications() {
        Bundle bundleM = this.mService.m();
        ensureBundleContains(bundleM, KEY_ACTIVE_NOTIFICATIONS);
        return bundleM.getParcelableArray(KEY_ACTIVE_NOTIFICATIONS);
    }

    @NonNull
    public ComponentName getComponentName() {
        return this.mComponentName;
    }

    @Nullable
    public Bitmap getSmallIconBitmap() {
        return (Bitmap) this.mService.L().getParcelable(TrustedWebActivityService.KEY_SMALL_ICON_BITMAP);
    }

    public int getSmallIconId() {
        return this.mService.J();
    }

    public boolean notify(@NonNull String str, int i, @NonNull Notification notification, @NonNull String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(KEY_PLATFORM_TAG, str);
        bundle.putInt(KEY_PLATFORM_ID, i);
        bundle.putParcelable(KEY_NOTIFICATION, notification);
        bundle.putString(KEY_CHANNEL_NAME, str2);
        Bundle bundleY = this.mService.Y(bundle);
        ensureBundleContains(bundleY, KEY_NOTIFICATION_SUCCESS);
        return bundleY.getBoolean(KEY_NOTIFICATION_SUCCESS);
    }
}
