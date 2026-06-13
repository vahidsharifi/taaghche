package com.webengage.sdk.android.actions.render;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.widget.RemoteViews;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.PendingIntentFactory;
import com.webengage.sdk.android.R;
import com.webengage.sdk.android.WebEngage;
import com.webengage.sdk.android.g0;
import com.webengage.sdk.android.utils.htmlspanner.WEHtmlParserInterface;
import com.webengage.sdk.android.w;
import defpackage.p12;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {
    public int c;
    public Long h;
    public Context a = null;
    public PushNotificationData b = null;
    public boolean d = false;
    public List<Bitmap> e = null;
    public Notification.Builder f = null;
    public RemoteViews g = null;
    private boolean i = false;
    private boolean j = false;

    private RemoteViews a(RemoteViews remoteViews) {
        remoteViews.setViewVisibility(R.id.app_name, 8);
        remoteViews.setViewVisibility(R.id.custom_summary, 8);
        remoteViews.setViewVisibility(R.id.custom_notification_time, 8);
        remoteViews.setViewVisibility(R.id.custom_title, 8);
        remoteViews.setViewVisibility(R.id.custom_message, 8);
        return remoteViews;
    }

    private void a() {
        int i;
        Notification.Action.Builder builder;
        List<CallToAction> callToActions = this.b.getCallToActions();
        if (callToActions != null && callToActions.size() > 0) {
            int i2 = 0;
            for (CallToAction callToAction : callToActions) {
                if (callToAction.isPrimeAction()) {
                    this.f.setContentIntent(PendingIntentFactory.constructPushClickPendingIntent(this.a, this.b, callToAction, true));
                } else if (callToAction.isNative()) {
                    PendingIntent pendingIntentConstructPushClickPendingIntent = PendingIntentFactory.constructPushClickPendingIntent(this.a, this.b, callToAction, true);
                    if (this.d || this.i) {
                        RemoteViews remoteViews = this.g;
                        if (remoteViews != null) {
                            i2++;
                            if (i2 != 1) {
                                i = i2 != 2 ? i2 != 3 ? -1 : R.id.action3_native : R.id.action2_native;
                            } else {
                                int i3 = Build.VERSION.SDK_INT;
                                if (i3 <= 27) {
                                    remoteViews.setInt(R.id.action_list, "setBackgroundColor", Color.parseColor("#e8e8e8"));
                                }
                                if (this.a.getApplicationInfo().targetSdkVersion >= 31 && i3 >= 31) {
                                    int dimensionPixelSize = this.a.getResources().getDimensionPixelSize(R.dimen.we_push_content_margin_colorbg);
                                    RemoteViews remoteViews2 = this.g;
                                    int i4 = R.id.actions;
                                    remoteViews2.setViewPadding(i4, dimensionPixelSize, 0, 0, 0);
                                    this.g.setViewLayoutHeight(i4, this.a.getResources().getDimension(R.dimen.we_push_action_list_height_template), 0);
                                }
                                this.g.setViewVisibility(R.id.action_list, 0);
                                i = R.id.action1_native;
                            }
                            if (i != -1) {
                                this.g.setViewVisibility(i, 0);
                                this.g.setTextViewText(i, new WEHtmlParserInterface().fromHtml(callToAction.getText()));
                                this.g.setOnClickPendingIntent(i, pendingIntentConstructPushClickPendingIntent);
                            }
                        }
                    } else {
                        int i5 = Build.VERSION.SDK_INT;
                        if (i5 < 20) {
                            this.f.addAction(0, new WEHtmlParserInterface().fromHtml(callToAction.getText()), pendingIntentConstructPushClickPendingIntent);
                        } else {
                            if (i5 >= 20 && i5 < 23) {
                                builder = new Notification.Action.Builder(0, new WEHtmlParserInterface().fromHtml(callToAction.getText()), pendingIntentConstructPushClickPendingIntent);
                            } else if (i5 >= 23) {
                                builder = new Notification.Action.Builder((Icon) null, new WEHtmlParserInterface().fromHtml(callToAction.getText()), pendingIntentConstructPushClickPendingIntent);
                            }
                            this.f.addAction(builder.build());
                        }
                    }
                }
            }
        }
        this.f.setDeleteIntent(PendingIntentFactory.constructPushDeletePendingIntent(this.a, this.b));
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 26) {
            int[] iArr = {-2, -1, 0, 1, 2};
            if (5 < this.b.getPriority() + 2) {
                this.f.setPriority(iArr[this.b.getPriority() + 2]);
            }
        }
        if (i6 < 26) {
            if (this.b.getVibrateFlag() && com.webengage.sdk.android.utils.f.a("android.permission.VIBRATE", this.a)) {
                this.f.setDefaults(2);
            }
            if (this.b.getSound() != null) {
                this.f.setSound(this.b.getSound());
            }
            if (this.b.getLedColor() != 0) {
                this.f.setLights(this.b.getLedColor(), 500, 1000);
            }
        }
    }

    private void a(Context context, PushNotificationData pushNotificationData) {
        this.a = context.getApplicationContext();
        this.b = pushNotificationData;
        this.c = pushNotificationData.getVariationId().hashCode();
        this.e = new ArrayList();
        Bundle customData = pushNotificationData.getCustomData();
        this.d = customData != null && customData.containsKey("we_push_custom") && Boolean.parseBoolean(customData.getString("we_push_custom"));
        if (pushNotificationData.getBackgroundColor() != Color.parseColor("#00000000")) {
            this.i = true;
        }
        if (Build.VERSION.SDK_INT < 31 || context.getApplicationInfo().targetSdkVersion < 31) {
            return;
        }
        this.j = true;
    }

    private RemoteViews b(RemoteViews remoteViews) {
        remoteViews.setViewVisibility(R.id.app_name_native, 8);
        remoteViews.setViewVisibility(R.id.custom_summary_native, 8);
        remoteViews.setViewVisibility(R.id.custom_notification_time_native, 8);
        remoteViews.setViewVisibility(R.id.custom_title_native, 8);
        remoteViews.setViewVisibility(R.id.custom_message_native, 8);
        return remoteViews;
    }

    private void c() {
        String channelId = this.b.getChannelId();
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            if (channelId == null || !w.b(channelId, this.a)) {
                channelId = "we_wk_push_channel";
            }
            this.f = new Notification.Builder(this.a, channelId);
        } else {
            this.f = new Notification.Builder(this.a);
        }
        if (i >= 21) {
            this.f.setVisibility(0);
        }
        this.f.setSmallIcon(this.b.getSmallIcon());
        if (this.d || this.i) {
            RemoteViews remoteViewsE = e();
            if (i >= 24) {
                this.f.setCustomContentView(remoteViewsE);
            } else {
                this.f.setContent(remoteViewsE);
            }
        }
        this.f.setContentTitle(new WEHtmlParserInterface().fromHtml(this.b.getTitle())).setContentText(new WEHtmlParserInterface().fromHtml(this.b.getContentText()));
        if (this.b.getContentSummary() != null) {
            this.f.setSubText(new WEHtmlParserInterface().fromHtml(this.b.getContentSummary()));
        }
        if (this.b.getLargeIcon() != null) {
            this.f.setLargeIcon(this.b.getLargeIcon());
        } else if (i >= 23) {
            Notification.Builder builder = this.f;
            Context context = this.a;
            builder.setLargeIcon(Icon.createWithResource(context, context.getApplicationInfo().icon));
        }
        if (this.b.isSticky()) {
            this.f.setOngoing(true);
        }
    }

    private RemoteViews e() {
        RemoteViews remoteViewsG = g();
        remoteViewsG.setViewVisibility(R.id.push_base_margin_view, 0);
        remoteViewsG.setTextViewText(R.id.custom_title, new WEHtmlParserInterface().fromHtml(this.b.getTitle()));
        remoteViewsG.setTextViewText(R.id.custom_message, new WEHtmlParserInterface().fromHtml(this.b.getContentText()));
        remoteViewsG.setTextViewText(R.id.custom_title_native, new WEHtmlParserInterface().fromHtml(this.b.getTitle()));
        remoteViewsG.setTextViewText(R.id.custom_message_native, new WEHtmlParserInterface().fromHtml(this.b.getContentText()));
        if (TextUtils.isEmpty(this.b.getContentSummary())) {
            remoteViewsG.setViewVisibility(R.id.custom_summary, 8);
            remoteViewsG.setViewVisibility(R.id.custom_summary_native, 8);
        } else {
            remoteViewsG.setTextViewText(R.id.custom_summary, new WEHtmlParserInterface().fromHtml(this.b.getContentSummary()));
            remoteViewsG.setTextViewText(R.id.custom_summary_native, new WEHtmlParserInterface().fromHtml(this.b.getContentSummary()));
        }
        remoteViewsG.setImageViewResource(R.id.small_icon, this.b.getSmallIcon());
        if (this.h == null) {
            this.h = Long.valueOf(System.currentTimeMillis());
        }
        String str = DateFormat.getTimeFormat(this.a).format(new Date());
        remoteViewsG.setTextViewText(R.id.custom_notification_time, str);
        remoteViewsG.setTextViewText(R.id.custom_notification_time_native, str);
        if (this.i) {
            a(remoteViewsG);
        } else {
            b(remoteViewsG);
        }
        return remoteViewsG;
    }

    private void i() {
        int i = Build.VERSION.SDK_INT;
        Notification notificationBuild = this.f.build();
        if (i >= 17) {
            this.f.setShowWhen(true);
        }
        RemoteViews remoteViews = this.g;
        if (remoteViews != null) {
            if (i <= 23) {
                notificationBuild.bigContentView = remoteViews;
            } else if (i >= 24) {
                notificationBuild = this.f.setCustomBigContentView(remoteViews).build();
            }
        }
        if (this.b.getAccentColor() != -1 && i >= 21) {
            notificationBuild.color = this.b.getAccentColor();
        }
        notificationBuild.flags = notificationBuild.flags | 16 | 8;
        NotificationManager notificationManager = (NotificationManager) this.a.getSystemService("notification");
        try {
            notificationManager.notify(this.c, notificationBuild);
        } catch (SecurityException unused) {
            notificationBuild.defaults = 5;
            notificationManager.notify(this.c, notificationBuild);
        }
    }

    public Bitmap a(com.webengage.sdk.android.utils.m.g gVar) {
        String str;
        if (gVar == null) {
            return null;
        }
        try {
            if (!gVar.n()) {
                StringBuilder sbA = p12.a("Could not download image ");
                sbA.append(gVar.m());
                sbA.append(", response code: ");
                sbA.append(gVar.i());
                Logger.e("WebEngage", sbA.toString());
                gVar.a();
                return null;
            }
            try {
                return BitmapFactory.decodeStream(gVar.h());
            } catch (Exception e) {
                e = e;
                str = "Exception while decoding input stream to bitmap.";
                Logger.e("WebEngage", str, e);
                return null;
            } catch (OutOfMemoryError e2) {
                e = e2;
                str = "Error while decoding input stream to bitmap.";
                Logger.e("WebEngage", str, e);
                return null;
            }
        } finally {
            gVar.b();
        }
    }

    public com.webengage.sdk.android.utils.m.g a(com.webengage.sdk.android.utils.m.f fVar) {
        com.webengage.sdk.android.utils.m.g gVarA = null;
        for (int i = 0; i < 5; i++) {
            if (gVarA != null) {
                gVarA.a();
            }
            gVarA = fVar.a();
            if (gVarA.n() || gVarA.i() >= 400) {
                break;
            }
        }
        return gVarA;
    }

    public void a(Exception exc) {
        WebEngage.startService(com.webengage.sdk.android.o.a(g0.g, exc, this.a), this.a);
    }

    public boolean b() {
        List<CallToAction> callToActions = this.b.getCallToActions();
        if (callToActions == null || callToActions.size() <= 0) {
            return false;
        }
        for (CallToAction callToAction : callToActions) {
            if (!callToAction.isPrimeAction() && callToAction.isNative()) {
                return true;
            }
        }
        return false;
    }

    public abstract void d();

    public abstract void f();

    public RemoteViews g() {
        RemoteViews remoteViews = new RemoteViews(this.a.getPackageName(), R.layout.push_base);
        int i = this.a.getApplicationInfo().targetSdkVersion;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 24 || i < 24) {
            remoteViews.setViewVisibility(R.id.custom_small_head_container, 8);
        } else {
            if (this.j) {
                remoteViews.setViewVisibility(R.id.custom_small_head_container, 8);
            } else {
                remoteViews.setViewVisibility(R.id.custom_small_head_container, 0);
                int smallIcon = this.b.getSmallIcon();
                if (smallIcon != -1) {
                    remoteViews.setImageViewResource(R.id.small_icon, smallIcon);
                } else {
                    int i3 = R.id.small_icon;
                    Context context = this.a;
                    remoteViews.setImageViewIcon(i3, Icon.createWithResource(context, context.getApplicationInfo().icon));
                }
                String appName = this.b.getAppName();
                if (appName != null) {
                    remoteViews.setTextViewText(R.id.app_name, appName);
                    remoteViews.setTextViewText(R.id.app_name_native, appName);
                }
                if (this.h == null) {
                    this.h = Long.valueOf(System.currentTimeMillis());
                }
                this.f.setWhen(this.h.longValue());
                String str = DateFormat.getTimeFormat(this.a).format(new Date());
                remoteViews.setTextViewText(R.id.custom_notification_time, str);
                remoteViews.setTextViewText(R.id.custom_notification_time_native, str);
            }
            if (this.j) {
                remoteViews.setViewPadding(R.id.custom_head_container, !this.i ? 0 : this.a.getResources().getDimensionPixelSize(R.dimen.we_push_content_margin_colorbg), 0, 0, 0);
            }
            if (this.i) {
                remoteViews.setInt(R.id.push_base_container, "setBackgroundColor", this.b.getBackgroundColor());
            }
        }
        if (this.b.getLargeIcon() != null) {
            remoteViews.setImageViewBitmap(R.id.custom_icon, this.b.getLargeIcon());
        } else if (i2 >= 23) {
            int i4 = R.id.custom_icon;
            Context context2 = this.a;
            remoteViews.setImageViewIcon(i4, Icon.createWithResource(context2, context2.getApplicationInfo().icon));
        }
        remoteViews.setViewVisibility(R.id.push_base_margin_view, 8);
        return remoteViews;
    }

    public abstract void h();

    public boolean onRender(Context context, PushNotificationData pushNotificationData) {
        a(context, pushNotificationData);
        f();
        h();
        c();
        d();
        a();
        i();
        return true;
    }

    public boolean onRerender(Context context, PushNotificationData pushNotificationData, Bundle bundle) {
        if (bundle != null) {
            this.h = Long.valueOf(bundle.getLong("when"));
        }
        a(context, pushNotificationData);
        h();
        c();
        d();
        a();
        i();
        return true;
    }
}
