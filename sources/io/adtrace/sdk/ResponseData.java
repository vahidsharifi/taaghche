package io.adtrace.sdk;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ResponseData {
    public ActivityKind activityKind;
    public String adid;
    public AdTraceAttribution attribution;
    public JSONObject jsonResponse;
    public String message;
    public boolean success;
    public String timestamp;
    public TrackingState trackingState;
    public boolean willRetry;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ActivityKind.values().length];
            a = iArr;
            try {
                iArr[ActivityKind.SESSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ActivityKind.CLICK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ActivityKind.ATTRIBUTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ActivityKind.EVENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static ResponseData buildResponseData(ActivityPackage activityPackage) {
        ResponseData sessionResponseData;
        ResponseData sdkClickResponseData;
        ActivityKind activityKind = activityPackage.getActivityKind();
        int i = a.a[activityKind.ordinal()];
        if (i != 1) {
            if (i == 2) {
                sdkClickResponseData = new SdkClickResponseData();
            } else if (i == 3) {
                sdkClickResponseData = new AttributionResponseData();
            } else if (i != 4) {
                sdkClickResponseData = new ResponseData();
            } else {
                sessionResponseData = new EventResponseData(activityPackage);
            }
            sdkClickResponseData.activityKind = activityKind;
            return sdkClickResponseData;
        }
        sessionResponseData = new SessionResponseData(activityPackage);
        sdkClickResponseData = sessionResponseData;
        sdkClickResponseData.activityKind = activityKind;
        return sdkClickResponseData;
    }

    public String toString() {
        return Util.formatString("message:%s timestamp:%s json:%s", this.message, this.timestamp, this.jsonResponse);
    }
}
