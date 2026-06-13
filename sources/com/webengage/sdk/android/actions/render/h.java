package com.webengage.sdk.android.actions.render;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.WebEngage;
import com.webengage.sdk.android.actions.database.DataHolder;
import com.webengage.sdk.android.g0;
import com.webengage.sdk.android.utils.WebEngageConstant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class h extends com.webengage.sdk.android.a {
    private final Context c;
    private PushNotificationData d;
    private String e;
    private boolean f;
    private boolean g;
    private Map<String, Object> h;
    private Map<String, Object> i;
    private Map<String, Object> j;

    public h(Context context) {
        super(context);
        this.d = null;
        this.e = "";
        this.f = true;
        this.g = false;
        this.h = null;
        this.i = null;
        this.j = null;
        this.c = context.getApplicationContext();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    @Override // com.webengage.sdk.android.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object d(java.lang.Object r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L71
            com.webengage.sdk.android.actions.render.PushNotificationData r4 = r3.d
            boolean r4 = r4.isCustomRender()
            boolean r0 = r3.f
            java.lang.String r1 = "WebEngage"
            if (r0 == 0) goto L3c
            android.content.Context r0 = r3.c
            com.webengage.sdk.android.i r0 = r3.a(r0)
            if (r4 == 0) goto L1d
            boolean r4 = r0.a()
            if (r4 == 0) goto L1d
            goto L27
        L1d:
            com.webengage.sdk.android.actions.render.PushNotificationData r4 = r3.d
            com.webengage.sdk.android.utils.WebEngageConstant$STYLE r4 = r4.getStyle()
            com.webengage.sdk.android.callbacks.CustomPushRender r0 = com.webengage.sdk.android.actions.render.k.a(r4)
        L27:
            if (r0 == 0) goto L36
            android.content.Context r4 = r3.c
            com.webengage.sdk.android.actions.render.PushNotificationData r1 = r3.d
            boolean r4 = r0.onRender(r4, r1)
        L31:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        L36:
            java.lang.String r4 = "CustomPushRender is null"
        L38:
            com.webengage.sdk.android.Logger.e(r1, r4)
            goto L71
        L3c:
            java.util.Map<java.lang.String, java.lang.Object> r4 = r3.j
            android.os.Bundle r4 = com.webengage.sdk.android.utils.l.c(r4)
            r0 = 0
            if (r4 == 0) goto L4e
            java.lang.String r2 = "we_wk_render"
            boolean r2 = r4.getBoolean(r2, r0)
            if (r2 == 0) goto L4e
            r0 = 1
        L4e:
            r3.g = r0
            if (r0 == 0) goto L5d
            com.webengage.sdk.android.actions.render.PushNotificationData r0 = r3.d
            com.webengage.sdk.android.utils.WebEngageConstant$STYLE r0 = r0.getStyle()
            com.webengage.sdk.android.callbacks.CustomPushRerender r0 = com.webengage.sdk.android.actions.render.k.b(r0)
            goto L63
        L5d:
            android.content.Context r0 = r3.c
            com.webengage.sdk.android.i r0 = r3.a(r0)
        L63:
            if (r0 == 0) goto L6e
            android.content.Context r1 = r3.c
            com.webengage.sdk.android.actions.render.PushNotificationData r2 = r3.d
            boolean r4 = r0.onRerender(r1, r2, r4)
            goto L31
        L6e:
            java.lang.String r4 = "CustomPushRerender is null"
            goto L38
        L71:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.render.h.d(java.lang.Object):java.lang.Object");
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Map<String, Object> map) {
        boolean zBooleanValue = ((Boolean) map.get("first_time")).booleanValue();
        this.f = zBooleanValue;
        Object obj = map.get("action_data");
        if (zBooleanValue) {
            this.e = (String) obj;
        } else {
            com.webengage.sdk.android.l lVar = (com.webengage.sdk.android.l) obj;
            this.h = lVar.l();
            this.i = lVar.c();
            this.j = lVar.f();
            Map<String, Object> map2 = this.h;
            if (map2 != null) {
                obj = map2.get("id");
                this.e = (String) obj;
            }
        }
        try {
            this.d = new PushNotificationData(new JSONObject(c(this.e)), this.c);
            if (this.i == null) {
                this.i = new HashMap();
            }
            this.i.put("amplified", Boolean.valueOf(this.d.isAmplified()));
            if (!this.f) {
                return this.d;
            }
            HashMap map3 = new HashMap();
            this.h = map3;
            map3.put("experiment_id", this.d.getExperimentId());
            this.h.put("id", this.d.getVariationId());
            a(com.webengage.sdk.android.k.b("push_notification_received", this.h, this.i, null, this.c));
            if (!Boolean.valueOf(DataHolder.get().a(WebEngageConstant.a.PUSH)).booleanValue()) {
                Logger.e("WebEngage", "Push-opt-in is false, hence not rendering.");
                return null;
            }
            if (this.d != null) {
                PushNotificationData pushNotificationDataOnPushNotificationReceived = a(this.c).onPushNotificationReceived(this.c, this.d);
                if (pushNotificationDataOnPushNotificationReceived != null) {
                    this.d = pushNotificationDataOnPushNotificationReceived;
                }
                if (this.d.shouldRender()) {
                    return this.d;
                }
            }
            return null;
        } catch (Exception e) {
            b(e);
            return null;
        }
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
        g0 g0Var;
        com.webengage.sdk.android.l lVarB;
        if (obj != null) {
            if (!((Boolean) obj).booleanValue()) {
                Logger.e("WebEngage", "Push notification is not rendered.");
                return;
            }
            if (this.f) {
                a(com.webengage.sdk.android.k.b("push_notification_view", this.h, this.i, null, this.c));
                a(this.c).onPushNotificationShown(this.c, this.d);
                return;
            }
            if (this.d.getStyle() == WebEngageConstant.STYLE.CAROUSEL_V1 && this.d.getCarouselV1Data() != null) {
                List<CarouselV1CallToAction> callToActions = this.d.getCarouselV1Data().getCallToActions();
                int currentIndex = this.d.getCurrentIndex();
                int iIntValue = 0;
                Map<String, Object> map = this.j;
                if (map != null && map.containsKey("current") && this.j.get("current") != null) {
                    iIntValue = ((Integer) this.j.get("current")).intValue();
                }
                Map<String, Object> map2 = this.j;
                String str = (map2 == null || !map2.containsKey(NotificationCompat.CATEGORY_NAVIGATION) || this.j.get(NotificationCompat.CATEGORY_NAVIGATION) == null) ? TtmlNode.RIGHT : (String) this.j.get(NotificationCompat.CATEGORY_NAVIGATION);
                this.h.put("call_to_action", callToActions.get(currentIndex).getId());
                this.h.put("navigated_from", callToActions.get(iIntValue).getId());
                this.h.put(NotificationCompat.CATEGORY_NAVIGATION, str);
                Map<String, Object> map3 = this.j;
                if (map3 != null) {
                    this.i.putAll(map3);
                }
                g0Var = g0.b;
                lVarB = com.webengage.sdk.android.k.b("push_notification_item_view", this.h, this.i, null, this.c);
            } else {
                if (this.d.getStyle() == WebEngageConstant.STYLE.RATING_V1 || this.g) {
                    return;
                }
                Map<String, Object> map4 = this.j;
                if (map4 != null) {
                    this.i.putAll(map4);
                }
                g0Var = g0.b;
                lVarB = com.webengage.sdk.android.k.b("push_notification_rerender", this.h, this.i, this.j, this.c);
            }
            WebEngage.startService(com.webengage.sdk.android.o.a(g0Var, lVarB, this.c), this.c, null);
        }
    }
}
