package com.google.firebase.perf.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.util.URLWhitelist;
import com.google.firebase.perf.v1.NetworkRequestMetric;
import defpackage.p12;
import java.net.URI;

/* JADX INFO: loaded from: classes2.dex */
final class FirebasePerfNetworkValidator extends PerfMetricValidator {
    private static final int EMPTY_PORT = -1;
    private static final String HTTPS = "https";
    private static final String HTTP_SCHEMA = "http";
    private static final AndroidLogger logger = AndroidLogger.getInstance();
    private final Context context;
    private final NetworkRequestMetric mNetworkMetric;

    public FirebasePerfNetworkValidator(NetworkRequestMetric networkRequestMetric, Context context) {
        this.context = context;
        this.mNetworkMetric = networkRequestMetric;
    }

    @Nullable
    private URI getResultUrl(@Nullable String str) {
        if (str == null) {
            return null;
        }
        try {
            return URI.create(str);
        } catch (IllegalArgumentException | IllegalStateException e) {
            logger.warn(String.format("getResultUrl throws exception %s", e.getMessage()), new Object[0]);
            return null;
        }
    }

    private boolean isBlank(@Nullable String str) {
        if (str == null) {
            return true;
        }
        return str.trim().isEmpty();
    }

    private boolean isEmptyUrl(@Nullable String str) {
        return isBlank(str);
    }

    private boolean isValidHost(@Nullable String str) {
        return (str == null || isBlank(str) || str.length() > 255) ? false : true;
    }

    private boolean isValidHttpResponseCode(int i) {
        return i > 0;
    }

    private boolean isValidPayload(long j) {
        return j >= 0;
    }

    private boolean isValidPort(int i) {
        return i == -1 || i > 0;
    }

    private boolean isValidScheme(@Nullable String str) {
        if (str == null) {
            return false;
        }
        return "http".equalsIgnoreCase(str) || "https".equalsIgnoreCase(str);
    }

    private boolean isValidTime(long j) {
        return j >= 0;
    }

    private boolean isValidUserInfo(@Nullable String str) {
        return str == null;
    }

    private boolean isWhitelisted(@Nullable URI uri, @NonNull Context context) {
        if (uri == null) {
            return false;
        }
        return URLWhitelist.isURLWhitelisted(uri, context);
    }

    public boolean isValidHttpMethod(@Nullable NetworkRequestMetric.HttpMethod httpMethod) {
        return (httpMethod == null || httpMethod == NetworkRequestMetric.HttpMethod.HTTP_METHOD_UNKNOWN) ? false : true;
    }

    @Override // com.google.firebase.perf.internal.PerfMetricValidator
    public boolean isValidPerfMetric() {
        if (isEmptyUrl(this.mNetworkMetric.getUrl())) {
            AndroidLogger androidLogger = logger;
            StringBuilder sbA = p12.a("URL is missing:");
            sbA.append(this.mNetworkMetric.getUrl());
            androidLogger.info(sbA.toString(), new Object[0]);
            return false;
        }
        URI resultUrl = getResultUrl(this.mNetworkMetric.getUrl());
        if (resultUrl == null) {
            logger.info("URL cannot be parsed", new Object[0]);
            return false;
        }
        if (!isWhitelisted(resultUrl, this.context)) {
            logger.info("URL fails whitelist rule: " + resultUrl, new Object[0]);
            return false;
        }
        if (!isValidHost(resultUrl.getHost())) {
            logger.info("URL host is null or invalid", new Object[0]);
            return false;
        }
        if (!isValidScheme(resultUrl.getScheme())) {
            logger.info("URL scheme is null or invalid", new Object[0]);
            return false;
        }
        if (!isValidUserInfo(resultUrl.getUserInfo())) {
            logger.info("URL user info is null", new Object[0]);
            return false;
        }
        if (!isValidPort(resultUrl.getPort())) {
            logger.info("URL port is less than or equal to 0", new Object[0]);
            return false;
        }
        if (!isValidHttpMethod(this.mNetworkMetric.hasHttpMethod() ? this.mNetworkMetric.getHttpMethod() : null)) {
            AndroidLogger androidLogger2 = logger;
            StringBuilder sbA2 = p12.a("HTTP Method is null or invalid: ");
            sbA2.append(this.mNetworkMetric.getHttpMethod());
            androidLogger2.info(sbA2.toString(), new Object[0]);
            return false;
        }
        if (this.mNetworkMetric.hasHttpResponseCode() && !isValidHttpResponseCode(this.mNetworkMetric.getHttpResponseCode())) {
            AndroidLogger androidLogger3 = logger;
            StringBuilder sbA3 = p12.a("HTTP ResponseCode is a negative value:");
            sbA3.append(this.mNetworkMetric.getHttpResponseCode());
            androidLogger3.info(sbA3.toString(), new Object[0]);
            return false;
        }
        if (this.mNetworkMetric.hasRequestPayloadBytes() && !isValidPayload(this.mNetworkMetric.getRequestPayloadBytes())) {
            AndroidLogger androidLogger4 = logger;
            StringBuilder sbA4 = p12.a("Request Payload is a negative value:");
            sbA4.append(this.mNetworkMetric.getRequestPayloadBytes());
            androidLogger4.info(sbA4.toString(), new Object[0]);
            return false;
        }
        if (this.mNetworkMetric.hasResponsePayloadBytes() && !isValidPayload(this.mNetworkMetric.getResponsePayloadBytes())) {
            AndroidLogger androidLogger5 = logger;
            StringBuilder sbA5 = p12.a("Response Payload is a negative value:");
            sbA5.append(this.mNetworkMetric.getResponsePayloadBytes());
            androidLogger5.info(sbA5.toString(), new Object[0]);
            return false;
        }
        if (!this.mNetworkMetric.hasClientStartTimeUs() || this.mNetworkMetric.getClientStartTimeUs() <= 0) {
            AndroidLogger androidLogger6 = logger;
            StringBuilder sbA6 = p12.a("Start time of the request is null, or zero, or a negative value:");
            sbA6.append(this.mNetworkMetric.getClientStartTimeUs());
            androidLogger6.info(sbA6.toString(), new Object[0]);
            return false;
        }
        if (this.mNetworkMetric.hasTimeToRequestCompletedUs() && !isValidTime(this.mNetworkMetric.getTimeToRequestCompletedUs())) {
            AndroidLogger androidLogger7 = logger;
            StringBuilder sbA7 = p12.a("Time to complete the request is a negative value:");
            sbA7.append(this.mNetworkMetric.getTimeToRequestCompletedUs());
            androidLogger7.info(sbA7.toString(), new Object[0]);
            return false;
        }
        if (this.mNetworkMetric.hasTimeToResponseInitiatedUs() && !isValidTime(this.mNetworkMetric.getTimeToResponseInitiatedUs())) {
            AndroidLogger androidLogger8 = logger;
            StringBuilder sbA8 = p12.a("Time from the start of the request to the start of the response is null or a negative value:");
            sbA8.append(this.mNetworkMetric.getTimeToResponseInitiatedUs());
            androidLogger8.info(sbA8.toString(), new Object[0]);
            return false;
        }
        if (this.mNetworkMetric.hasTimeToResponseCompletedUs() && this.mNetworkMetric.getTimeToResponseCompletedUs() > 0) {
            if (this.mNetworkMetric.hasHttpResponseCode()) {
                return true;
            }
            logger.info("Did not receive a HTTP Response Code", new Object[0]);
            return false;
        }
        AndroidLogger androidLogger9 = logger;
        StringBuilder sbA9 = p12.a("Time from the start of the request to the end of the response is null, negative or zero:");
        sbA9.append(this.mNetworkMetric.getTimeToResponseCompletedUs());
        androidLogger9.info(sbA9.toString(), new Object[0]);
        return false;
    }
}
