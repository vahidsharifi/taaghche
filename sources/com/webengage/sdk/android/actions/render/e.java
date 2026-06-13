package com.webengage.sdk.android.actions.render;

import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.util.GmsVersion;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.PendingIntentFactory;
import com.webengage.sdk.android.R;
import com.webengage.sdk.android.actions.exception.ImageLoadException;
import com.webengage.sdk.android.actions.render.PushNotificationData;
import com.webengage.sdk.android.callbacks.CustomPushRender;
import com.webengage.sdk.android.callbacks.CustomPushRerender;
import com.webengage.sdk.android.utils.htmlspanner.WEHtmlParserInterface;
import com.webengage.sdk.android.utils.m.f;
import defpackage.p12;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class e extends j implements CustomPushRender, CustomPushRerender {
    private Long k = null;
    private int l = 0;
    private String m = TtmlNode.RIGHT;
    private int n = 0;
    private int o = 0;
    private int p = 0;
    private int q = 0;
    private boolean r = false;
    private boolean s = false;
    private boolean t = false;

    private Pair<Integer, Bitmap> a(int i, int i2, int i3) {
        List<CarouselV1CallToAction> callToActions;
        if (this.b.getCarouselV1Data() != null && (callToActions = this.b.getCarouselV1Data().getCallToActions()) != null) {
            int i4 = i;
            do {
                Bitmap bitmapA = a(a(new f.b(callToActions.get(i4).getImageURL(), com.webengage.sdk.android.utils.m.e.GET, this.a).a(4).a()));
                if (bitmapA != null) {
                    return Pair.create(Integer.valueOf(i4), bitmapA);
                }
                i4 = (i2 == 1 ? i4 + 1 : (i4 - 1) + i3) % i3;
            } while (i4 != i);
        }
        return null;
    }

    private RemoteViews j() {
        RemoteViews remoteViewsG = g();
        if (this.t) {
            remoteViewsG.setInt(R.id.custom_message, "setMaxLines", 2);
            remoteViewsG.setInt(R.id.custom_message_native, "setMaxLines", 2);
            int i = R.id.custom_title;
            remoteViewsG.setBoolean(i, "setSingleLine", false);
            int i2 = R.id.custom_title_native;
            remoteViewsG.setBoolean(i2, "setSingleLine", false);
            remoteViewsG.setInt(i, "setMaxLines", 2);
            remoteViewsG.setInt(i2, "setMaxLines", 2);
        }
        int i3 = R.id.custom_base_container;
        remoteViewsG.setViewVisibility(i3, 0);
        remoteViewsG.setOnClickPendingIntent(i3, null);
        PushNotificationData.CarouselV1 carouselV1Data = this.b.getCarouselV1Data();
        if (carouselV1Data != null) {
            remoteViewsG.setTextViewText(R.id.custom_title, new WEHtmlParserInterface().fromHtml(carouselV1Data.getBigContentTitle()));
            remoteViewsG.setTextViewText(R.id.custom_message, new WEHtmlParserInterface().fromHtml(carouselV1Data.getMessage()));
            remoteViewsG.setTextViewText(R.id.custom_title_native, new WEHtmlParserInterface().fromHtml(carouselV1Data.getBigContentTitle()));
            remoteViewsG.setTextViewText(R.id.custom_message_native, new WEHtmlParserInterface().fromHtml(carouselV1Data.getMessage()));
            if (TextUtils.isEmpty(carouselV1Data.getSummary())) {
                remoteViewsG.setViewVisibility(R.id.custom_summary, 8);
                remoteViewsG.setViewVisibility(R.id.custom_summary_native, 8);
            } else {
                remoteViewsG.setTextViewText(R.id.custom_summary, new WEHtmlParserInterface().fromHtml(carouselV1Data.getSummary()));
                remoteViewsG.setTextViewText(R.id.custom_summary_native, new WEHtmlParserInterface().fromHtml(carouselV1Data.getSummary()));
            }
        }
        if (this.t) {
            remoteViewsG.setViewVisibility(R.id.custom_small_head_container, 8);
            remoteViewsG.setViewPadding(R.id.custom_head_container, !this.s ? 0 : this.a.getResources().getDimensionPixelSize(R.dimen.we_push_content_margin_colorbg), 0, 0, 0);
        }
        if (this.s) {
            remoteViewsG.setInt(R.id.push_base_container, "setBackgroundColor", this.b.getBackgroundColor());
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
        PushNotificationData.CarouselV1 carouselV1Data;
        int i;
        WEHtmlParserInterface wEHtmlParserInterface;
        int i2;
        if (this.e.size() != this.q || (carouselV1Data = this.b.getCarouselV1Data()) == null) {
            return;
        }
        Bundle customData = this.b.getCustomData();
        if (this.k == null) {
            this.k = Long.valueOf(System.currentTimeMillis());
        }
        this.f.setWhen(this.k.longValue());
        boolean z = customData != null ? Boolean.parseBoolean(customData.getString("we_dismiss")) : false;
        List<CarouselV1CallToAction> callToActions = carouselV1Data.getCallToActions();
        this.g = j();
        RemoteViews remoteViews = new RemoteViews(this.a.getPackageName(), R.layout.carousel_v1);
        Bundle bundle = new Bundle();
        bundle.putLong("when", this.k.longValue());
        bundle.putBoolean("we_wk_render", true);
        PendingIntent pendingIntentConstructCarouselBrowsePendingIntent = PendingIntentFactory.constructCarouselBrowsePendingIntent(this.a, this.b, this.n, TtmlNode.RIGHT, "carousel_v1_right", bundle);
        PendingIntent pendingIntentConstructCarouselBrowsePendingIntent2 = PendingIntentFactory.constructCarouselBrowsePendingIntent(this.a, this.b, this.n, TtmlNode.LEFT, "carousel_v1_left", bundle);
        remoteViews.setOnClickPendingIntent(R.id.next, pendingIntentConstructCarouselBrowsePendingIntent);
        remoteViews.setOnClickPendingIntent(R.id.prev, pendingIntentConstructCarouselBrowsePendingIntent2);
        remoteViews.setOnClickPendingIntent(R.id.carousel_portrait_2_container, pendingIntentConstructCarouselBrowsePendingIntent);
        remoteViews.setOnClickPendingIntent(R.id.carousel_portrait_0_container, pendingIntentConstructCarouselBrowsePendingIntent2);
        new ArrayList();
        List<Bitmap> listB = this.e;
        int iA = GmsVersion.VERSION_LONGHORN - (com.webengage.sdk.android.utils.d.a(this.b.getLargeIcon()) + 20000);
        Logger.d("WebEngage", "maxPossible " + iA);
        int iA2 = 0;
        for (int i3 = 0; i3 < this.q; i3++) {
            iA2 += com.webengage.sdk.android.utils.d.a(this.e.get(i3));
        }
        int i4 = 8;
        if ("portrait".equals(carouselV1Data.getMODE())) {
            Logger.d("WebEngage", "rendering manual carousel portrait mode ");
            if (this.b.getCarouselV1Data().getAutoScrollTime() == -1 || !this.r) {
                if (Build.VERSION.SDK_INT >= 30 && iA2 > iA) {
                    listB = com.webengage.sdk.android.utils.d.a(this.e, iA, this.q);
                }
                for (int i5 = 0; i5 < this.q; i5++) {
                    if (i5 != 0) {
                        if (i5 == 1) {
                            remoteViews.setImageViewBitmap(R.id.carousel_portrait_1_image, listB.get(i5));
                            remoteViews.setTextViewText(R.id.carousel_portrait_1_desc, new WEHtmlParserInterface().fromHtml(callToActions.get(this.n).getText()));
                            PendingIntent pendingIntentConstructPushClickPendingIntent = PendingIntentFactory.constructPushClickPendingIntent(this.a, this.b, callToActions.get(this.n), z);
                            remoteViews.setOnClickPendingIntent(R.id.carousel_portrait_1_container, pendingIntentConstructPushClickPendingIntent);
                            this.g.setOnClickPendingIntent(R.id.custom_head_container, pendingIntentConstructPushClickPendingIntent);
                        } else if (i5 == 2) {
                            remoteViews.setImageViewBitmap(R.id.carousel_portrait_2_image, listB.get(i5));
                            i = R.id.carousel_portrait_2_desc;
                            wEHtmlParserInterface = new WEHtmlParserInterface();
                            i2 = this.o;
                        }
                    } else {
                        remoteViews.setImageViewBitmap(R.id.carousel_portrait_0_image, listB.get(i5));
                        i = R.id.carousel_portrait_0_desc;
                        wEHtmlParserInterface = new WEHtmlParserInterface();
                        i2 = this.p;
                    }
                    remoteViews.setTextViewText(i, wEHtmlParserInterface.fromHtml(callToActions.get(i2).getText()));
                }
                remoteViews.setViewVisibility(R.id.carousel_body_landscape, 8);
            } else {
                Logger.d("WebEngage", "rendering auto carousel portrait mode ");
                int iA3 = 0;
                for (int i6 = 0; i6 < this.e.size(); i6++) {
                    iA3 += com.webengage.sdk.android.utils.d.a(this.e.get(i6)) * 3;
                }
                Logger.d("WebEngage", "totalSizeOfImages" + iA3);
                if (Build.VERSION.SDK_INT >= 30 && iA3 > iA) {
                    List<Bitmap> list = this.e;
                    listB = com.webengage.sdk.android.utils.d.b(list, iA, list.size());
                }
                remoteViews = new RemoteViews(this.a.getPackageName(), R.layout.autocarousel);
                int i7 = 0;
                while (i7 < listB.size()) {
                    int size = (listB.size() + (i7 - 1)) % listB.size();
                    int i8 = i7 + 1;
                    int size2 = i8 % listB.size();
                    RemoteViews remoteViews2 = new RemoteViews(this.a.getPackageName(), R.layout.autocarousel_item);
                    remoteViews2.setViewVisibility(R.id.carousel_body_landscape, i4);
                    remoteViews2.setImageViewBitmap(R.id.carousel_portrait_1_image, listB.get(i7));
                    remoteViews2.setTextViewText(R.id.carousel_portrait_1_desc, new WEHtmlParserInterface().fromHtml(callToActions.get(i7).getText()));
                    remoteViews2.setImageViewBitmap(R.id.carousel_portrait_0_image, listB.get(size));
                    remoteViews2.setTextViewText(R.id.carousel_portrait_0_desc, new WEHtmlParserInterface().fromHtml(callToActions.get(size).getText()));
                    remoteViews2.setImageViewBitmap(R.id.carousel_portrait_2_image, listB.get(size2));
                    remoteViews2.setTextViewText(R.id.carousel_portrait_2_desc, new WEHtmlParserInterface().fromHtml(callToActions.get(size2).getText()));
                    int i9 = i7;
                    PendingIntent pendingIntentConstructCarouselBrowsePendingIntent3 = PendingIntentFactory.constructCarouselBrowsePendingIntent(this.a, this.b, i9, TtmlNode.LEFT, "autocarousel_v1_left", bundle);
                    PendingIntent pendingIntentConstructCarouselBrowsePendingIntent4 = PendingIntentFactory.constructCarouselBrowsePendingIntent(this.a, this.b, i9, TtmlNode.RIGHT, "autocarousel_v1_right", bundle);
                    PendingIntent pendingIntentConstructPushClickPendingIntent2 = PendingIntentFactory.constructPushClickPendingIntent(this.a, this.b, callToActions.get(i7), z);
                    remoteViews2.setOnClickPendingIntent(R.id.prev, pendingIntentConstructCarouselBrowsePendingIntent3);
                    remoteViews2.setOnClickPendingIntent(R.id.next, pendingIntentConstructCarouselBrowsePendingIntent4);
                    remoteViews2.setOnClickPendingIntent(R.id.carousel_portrait_1_container, pendingIntentConstructPushClickPendingIntent2);
                    this.g.setOnClickPendingIntent(R.id.custom_head_container, pendingIntentConstructPushClickPendingIntent2);
                    int i10 = R.id.carousel_v1_viewflipper;
                    remoteViews.addView(i10, remoteViews2);
                    remoteViews.setInt(i10, "setFlipInterval", this.b.getCarouselV1Data().getAutoScrollTime());
                    i4 = 8;
                    i7 = i8;
                    listB = listB;
                }
            }
        } else if ("landscape".equals(carouselV1Data.getMODE())) {
            if (this.b.getCarouselV1Data().getAutoScrollTime() == -1 || this.r) {
                Logger.d("WebEngage", "rendering manual carousel landscape mode ");
                remoteViews.setViewVisibility(R.id.carousel_body_portrait, 8);
                remoteViews.setImageViewBitmap(R.id.carousel_landscape_image, com.webengage.sdk.android.utils.d.a(this.e.get(0), iA));
                remoteViews.setTextViewText(R.id.carousel_landscape_desc, new WEHtmlParserInterface().fromHtml(callToActions.get(this.n).getText()));
                PendingIntent pendingIntentConstructPushClickPendingIntent3 = PendingIntentFactory.constructPushClickPendingIntent(this.a, this.b, callToActions.get(this.n), z);
                remoteViews.setOnClickPendingIntent(R.id.carousel_landscape_container, pendingIntentConstructPushClickPendingIntent3);
                this.g.setOnClickPendingIntent(R.id.custom_head_container, pendingIntentConstructPushClickPendingIntent3);
            } else {
                Logger.d("WebEngage", "rendering auto carousel landscape mode ");
                int iA4 = 0;
                for (int i11 = 0; i11 < this.e.size(); i11++) {
                    iA4 += com.webengage.sdk.android.utils.d.a(this.e.get(i11));
                }
                Logger.d("WebEngage", "totalSizeOfImages" + iA4);
                if (Build.VERSION.SDK_INT >= 30 && iA4 > iA) {
                    List<Bitmap> list2 = this.e;
                    listB = com.webengage.sdk.android.utils.d.b(list2, iA, list2.size());
                }
                remoteViews = new RemoteViews(this.a.getPackageName(), R.layout.autocarousel);
                StringBuilder sbA = p12.a("validImageSize ");
                sbA.append(this.e.size());
                Logger.d("WebEngage", sbA.toString());
                Logger.d("WebEngage", "imageListSize " + listB.size());
                int i12 = 0;
                while (i12 < listB.size()) {
                    StringBuilder sbA2 = p12.a("adding text - ");
                    sbA2.append(callToActions.get(i12));
                    Logger.d("WebEngage", sbA2.toString());
                    RemoteViews remoteViews3 = new RemoteViews(this.a.getPackageName(), R.layout.autocarousel_item);
                    remoteViews3.setViewVisibility(R.id.carousel_body_portrait, 8);
                    remoteViews3.setImageViewBitmap(R.id.carousel_landscape_image, listB.get(i12));
                    remoteViews3.setTextViewText(R.id.carousel_landscape_desc, new WEHtmlParserInterface().fromHtml(callToActions.get(i12).getText()));
                    int i13 = i12;
                    PendingIntent pendingIntentConstructCarouselBrowsePendingIntent5 = PendingIntentFactory.constructCarouselBrowsePendingIntent(this.a, this.b, i13, TtmlNode.LEFT, "autocarousel_v1_left", bundle);
                    List<Bitmap> list3 = listB;
                    PendingIntent pendingIntentConstructCarouselBrowsePendingIntent6 = PendingIntentFactory.constructCarouselBrowsePendingIntent(this.a, this.b, i13, TtmlNode.RIGHT, "autocarousel_v1_right", bundle);
                    PendingIntent pendingIntentConstructPushClickPendingIntent4 = PendingIntentFactory.constructPushClickPendingIntent(this.a, this.b, callToActions.get(i12), z);
                    remoteViews3.setOnClickPendingIntent(R.id.prev, pendingIntentConstructCarouselBrowsePendingIntent5);
                    remoteViews3.setOnClickPendingIntent(R.id.next, pendingIntentConstructCarouselBrowsePendingIntent6);
                    remoteViews3.setOnClickPendingIntent(R.id.carousel_landscape_container, pendingIntentConstructPushClickPendingIntent4);
                    this.g.setOnClickPendingIntent(R.id.custom_head_container, pendingIntentConstructPushClickPendingIntent4);
                    int i14 = R.id.carousel_v1_viewflipper;
                    remoteViews.addView(i14, remoteViews3);
                    remoteViews.setInt(i14, "setFlipInterval", this.b.getCarouselV1Data().getAutoScrollTime());
                    i12++;
                    listB = list3;
                }
            }
        }
        RemoteViews remoteViews4 = this.g;
        int i15 = R.id.custom_base_container;
        remoteViews4.removeAllViews(i15);
        if (this.s) {
            k();
            remoteViews.setInt(R.id.carousel_v1_body, "setBackgroundColor", this.b.getBackgroundColor());
            this.g.setInt(R.id.custom_small_head_container, "setBackgroundColor", this.b.getBackgroundColor());
            this.g.setInt(R.id.custom_head_container, "setBackgroundColor", this.b.getBackgroundColor());
            this.g.setInt(R.id.custom_container, "setBackgroundColor", this.b.getBackgroundColor());
        } else {
            l();
        }
        this.g.addView(i15, remoteViews);
    }

    @Override // com.webengage.sdk.android.actions.render.j
    public void f() {
        if (this.b.getCarouselV1Data() != null) {
            String mode = this.b.getCarouselV1Data().getMODE();
            List<CarouselV1CallToAction> callToActions = this.b.getCarouselV1Data().getCallToActions();
            if (callToActions != null) {
                Iterator<CarouselV1CallToAction> it = callToActions.iterator();
                while (it.hasNext()) {
                    String imageURL = it.next().getImageURL();
                    if (imageURL != null && !imageURL.isEmpty()) {
                        HashMap map = new HashMap();
                        map.put("accept", "image/webp");
                        com.webengage.sdk.android.utils.m.g gVarA = a(new f.b(imageURL, com.webengage.sdk.android.utils.m.e.GET, this.a).a(6).a(mode).a((Map<String, String>) map).b(1).a());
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
                }
            }
            this.l = this.b.getCarouselV1Data().getSize() - 1;
        }
    }

    @Override // com.webengage.sdk.android.actions.render.j
    public void h() {
        Pair<Integer, Bitmap> pairA;
        String mode = this.b.getCarouselV1Data().getMODE();
        int size = this.b.getCarouselV1Data().getSize();
        this.b.getCarouselV1Data().getCallToActions();
        if (this.r) {
            for (int i = 0; i < size; i++) {
                Logger.d("WebEngage", "Adding " + size + " images to validImages");
                this.q = size;
                this.e.add((Bitmap) a(i, -1, size).second);
            }
            return;
        }
        if ("portrait".equals(mode)) {
            this.q = 3;
            if (!this.m.equals(TtmlNode.LEFT)) {
                if (this.m.equals(TtmlNode.RIGHT)) {
                    Pair<Integer, Bitmap> pairA2 = a(this.l, 1, size);
                    if (pairA2 != null) {
                        this.p = ((Integer) pairA2.first).intValue();
                    }
                    Pair<Integer, Bitmap> pairA3 = a((this.p + 1) % size, 1, size);
                    if (pairA3 != null) {
                        this.n = ((Integer) pairA3.first).intValue();
                    }
                    Pair<Integer, Bitmap> pairA4 = a((this.n + 1) % size, 1, size);
                    if (pairA2 != null) {
                        this.e.add((Bitmap) pairA2.second);
                    }
                    if (pairA3 != null) {
                        this.e.add((Bitmap) pairA3.second);
                    }
                    if (pairA4 != null) {
                        this.e.add((Bitmap) pairA4.second);
                        this.o = ((Integer) pairA4.first).intValue();
                        return;
                    }
                    return;
                }
                return;
            }
            pairA = a(this.l, -1, size);
            if (pairA != null) {
                this.o = ((Integer) pairA.first).intValue();
            }
            Pair<Integer, Bitmap> pairA5 = a(((this.o - 1) + size) % size, -1, size);
            if (pairA5 != null) {
                this.n = ((Integer) pairA5.first).intValue();
            }
            Pair<Integer, Bitmap> pairA6 = a(((this.n - 1) + size) % size, -1, size);
            if (pairA6 != null) {
                this.p = ((Integer) pairA6.first).intValue();
                this.e.add((Bitmap) pairA6.second);
            }
            if (pairA5 != null) {
                this.e.add((Bitmap) pairA5.second);
            }
            if (pairA == null) {
                return;
            }
        } else {
            if (!"landscape".equals(mode)) {
                return;
            }
            this.q = 1;
            if (TtmlNode.LEFT.equals(this.m)) {
                pairA = a(((this.l - 1) + size) % size, -1, size);
                if (pairA == null) {
                    return;
                }
            } else if (!TtmlNode.RIGHT.equals(this.m) || (pairA = a((this.l + 1) % size, 1, size)) == null) {
                return;
            }
            this.n = ((Integer) pairA.first).intValue();
        }
        this.e.add((Bitmap) pairA.second);
    }

    @Override // com.webengage.sdk.android.actions.render.j, com.webengage.sdk.android.callbacks.CustomPushRender
    public boolean onRender(Context context, PushNotificationData pushNotificationData) {
        if (pushNotificationData.getCarouselV1Data().getAutoScrollTime() != -1) {
            this.r = true;
        }
        if (pushNotificationData.getBackgroundColor() != Color.parseColor("#00000000")) {
            this.s = true;
        }
        if (Build.VERSION.SDK_INT >= 31 && context.getApplicationInfo().targetSdkVersion >= 31) {
            this.t = true;
        }
        return super.onRender(context, pushNotificationData);
    }

    @Override // com.webengage.sdk.android.actions.render.j, com.webengage.sdk.android.callbacks.CustomPushRerender
    public boolean onRerender(Context context, PushNotificationData pushNotificationData, Bundle bundle) {
        if (bundle != null) {
            this.k = Long.valueOf(bundle.getLong("when"));
            this.l = bundle.getInt("current");
            this.m = bundle.getString(NotificationCompat.CATEGORY_NAVIGATION);
            this.r = bundle.getBoolean("autcarousel_activated");
        }
        if (pushNotificationData.getBackgroundColor() != Color.parseColor("#00000000")) {
            this.s = true;
        }
        if (Build.VERSION.SDK_INT >= 31 && context.getApplicationInfo().targetSdkVersion >= 31) {
            this.t = true;
        }
        return super.onRerender(context, pushNotificationData, bundle);
    }
}
