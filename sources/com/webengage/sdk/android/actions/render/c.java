package com.webengage.sdk.android.actions.render;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Build;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.google.android.gms.common.util.GmsVersion;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.R;
import com.webengage.sdk.android.actions.render.PushNotificationData;
import com.webengage.sdk.android.callbacks.CustomPushRender;
import com.webengage.sdk.android.utils.htmlspanner.WEHtmlParserInterface;
import com.webengage.sdk.android.utils.m.f;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class c extends j implements CustomPushRender {
    private boolean k = false;
    private boolean l = false;

    private RemoteViews j() {
        RemoteViews remoteViewsG = g();
        if (this.k) {
            int i = R.id.custom_title;
            remoteViewsG.setBoolean(i, "setSingleLine", false);
            int i2 = R.id.custom_title_native;
            remoteViewsG.setBoolean(i2, "setSingleLine", false);
            remoteViewsG.setInt(i, "setMaxLines", 2);
            remoteViewsG.setInt(i2, "setMaxLines", 2);
            remoteViewsG.setInt(R.id.custom_message, "setMaxLines", 2);
            remoteViewsG.setInt(R.id.custom_message_native, "setMaxLines", 2);
        }
        remoteViewsG.setViewVisibility(R.id.custom_base_container, 0);
        PushNotificationData.BigPictureStyle bigPictureStyleData = this.b.getBigPictureStyleData();
        if (bigPictureStyleData != null) {
            remoteViewsG.setTextViewText(R.id.custom_title, new WEHtmlParserInterface().fromHtml(bigPictureStyleData.getBigContentTitle()));
            remoteViewsG.setTextViewText(R.id.custom_message, new WEHtmlParserInterface().fromHtml(bigPictureStyleData.getMessage()));
            remoteViewsG.setTextViewText(R.id.custom_title_native, new WEHtmlParserInterface().fromHtml(bigPictureStyleData.getBigContentTitle()));
            remoteViewsG.setTextViewText(R.id.custom_message_native, new WEHtmlParserInterface().fromHtml(bigPictureStyleData.getMessage()));
            if (TextUtils.isEmpty(bigPictureStyleData.getSummary())) {
                remoteViewsG.setViewVisibility(R.id.custom_summary, 8);
                remoteViewsG.setViewVisibility(R.id.custom_summary_native, 8);
            } else {
                remoteViewsG.setTextViewText(R.id.custom_summary, new WEHtmlParserInterface().fromHtml(bigPictureStyleData.getSummary()));
                remoteViewsG.setTextViewText(R.id.custom_summary_native, new WEHtmlParserInterface().fromHtml(bigPictureStyleData.getSummary()));
            }
            remoteViewsG.setImageViewResource(R.id.small_icon, this.b.getSmallIcon());
        }
        if (!b()) {
            remoteViewsG.setViewVisibility(R.id.push_base_margin_view, 0);
        }
        return remoteViewsG;
    }

    private void k() {
        this.g.setViewVisibility(R.id.app_name, 8);
        this.g.setViewVisibility(R.id.custom_summary, 8);
        this.g.setViewVisibility(R.id.custom_notification_time, 8);
        this.g.setViewVisibility(R.id.custom_title, 8);
        this.g.setViewVisibility(R.id.custom_message, 8);
    }

    private void l() {
        this.g.setViewVisibility(R.id.app_name_native, 8);
        this.g.setViewVisibility(R.id.custom_summary_native, 8);
        this.g.setViewVisibility(R.id.custom_notification_time_native, 8);
        this.g.setViewVisibility(R.id.custom_title_native, 8);
        this.g.setViewVisibility(R.id.custom_message_native, 8);
    }

    @Override // com.webengage.sdk.android.actions.render.j
    public void d() {
        if (!this.b.isBigNotification() || this.b.getStyle() == null || this.b.getBigPictureStyleData() == null) {
            return;
        }
        PushNotificationData.BigPictureStyle bigPictureStyleData = this.b.getBigPictureStyleData();
        if (!this.d && this.b.getBackgroundColor() == Color.parseColor("#00000000")) {
            Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle();
            bigPictureStyle.setBigContentTitle(new WEHtmlParserInterface().fromHtml(bigPictureStyleData.getBigContentTitle()));
            bigPictureStyle.setSummaryText(new WEHtmlParserInterface().fromHtml(bigPictureStyleData.getMessage()));
            try {
                if (this.e.size() > 0) {
                    bigPictureStyle.bigPicture(this.e.get(0));
                    this.f.setStyle(bigPictureStyle);
                    return;
                }
                return;
            } catch (Exception unused) {
                return;
            }
        }
        this.g = j();
        RemoteViews remoteViews = new RemoteViews(this.a.getPackageName(), R.layout.big_picture);
        if (this.e.size() > 0) {
            int iA = GmsVersion.VERSION_LONGHORN - (com.webengage.sdk.android.utils.d.a(this.b.getLargeIcon()) + 20000);
            long jA = 0;
            for (int i = 0; i < this.e.size(); i++) {
                jA += (long) com.webengage.sdk.android.utils.d.a(this.e.get(i));
            }
            if (Build.VERSION.SDK_INT >= 30 && jA > iA) {
                Logger.d("WebEngage", "Big picture: Is Optimization required? true because totalSizeOfImages: " + jA + " is greater than maxPossibleSizeOfBitmap: " + iA);
                List<Bitmap> list = this.e;
                this.e = com.webengage.sdk.android.utils.d.b(list, iA, list.size());
            }
            remoteViews.setImageViewBitmap(R.id.big_picture_image, this.e.get(0));
        }
        RemoteViews remoteViews2 = this.g;
        int i2 = R.id.custom_base_container;
        remoteViews2.removeAllViews(i2);
        this.g.addView(i2, remoteViews);
        if (b()) {
            this.g.setInt(R.id.big_picture_image, "setMaxHeight", com.webengage.sdk.android.utils.l.a(161.0f, this.a));
        }
        if (this.l) {
            k();
        } else {
            l();
        }
    }

    @Override // com.webengage.sdk.android.actions.render.j
    public void f() {
    }

    @Override // com.webengage.sdk.android.actions.render.j
    public void h() {
        String bigPictureUrl;
        if (this.b.getBigPictureStyleData() == null || (bigPictureUrl = this.b.getBigPictureStyleData().getBigPictureUrl()) == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("accept", "image/webp");
        Bitmap bitmapA = a(a(new f.b(bigPictureUrl, com.webengage.sdk.android.utils.m.e.GET, this.a).a(3).a("landscape").a((Map<String, String>) map).a()));
        if (bitmapA != null) {
            this.e.add(bitmapA);
        }
    }

    @Override // com.webengage.sdk.android.actions.render.j, com.webengage.sdk.android.callbacks.CustomPushRender
    public boolean onRender(Context context, PushNotificationData pushNotificationData) {
        if (pushNotificationData.getBackgroundColor() != Color.parseColor("#00000000")) {
            this.l = true;
        }
        if (Build.VERSION.SDK_INT >= 31 && context.getApplicationInfo().targetSdkVersion >= 31) {
            this.k = true;
        }
        return super.onRender(context, pushNotificationData);
    }
}
