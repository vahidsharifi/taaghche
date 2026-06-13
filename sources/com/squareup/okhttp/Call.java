package com.squareup.okhttp;

import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.util.FileTypes;
import com.squareup.okhttp.Interceptor;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.internal.Internal;
import com.squareup.okhttp.internal.NamedRunnable;
import com.squareup.okhttp.internal.http.HttpEngine;
import com.squareup.okhttp.internal.http.RequestException;
import com.squareup.okhttp.internal.http.RouteException;
import defpackage.ad0;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes2.dex */
public class Call {
    public volatile boolean canceled;
    private final OkHttpClient client;
    public HttpEngine engine;
    private boolean executed;
    public Request originalRequest;

    public class a implements Interceptor.Chain {
        public final int a;
        public final Request b;
        public final boolean c;

        public a(int i, Request request, boolean z) {
            this.a = i;
            this.b = request;
            this.c = z;
        }

        @Override // com.squareup.okhttp.Interceptor.Chain
        public final Connection connection() {
            return null;
        }

        @Override // com.squareup.okhttp.Interceptor.Chain
        public final Response proceed(Request request) {
            if (this.a >= Call.this.client.interceptors().size()) {
                return Call.this.getResponse(request, this.c);
            }
            Call call = Call.this;
            return call.client.interceptors().get(this.a).intercept(call.new a(this.a + 1, request, this.c));
        }

        @Override // com.squareup.okhttp.Interceptor.Chain
        public final Request request() {
            return this.b;
        }
    }

    public final class b extends NamedRunnable {
        public final Callback a;
        public final boolean b;

        public b(Callback callback, boolean z) {
            super("OkHttp %s", Call.this.originalRequest.urlString());
            this.a = callback;
            this.b = z;
        }

        @Override // com.squareup.okhttp.internal.NamedRunnable
        public final void execute() {
            IOException e;
            boolean z = true;
            try {
                try {
                    Response responseWithInterceptorChain = Call.this.getResponseWithInterceptorChain(this.b);
                    try {
                        if (Call.this.canceled) {
                            this.a.onFailure(Call.this.originalRequest, new IOException("Canceled"));
                        } else {
                            this.a.onResponse(responseWithInterceptorChain);
                        }
                    } catch (IOException e2) {
                        e = e2;
                        if (z) {
                            Internal.logger.log(Level.INFO, "Callback failure for " + Call.this.toLoggableString(), (Throwable) e);
                        } else {
                            this.a.onFailure(Call.this.engine.getRequest(), e);
                        }
                    }
                } finally {
                    Call.this.client.getDispatcher().finished(this);
                }
            } catch (IOException e3) {
                e = e3;
                z = false;
            }
        }
    }

    public Call(OkHttpClient okHttpClient, Request request) {
        this.client = okHttpClient.copyWithDefaults();
        this.originalRequest = request;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Response getResponseWithInterceptorChain(boolean z) {
        Request request = this.originalRequest;
        if (this.client.interceptors().size() <= 0) {
            return getResponse(request, z);
        }
        return this.client.interceptors().get(0).intercept(new a(0 + 1, request, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String toLoggableString() {
        String str = this.canceled ? "canceled call" : NotificationCompat.CATEGORY_CALL;
        try {
            return str + " to " + new URL(this.originalRequest.url(), "/...").toString();
        } catch (MalformedURLException unused) {
            return str;
        }
    }

    public void cancel() {
        this.canceled = true;
        HttpEngine httpEngine = this.engine;
        if (httpEngine != null) {
            httpEngine.disconnect();
        }
    }

    public void enqueue(Callback callback) {
        enqueue(callback, false);
    }

    public Response execute() {
        synchronized (this) {
            if (this.executed) {
                throw new IllegalStateException("Already Executed");
            }
            this.executed = true;
        }
        try {
            this.client.getDispatcher().executed(this);
            Response responseWithInterceptorChain = getResponseWithInterceptorChain(false);
            if (responseWithInterceptorChain != null) {
                return responseWithInterceptorChain;
            }
            throw new IOException("Canceled");
        } finally {
            this.client.getDispatcher().finished(this);
        }
    }

    public Response getResponse(Request request, boolean z) throws IOException {
        Response response;
        Request requestFollowUpRequest;
        RequestBody requestBodyBody = request.body();
        if (requestBodyBody != null) {
            Request.Builder builderNewBuilder = request.newBuilder();
            MediaType mediaTypeContentType = requestBodyBody.contentType();
            if (mediaTypeContentType != null) {
                builderNewBuilder.header(FileTypes.HEADER_CONTENT_TYPE, mediaTypeContentType.toString());
            }
            long jContentLength = requestBodyBody.contentLength();
            if (jContentLength != -1) {
                builderNewBuilder.header("Content-Length", Long.toString(jContentLength));
                builderNewBuilder.removeHeader("Transfer-Encoding");
            } else {
                builderNewBuilder.header("Transfer-Encoding", "chunked");
                builderNewBuilder.removeHeader("Content-Length");
            }
            request = builderNewBuilder.build();
        }
        this.engine = new HttpEngine(this.client, request, false, false, z, null, null, null, null);
        int i = 0;
        while (!this.canceled) {
            try {
                this.engine.sendRequest();
                this.engine.readResponse();
                response = this.engine.getResponse();
                requestFollowUpRequest = this.engine.followUpRequest();
            } catch (RequestException e) {
                throw e.getCause();
            } catch (RouteException e2) {
                HttpEngine httpEngineRecover = this.engine.recover(e2);
                if (httpEngineRecover == null) {
                    throw e2.getLastConnectException();
                }
                this.engine = httpEngineRecover;
            } catch (IOException e3) {
                HttpEngine httpEngineRecover2 = this.engine.recover(e3, null);
                if (httpEngineRecover2 == null) {
                    throw e3;
                }
                this.engine = httpEngineRecover2;
            }
            if (requestFollowUpRequest == null) {
                if (!z) {
                    this.engine.releaseConnection();
                }
                return response;
            }
            i++;
            if (i > 20) {
                throw new ProtocolException(ad0.d("Too many follow-up requests: ", i));
            }
            if (!this.engine.sameConnection(requestFollowUpRequest.url())) {
                this.engine.releaseConnection();
            }
            this.engine = new HttpEngine(this.client, requestFollowUpRequest, false, false, z, this.engine.close(), null, null, response);
        }
        this.engine.releaseConnection();
        throw new IOException("Canceled");
    }

    public boolean isCanceled() {
        return this.canceled;
    }

    public Object tag() {
        return this.originalRequest.tag();
    }

    public void enqueue(Callback callback, boolean z) {
        synchronized (this) {
            if (this.executed) {
                throw new IllegalStateException("Already Executed");
            }
            this.executed = true;
        }
        this.client.getDispatcher().enqueue(new b(callback, z));
    }
}
