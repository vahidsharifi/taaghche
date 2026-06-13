package com.webengage.sdk.android.actions.render;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.WebEngage;
import com.webengage.sdk.android.utils.WebEngageConstant;
import defpackage.p12;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class PushNotificationData extends b {
    private int accentColor;
    private String appName;
    private boolean autoExpand;
    private int backgroundColor;
    private JSONObject bigNotificationData;
    private BigPictureStyle bigPictureStyle;
    private BigTextStyle bigTextStyle;
    private List<CallToAction> callToActions;
    private CarouselV1 carouselV1;
    private JSONObject cta;
    private int currentIndex;
    private InboxStyle inboxStyle;
    private boolean isSticky;
    private Bitmap largeIcon;
    private RatingV1 ratingV1;
    private int smallIcon;
    private String style;

    public class BaseStyleData {
        private String bigContentTitle;
        private String message;
        private String summary;

        public BaseStyleData(JSONObject jSONObject) {
            this.bigContentTitle = null;
            this.message = null;
            this.summary = null;
            this.bigContentTitle = jSONObject.isNull("rt") ? PushNotificationData.this.getTitle() : jSONObject.optString("rt");
            this.message = jSONObject.isNull("rm") ? PushNotificationData.this.getContentText() : jSONObject.optString("rm");
            this.summary = jSONObject.isNull("rst") ? PushNotificationData.this.getContentSummary() : jSONObject.optString("rst");
        }

        public String getBigContentTitle() {
            return this.bigContentTitle;
        }

        public String getMessage() {
            return this.message;
        }

        public String getSummary() {
            return this.summary;
        }

        public void setBigContentTitle(String str) {
            this.bigContentTitle = str;
        }

        public void setMessage(String str) {
            this.message = str;
        }

        public void setSummary(String str) {
            this.summary = str;
        }
    }

    public class BigPictureStyle extends BaseStyleData {
        private String bigPictureUrl;

        public BigPictureStyle(JSONObject jSONObject) {
            super(jSONObject);
            this.bigPictureUrl = null;
            this.bigPictureUrl = jSONObject.isNull("image") ? null : jSONObject.optString("image");
        }

        public String getBigPictureUrl() {
            return this.bigPictureUrl;
        }

        public void setBigPictureUrl(String str) {
            this.bigPictureUrl = str;
        }
    }

    public class BigTextStyle extends BaseStyleData {
        private String bigText;

        public BigTextStyle(JSONObject jSONObject) {
            super(jSONObject);
            this.bigText = null;
            this.bigText = jSONObject.isNull("rm") ? PushNotificationData.this.getContentText() : jSONObject.optString("rm");
        }

        public String getBigText() {
            return this.bigText;
        }

        public void setBigText(String str) {
            this.bigText = str;
        }
    }

    public class CarouselV1 extends BaseStyleData {
        private final String MODE;
        private int autoScrollTime;
        private List<CarouselV1CallToAction> callToActions;
        private int size;

        public CarouselV1(JSONObject jSONObject) {
            super(jSONObject);
            this.callToActions = null;
            this.size = 0;
            this.autoScrollTime = -1;
            this.callToActions = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(FirebaseAnalytics.Param.ITEMS);
            if (jSONArrayOptJSONArray != null) {
                this.size = jSONArrayOptJSONArray.length();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null && !jSONObjectOptJSONObject.isNull("id") && !jSONObjectOptJSONObject.isNull("image")) {
                        this.callToActions.add(new CarouselV1CallToAction(jSONObjectOptJSONObject.optString("id"), jSONObjectOptJSONObject.optString("actionText"), jSONObjectOptJSONObject.optString("actionLink"), jSONObjectOptJSONObject.optString("image")));
                    }
                }
            }
            this.MODE = jSONObject.optString("mode", "landscape");
            this.autoScrollTime = jSONObject.optInt("ast", -1);
        }

        public int getAutoScrollTime() {
            return this.autoScrollTime;
        }

        public List<CarouselV1CallToAction> getCallToActions() {
            return this.callToActions;
        }

        public String getMODE() {
            return this.MODE;
        }

        public int getSize() {
            return this.size;
        }

        public void setAutoScrollTime(int i) {
            this.autoScrollTime = i;
        }

        public void setCallToActions(List<CarouselV1CallToAction> list) {
            this.callToActions = list;
        }
    }

    public class InboxStyle extends BaseStyleData {
        private List<String> lines;

        public InboxStyle(JSONObject jSONObject) {
            super(jSONObject);
            this.lines = null;
            JSONArray jSONArrayOptJSONArray = jSONObject.isNull("lines") ? null : jSONObject.optJSONArray("lines");
            if (jSONArrayOptJSONArray != null) {
                this.lines = new LinkedList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    this.lines.add(jSONArrayOptJSONArray.optString(i));
                }
            }
        }

        public List<String> getInboxLines() {
            return this.lines;
        }

        public void setLines(List<String> list) {
            this.lines = list;
        }
    }

    public class RatingV1 extends BaseStyleData {
        private int contentBackgroundColor;
        private String contentMessage;
        private int contentTextColor;
        private String contentTitle;
        private String iconUrl;
        private String imageUrl;
        private int rateScale;
        private int rateValue;
        private CallToAction submitCTA;

        public RatingV1(JSONObject jSONObject) {
            super(jSONObject);
            this.contentBackgroundColor = Color.parseColor("#00000000");
            this.imageUrl = null;
            this.contentTitle = null;
            this.contentMessage = null;
            this.iconUrl = null;
            this.rateScale = 5;
            this.contentTextColor = Color.parseColor("#000000");
            this.submitCTA = null;
            this.rateValue = -1;
            if (jSONObject != null) {
                this.imageUrl = jSONObject.isNull("image") ? null : jSONObject.optString("image");
                this.iconUrl = jSONObject.isNull("icon") ? null : jSONObject.optString("icon");
                this.rateScale = jSONObject.optInt("rateScale", 5);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(FirebaseAnalytics.Param.CONTENT);
                if (jSONObjectOptJSONObject != null) {
                    this.contentTitle = jSONObjectOptJSONObject.isNull("title") ? null : jSONObjectOptJSONObject.optString("title");
                    this.contentMessage = jSONObjectOptJSONObject.isNull("message") ? null : jSONObjectOptJSONObject.optString("message");
                    if (!jSONObjectOptJSONObject.isNull("textColor")) {
                        this.contentTextColor = Color.parseColor(jSONObjectOptJSONObject.optString("textColor"));
                    }
                    if (!jSONObjectOptJSONObject.isNull("bckColor")) {
                        try {
                            this.contentBackgroundColor = Color.parseColor(jSONObjectOptJSONObject.optString("bckColor"));
                        } catch (Exception unused) {
                            Logger.e("WebEngage", "Error parsing bckColor. Not setting background color");
                        }
                    }
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("submitCTA");
                if (jSONObjectOptJSONObject2 != null) {
                    this.submitCTA = new CallToAction(jSONObjectOptJSONObject2.optString("id"), jSONObjectOptJSONObject2.isNull("actionText") ? "Submit" : jSONObjectOptJSONObject2.optString("actionText"), jSONObjectOptJSONObject2.optString("actionLink"), false, false);
                } else {
                    this.submitCTA = new CallToAction(null, "Submit", null, false, false);
                }
            }
        }

        public int getContentBackgroundColor() {
            return this.contentBackgroundColor;
        }

        public String getContentMessage() {
            return this.contentMessage;
        }

        public int getContentTextColor() {
            return this.contentTextColor;
        }

        public String getContentTitle() {
            return this.contentTitle;
        }

        public String getIconUrl() {
            return this.iconUrl;
        }

        public String getImageUrl() {
            return this.imageUrl;
        }

        public int getRateScale() {
            return this.rateScale;
        }

        public int getRateValue() {
            return this.rateValue;
        }

        public CallToAction getSubmitCTA() {
            return this.submitCTA;
        }

        public void setRateValue(int i) {
            this.rateValue = i;
        }
    }

    public PushNotificationData(JSONObject jSONObject, Context context) {
        super(jSONObject, "system_tray", context);
        this.bigNotificationData = null;
        this.bigPictureStyle = null;
        this.bigTextStyle = null;
        this.inboxStyle = null;
        this.carouselV1 = null;
        this.ratingV1 = null;
        this.style = null;
        this.largeIcon = null;
        this.smallIcon = -1;
        this.appName = null;
        this.autoExpand = true;
        this.accentColor = -1;
        this.currentIndex = 0;
        this.isSticky = false;
        this.backgroundColor = Color.parseColor("#00000000");
        this.bigNotificationData = jSONObject.isNull("expandableDetails") ? null : jSONObject.optJSONObject("expandableDetails");
        this.callToActions = readCallToActions(jSONObject, context);
        this.accentColor = WebEngage.get().getWebEngageConfig().getAccentColor();
        int pushSmallIcon = WebEngage.get().getWebEngageConfig().getPushSmallIcon();
        this.smallIcon = pushSmallIcon;
        if (pushSmallIcon == -1) {
            this.smallIcon = context.getApplicationContext().getApplicationInfo().icon;
        }
        int pushLargeIcon = WebEngage.get().getWebEngageConfig().getPushLargeIcon();
        this.largeIcon = pushLargeIcon == -1 ? BitmapFactory.decodeResource(context.getApplicationContext().getResources(), context.getApplicationContext().getApplicationInfo().icon) : BitmapFactory.decodeResource(context.getApplicationContext().getResources(), pushLargeIcon);
        if (this.appName == null) {
            try {
                this.appName = context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
            } catch (Exception e) {
                Logger.e("WebEngage", e.toString() + " loading app name");
            }
        }
        this.isSticky = jSONObject.optBoolean("s", false);
        if (!jSONObject.isNull("bckColor")) {
            try {
                if (!TextUtils.isEmpty(jSONObject.getString("bckColor"))) {
                    this.backgroundColor = Color.parseColor(jSONObject.getString("bckColor"));
                    Logger.d("WebEngage", "BackGround color : " + this.backgroundColor);
                }
            } catch (Exception e2) {
                StringBuilder sbA = p12.a("Exception while parsing bckColor ");
                sbA.append(e2.toString());
                Logger.e("WebEngage", sbA.toString());
                this.backgroundColor = Color.parseColor("#00000000");
                StringBuilder sbA2 = p12.a("BackGround color : ");
                sbA2.append(this.backgroundColor);
                Logger.d("WebEngage", sbA2.toString());
            }
        }
        JSONObject jSONObject2 = this.bigNotificationData;
        if (jSONObject2 == null || jSONObject2.isNull(TtmlNode.TAG_STYLE)) {
            return;
        }
        String strOptString = this.bigNotificationData.optString(TtmlNode.TAG_STYLE);
        this.style = strOptString;
        if ("BIG_TEXT".equalsIgnoreCase(strOptString)) {
            this.bigTextStyle = new BigTextStyle(this.bigNotificationData);
            return;
        }
        if ("BIG_PICTURE".equalsIgnoreCase(this.style)) {
            this.bigPictureStyle = new BigPictureStyle(this.bigNotificationData);
            return;
        }
        if ("INBOX".equalsIgnoreCase(this.style)) {
            this.inboxStyle = new InboxStyle(this.bigNotificationData);
            return;
        }
        if ("CAROUSEL_V1".equalsIgnoreCase(this.style)) {
            CarouselV1 carouselV1 = new CarouselV1(this.bigNotificationData);
            this.carouselV1 = carouselV1;
            this.callToActions.addAll(carouselV1.getCallToActions());
        } else if ("RATING_V1".equalsIgnoreCase(this.style)) {
            RatingV1 ratingV1 = new RatingV1(this.bigNotificationData);
            this.ratingV1 = ratingV1;
            if (ratingV1.getSubmitCTA() != null) {
                this.callToActions.add(this.ratingV1.getSubmitCTA());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.List<com.webengage.sdk.android.actions.render.CallToAction> readCallToActions(org.json.JSONObject r20, android.content.Context r21) {
        /*
            Method dump skipped, instruction units count: 418
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.render.PushNotificationData.readCallToActions(org.json.JSONObject, android.content.Context):java.util.List");
    }

    public boolean equals(Object obj) {
        if (obj instanceof PushNotificationData) {
            return getExperimentId().equals(((PushNotificationData) obj).getExperimentId());
        }
        return false;
    }

    public int getAccentColor() {
        return this.accentColor;
    }

    public List<CallToAction> getActions() {
        List<CallToAction> list = this.callToActions;
        ArrayList arrayList = null;
        if (list != null && list.size() > 0) {
            for (CallToAction callToAction : this.callToActions) {
                if (callToAction != null && !callToAction.isPrimeAction() && callToAction.isNative()) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(callToAction);
                }
            }
        }
        return arrayList;
    }

    public String getAppName() {
        return this.appName;
    }

    public boolean getAutoExpand() {
        return this.autoExpand;
    }

    public int getBackgroundColor() {
        return this.backgroundColor;
    }

    public BigPictureStyle getBigPictureStyleData() {
        return this.bigPictureStyle;
    }

    public BigTextStyle getBigTextStyleData() {
        return this.bigTextStyle;
    }

    public CallToAction getCallToActionById(String str) {
        List<CallToAction> list = this.callToActions;
        if (list == null || list.size() <= 0 || str == null || str.isEmpty()) {
            return null;
        }
        for (CallToAction callToAction : this.callToActions) {
            if (callToAction != null && str.equals(callToAction.getId())) {
                return callToAction;
            }
        }
        return null;
    }

    public List<CallToAction> getCallToActions() {
        return this.callToActions;
    }

    public CarouselV1 getCarouselV1Data() {
        return this.carouselV1;
    }

    @Override // com.webengage.sdk.android.actions.render.b
    public /* bridge */ /* synthetic */ String getChannelId() {
        return super.getChannelId();
    }

    @Override // com.webengage.sdk.android.actions.render.b
    public /* bridge */ /* synthetic */ String getContentSummary() {
        return super.getContentSummary();
    }

    @Override // com.webengage.sdk.android.actions.render.b
    public /* bridge */ /* synthetic */ String getContentText() {
        return super.getContentText();
    }

    public int getCurrentIndex() {
        return this.currentIndex;
    }

    @Override // com.webengage.sdk.android.actions.render.b
    public /* bridge */ /* synthetic */ Bundle getCustomData() {
        return super.getCustomData();
    }

    @Override // com.webengage.sdk.android.actions.render.b
    public /* bridge */ /* synthetic */ String getExperimentId() {
        return super.getExperimentId();
    }

    public InboxStyle getInboxStyleData() {
        return this.inboxStyle;
    }

    public Bitmap getLargeIcon() {
        return this.largeIcon;
    }

    @Override // com.webengage.sdk.android.actions.render.b
    public /* bridge */ /* synthetic */ int getLedColor() {
        return super.getLedColor();
    }

    public CallToAction getPrimeCallToAction() {
        List<CallToAction> list = this.callToActions;
        if (list == null || list.size() <= 0) {
            return null;
        }
        for (CallToAction callToAction : this.callToActions) {
            if (callToAction != null && callToAction.isPrimeAction()) {
                return callToAction;
            }
        }
        return null;
    }

    @Override // com.webengage.sdk.android.actions.render.b
    public /* bridge */ /* synthetic */ int getPriority() {
        return super.getPriority();
    }

    @Override // com.webengage.sdk.android.actions.render.b
    public /* bridge */ /* synthetic */ JSONObject getPushPayloadJSON() {
        return super.getPushPayloadJSON();
    }

    public RatingV1 getRatingV1() {
        return this.ratingV1;
    }

    public int getSmallIcon() {
        return this.smallIcon;
    }

    @Override // com.webengage.sdk.android.actions.render.b
    public /* bridge */ /* synthetic */ Uri getSound() {
        return super.getSound();
    }

    public WebEngageConstant.STYLE getStyle() {
        try {
            return WebEngageConstant.STYLE.valueOf(this.style);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.webengage.sdk.android.actions.render.b
    public /* bridge */ /* synthetic */ String getTitle() {
        return super.getTitle();
    }

    @Override // com.webengage.sdk.android.actions.render.b
    public /* bridge */ /* synthetic */ String getVariationId() {
        return super.getVariationId();
    }

    @Override // com.webengage.sdk.android.actions.render.b
    public /* bridge */ /* synthetic */ boolean getVibrateFlag() {
        return super.getVibrateFlag();
    }

    public int hashCode() {
        return getExperimentId().hashCode();
    }

    @Override // com.webengage.sdk.android.actions.render.b
    public /* bridge */ /* synthetic */ boolean isAmplified() {
        return super.isAmplified();
    }

    public boolean isBigNotification() {
        return this.bigNotificationData != null;
    }

    public boolean isCustomRender() {
        Bundle customData = getCustomData();
        return customData != null && customData.containsKey("we_custom_render") && Boolean.parseBoolean(customData.getString("we_custom_render"));
    }

    public boolean isSticky() {
        return this.isSticky;
    }

    public void setAccentColor(int i) {
        this.accentColor = i;
    }

    public void setAutoExpand(boolean z) {
        this.autoExpand = z;
    }

    public void setBackgroundColor(int i) {
        this.backgroundColor = i;
    }

    @Override // com.webengage.sdk.android.actions.render.b
    public /* bridge */ /* synthetic */ void setChannelId(String str) {
        super.setChannelId(str);
    }

    @Override // com.webengage.sdk.android.actions.render.b
    public /* bridge */ /* synthetic */ void setContentSummary(String str) {
        super.setContentSummary(str);
    }

    @Override // com.webengage.sdk.android.actions.render.b
    public /* bridge */ /* synthetic */ void setContentText(String str) {
        super.setContentText(str);
    }

    public void setCurrentIndex(int i) {
        this.currentIndex = i;
    }

    @Override // com.webengage.sdk.android.actions.render.b
    @Deprecated
    public /* bridge */ /* synthetic */ void setCustomData(Bundle bundle) {
        super.setCustomData(bundle);
    }

    public void setLargerIcon(Bitmap bitmap) {
        this.largeIcon = bitmap;
    }

    @Override // com.webengage.sdk.android.actions.render.b
    public /* bridge */ /* synthetic */ void setLedLight(int i) {
        super.setLedLight(i);
    }

    @Override // com.webengage.sdk.android.actions.render.b
    @Deprecated
    public /* bridge */ /* synthetic */ void setPriority(int i) {
        super.setPriority(i);
    }

    @Override // com.webengage.sdk.android.actions.render.b
    public /* bridge */ /* synthetic */ void setShouldRender(boolean z) {
        super.setShouldRender(z);
    }

    public void setSmallIcon(int i) {
        this.smallIcon = i;
    }

    @Override // com.webengage.sdk.android.actions.render.b
    @Deprecated
    public /* bridge */ /* synthetic */ void setSound(Uri uri) {
        super.setSound(uri);
    }

    public void setSticky(boolean z) {
        this.isSticky = z;
    }

    @Override // com.webengage.sdk.android.actions.render.b
    public /* bridge */ /* synthetic */ void setTitle(String str) {
        super.setTitle(str);
    }

    @Override // com.webengage.sdk.android.actions.render.b
    @Deprecated
    public /* bridge */ /* synthetic */ void setVibrateFlag(boolean z) {
        super.setVibrateFlag(z);
    }

    @Override // com.webengage.sdk.android.actions.render.b
    public /* bridge */ /* synthetic */ boolean shouldRender() {
        return super.shouldRender();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String property = System.getProperty("line.separator");
        sb.append(getClass().getName() + " Object { " + property);
        sb.append(" Experiment Id : " + getExperimentId() + property);
        sb.append(" Variation Id : " + getVariationId() + property);
        sb.append(" Title : " + getTitle() + property);
        sb.append(" Message : " + getContentText() + property);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Summary : ");
        sb2.append(getContentSummary() != null ? getContentSummary() : "null");
        sb2.append(property);
        sb.append(sb2.toString());
        if (getPrimeCallToAction() != null) {
            StringBuilder sbA = p12.a(" Main CTA : ");
            sbA.append(getPrimeCallToAction());
            sbA.append(" ID : ");
            sbA.append(getPrimeCallToAction().getId());
            sbA.append(property);
            sb.append(sbA.toString());
        }
        StringBuilder sbA2 = p12.a(" Custom Data : ");
        sbA2.append(getCustomData() != null ? getCustomData().toString() : "null");
        sbA2.append(property);
        sb.append(sbA2.toString());
        if (this.bigNotificationData != null) {
            StringBuilder sbA3 = p12.a(" Expandable Details : ");
            sbA3.append(this.bigNotificationData.toString());
            sbA3.append(property);
            sb.append(sbA3.toString());
        }
        StringBuilder sbA4 = p12.a(" Amplified: ");
        sbA4.append(isAmplified());
        sbA4.append(property);
        sb.append(sbA4.toString());
        sb.append("}");
        return sb.toString();
    }
}
