package com.webengage.sdk.android.actions.render;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.webengage.sdk.android.R;
import com.webengage.sdk.android.actions.exception.ImageLoadException;
import com.webengage.sdk.android.actions.render.PushNotificationData;
import com.webengage.sdk.android.callbacks.CustomPushRender;
import com.webengage.sdk.android.callbacks.CustomPushRerender;
import com.webengage.sdk.android.utils.htmlspanner.WEHtmlParserInterface;
import com.webengage.sdk.android.utils.m.f;
import defpackage.p12;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class l extends j implements CustomPushRender, CustomPushRerender {
    private Long k;
    private Integer l = 0;
    private boolean m = false;
    private boolean n = false;

    private RemoteViews j() {
        RemoteViews remoteViewsG = g();
        if (this.n) {
            int i = R.id.custom_title;
            remoteViewsG.setBoolean(i, "setSingleLine", false);
            int i2 = R.id.custom_title_native;
            remoteViewsG.setBoolean(i2, "setSingleLine", false);
            remoteViewsG.setInt(i, "setMaxLines", 2);
            remoteViewsG.setInt(i2, "setMaxLines", 2);
            remoteViewsG.setInt(R.id.custom_message, "setMaxLines", 2);
            remoteViewsG.setInt(R.id.custom_message_native, "setMaxLines", 2);
        }
        int i3 = R.id.custom_base_container;
        remoteViewsG.setViewVisibility(i3, 0);
        remoteViewsG.setOnClickPendingIntent(i3, null);
        PushNotificationData.RatingV1 ratingV1 = this.b.getRatingV1();
        remoteViewsG.setOnClickPendingIntent(R.id.custom_head_container, null);
        if (ratingV1 != null) {
            remoteViewsG.setTextViewText(R.id.custom_title, new WEHtmlParserInterface().fromHtml(ratingV1.getBigContentTitle()));
            remoteViewsG.setTextViewText(R.id.custom_message, new WEHtmlParserInterface().fromHtml(ratingV1.getMessage()));
            remoteViewsG.setTextViewText(R.id.custom_title_native, new WEHtmlParserInterface().fromHtml(ratingV1.getBigContentTitle()));
            remoteViewsG.setTextViewText(R.id.custom_message_native, new WEHtmlParserInterface().fromHtml(ratingV1.getMessage()));
            if (TextUtils.isEmpty(ratingV1.getSummary())) {
                remoteViewsG.setViewVisibility(R.id.custom_summary_native, 8);
                remoteViewsG.setViewVisibility(R.id.custom_summary, 8);
            } else {
                remoteViewsG.setTextViewText(R.id.custom_summary, new WEHtmlParserInterface().fromHtml(ratingV1.getSummary()));
                remoteViewsG.setTextViewText(R.id.custom_summary_native, new WEHtmlParserInterface().fromHtml(ratingV1.getSummary()));
            }
            remoteViewsG.setInt(R.id.custom_container, "setBackgroundColor", this.b.getBackgroundColor());
        }
        return remoteViewsG;
    }

    private void k() {
        this.g.setViewVisibility(R.id.app_name, 8);
        this.g.setViewVisibility(R.id.custom_summary, 8);
        this.g.setViewVisibility(R.id.custom_notification_time, 8);
        this.g.setViewVisibility(R.id.custom_title, 8);
        this.g.setViewVisibility(R.id.custom_message, 8);
        this.g.setViewVisibility(R.id.rating_v1_submit, 8);
    }

    private void l() {
        this.g.setViewVisibility(R.id.app_name_native, 8);
        this.g.setViewVisibility(R.id.custom_summary_native, 8);
        this.g.setViewVisibility(R.id.custom_notification_time_native, 8);
        this.g.setViewVisibility(R.id.custom_title_native, 8);
        this.g.setViewVisibility(R.id.custom_message_native, 8);
        this.g.setViewVisibility(R.id.rating_v1_submit_native, 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x02c6 A[PHI: r8
      0x02c6: PHI (r8v16 int) = 
      (r8v7 int)
      (r8v8 int)
      (r8v9 int)
      (r8v10 int)
      (r8v11 int)
      (r8v12 int)
      (r8v13 int)
      (r8v14 int)
      (r8v15 int)
      (r8v19 int)
     binds: [B:75:0x02c4, B:72:0x02b3, B:69:0x02a2, B:66:0x0291, B:63:0x0280, B:60:0x026f, B:57:0x025e, B:54:0x024c, B:51:0x023a, B:48:0x0228] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02c8 A[PHI: r8
      0x02c8: PHI (r8v18 int) = 
      (r8v7 int)
      (r8v8 int)
      (r8v9 int)
      (r8v10 int)
      (r8v11 int)
      (r8v12 int)
      (r8v13 int)
      (r8v14 int)
      (r8v15 int)
      (r8v19 int)
     binds: [B:75:0x02c4, B:72:0x02b3, B:69:0x02a2, B:66:0x0291, B:63:0x0280, B:60:0x026f, B:57:0x025e, B:54:0x024c, B:51:0x023a, B:48:0x0228] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.webengage.sdk.android.actions.render.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d() {
        /*
            Method dump skipped, instruction units count: 790
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.render.l.d():void");
    }

    @Override // com.webengage.sdk.android.actions.render.j
    public void f() {
        HashMap map = new HashMap();
        map.put("accept", "image/webp");
        if (this.b.getRatingV1() != null) {
            if (this.b.getRatingV1().getImageUrl() != null) {
                com.webengage.sdk.android.utils.m.g gVarA = a(new f.b(this.b.getRatingV1().getImageUrl(), com.webengage.sdk.android.utils.m.e.GET, this.a).a(6).a("landscape").a((Map<String, String>) map).b(1).a());
                if (gVarA.n()) {
                    gVarA.b();
                } else {
                    StringBuilder sbA = p12.a("Exception: ");
                    sbA.append(gVarA.f());
                    sbA.append("\nURL: ");
                    sbA.append(gVarA.m());
                    sbA.append("\nResponseCode: ");
                    sbA.append(gVarA.i());
                    sbA.append("\nIsInputStreamNull: ");
                    sbA.append(gVarA.h() == null);
                    a(new ImageLoadException(sbA.toString()));
                    gVarA.a();
                }
            }
            if (this.b.getRatingV1().getIconUrl() != null) {
                com.webengage.sdk.android.utils.m.g gVarA2 = a(new f.b(this.b.getRatingV1().getIconUrl(), com.webengage.sdk.android.utils.m.e.GET, this.a).a(6).a("portrait").a((Map<String, String>) map).b(1).a());
                if (gVarA2.n()) {
                    gVarA2.b();
                    return;
                }
                StringBuilder sbA2 = p12.a("Exception: ");
                sbA2.append(gVarA2.f());
                sbA2.append("\nURL: ");
                sbA2.append(gVarA2.m());
                sbA2.append("\nResponseCode: ");
                sbA2.append(gVarA2.i());
                sbA2.append("\nIsInputStreamNull: ");
                sbA2.append(gVarA2.h() == null);
                a(new ImageLoadException(sbA2.toString()));
                gVarA2.a();
            }
        }
    }

    @Override // com.webengage.sdk.android.actions.render.j
    public void h() {
        if (this.b.getRatingV1().getImageUrl() != null) {
            this.e.add(a(a(new f.b(this.b.getRatingV1().getImageUrl(), com.webengage.sdk.android.utils.m.e.GET, this.a).a(4).a())));
        } else {
            this.e.add(null);
        }
        if (this.b.getRatingV1().getIconUrl() == null) {
            this.e.add(null);
        } else {
            this.e.add(a(a(new f.b(this.b.getRatingV1().getIconUrl(), com.webengage.sdk.android.utils.m.e.GET, this.a).a(4).a())));
        }
    }

    @Override // com.webengage.sdk.android.actions.render.j, com.webengage.sdk.android.callbacks.CustomPushRender
    public boolean onRender(Context context, PushNotificationData pushNotificationData) {
        if (pushNotificationData.getBackgroundColor() != Color.parseColor("#00000000")) {
            this.m = true;
        }
        if (Build.VERSION.SDK_INT >= 31 && context.getApplicationInfo().targetSdkVersion >= 31) {
            this.n = true;
        }
        return super.onRender(context, pushNotificationData);
    }

    @Override // com.webengage.sdk.android.actions.render.j, com.webengage.sdk.android.callbacks.CustomPushRerender
    public boolean onRerender(Context context, PushNotificationData pushNotificationData, Bundle bundle) {
        if (bundle != null) {
            this.k = Long.valueOf(bundle.getLong("when"));
            this.l = Integer.valueOf(bundle.getInt("current"));
        }
        if (pushNotificationData.getBackgroundColor() != Color.parseColor("#00000000")) {
            this.m = true;
        }
        if (Build.VERSION.SDK_INT >= 31 && context.getApplicationInfo().targetSdkVersion >= 31) {
            this.n = true;
        }
        return super.onRerender(context, pushNotificationData, bundle);
    }
}
