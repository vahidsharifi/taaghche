package io.adtrace.sdk;

import defpackage.p12;
import io.adtrace.sdk.scheduler.SingleThreadCachedScheduler;
import io.adtrace.sdk.scheduler.ThreadExecutor;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public class RequestHandler implements IRequestHandler {
    private WeakReference<IActivityHandler> activityHandlerWeakRef;
    private String basePath;
    private String gdprPath;
    private WeakReference<IPackageHandler> packageHandlerWeakRef;
    private ILogger logger = AdTraceFactory.getLogger();
    private ThreadExecutor executor = new SingleThreadCachedScheduler("RequestHandler");

    public class a implements Runnable {
        public final /* synthetic */ ActivityPackage a;
        public final /* synthetic */ int b;

        public a(ActivityPackage activityPackage, int i) {
            this.a = activityPackage;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RequestHandler.this.sendI(this.a, this.b);
        }
    }

    public RequestHandler(IActivityHandler iActivityHandler, IPackageHandler iPackageHandler) {
        init(iActivityHandler, iPackageHandler);
        this.basePath = iPackageHandler.getBasePath();
        this.gdprPath = iPackageHandler.getGdprPath();
    }

    private void closePackageI(ActivityPackage activityPackage, String str, Throwable th) {
        String string = Util.formatString("%s. (%s) Will retry later", activityPackage.getFailureMessage(), Util.getReasonString(str, th));
        this.logger.error(string, new Object[0]);
        ResponseData responseDataBuildResponseData = ResponseData.buildResponseData(activityPackage);
        responseDataBuildResponseData.message = string;
        IPackageHandler iPackageHandler = this.packageHandlerWeakRef.get();
        if (iPackageHandler == null) {
            return;
        }
        iPackageHandler.closeFirstPackage(responseDataBuildResponseData, activityPackage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendI(ActivityPackage activityPackage, int i) {
        String gdprUrl;
        IActivityHandler iActivityHandler;
        if (activityPackage.getActivityKind() != ActivityKind.GDPR) {
            gdprUrl = AdTraceFactory.getBaseUrl();
            if (this.basePath != null) {
                StringBuilder sbA = p12.a(gdprUrl);
                sbA.append(this.basePath);
                gdprUrl = sbA.toString();
            }
        } else {
            gdprUrl = AdTraceFactory.getGdprUrl();
            if (this.gdprPath != null) {
                StringBuilder sbA2 = p12.a(gdprUrl);
                sbA2.append(this.gdprPath);
                gdprUrl = sbA2.toString();
            }
        }
        StringBuilder sbA3 = p12.a(gdprUrl);
        sbA3.append(activityPackage.getPath());
        try {
            ResponseData responseDataCreatePOSTHttpsURLConnection = UtilNetworking.createPOSTHttpsURLConnection(sbA3.toString(), activityPackage, i);
            IPackageHandler iPackageHandler = this.packageHandlerWeakRef.get();
            if (iPackageHandler == null || (iActivityHandler = this.activityHandlerWeakRef.get()) == null) {
                return;
            }
            if (responseDataCreatePOSTHttpsURLConnection.trackingState == TrackingState.OPTED_OUT) {
                iActivityHandler.gotOptOutResponse();
            } else if (responseDataCreatePOSTHttpsURLConnection.jsonResponse == null) {
                iPackageHandler.closeFirstPackage(responseDataCreatePOSTHttpsURLConnection, activityPackage);
            } else {
                iPackageHandler.sendNextPackage(responseDataCreatePOSTHttpsURLConnection);
            }
        } catch (UnsupportedEncodingException e) {
            sendNextPackageI(activityPackage, "Failed to encode parameters", e);
        } catch (SocketTimeoutException e2) {
            closePackageI(activityPackage, "Request timed out", e2);
        } catch (IOException e3) {
            closePackageI(activityPackage, "Request failed", e3);
        } catch (Throwable th) {
            sendNextPackageI(activityPackage, "Runtime exception", th);
        }
    }

    private void sendNextPackageI(ActivityPackage activityPackage, String str, Throwable th) {
        String string = Util.formatString("%s. (%s)", activityPackage.getFailureMessage(), Util.getReasonString(str, th));
        this.logger.error(string, new Object[0]);
        ResponseData responseDataBuildResponseData = ResponseData.buildResponseData(activityPackage);
        responseDataBuildResponseData.message = string;
        IPackageHandler iPackageHandler = this.packageHandlerWeakRef.get();
        if (iPackageHandler == null) {
            return;
        }
        iPackageHandler.sendNextPackage(responseDataBuildResponseData);
    }

    @Override // io.adtrace.sdk.IRequestHandler
    public void init(IActivityHandler iActivityHandler, IPackageHandler iPackageHandler) {
        this.packageHandlerWeakRef = new WeakReference<>(iPackageHandler);
        this.activityHandlerWeakRef = new WeakReference<>(iActivityHandler);
    }

    @Override // io.adtrace.sdk.IRequestHandler
    public void sendPackage(ActivityPackage activityPackage, int i) {
        this.executor.submit(new a(activityPackage, i));
    }

    @Override // io.adtrace.sdk.IRequestHandler
    public void teardown() {
        this.logger.verbose("RequestHandler teardown", new Object[0]);
        ThreadExecutor threadExecutor = this.executor;
        if (threadExecutor != null) {
            threadExecutor.teardown();
        }
        WeakReference<IPackageHandler> weakReference = this.packageHandlerWeakRef;
        if (weakReference != null) {
            weakReference.clear();
        }
        WeakReference<IActivityHandler> weakReference2 = this.activityHandlerWeakRef;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.executor = null;
        this.packageHandlerWeakRef = null;
        this.activityHandlerWeakRef = null;
        this.logger = null;
    }
}
