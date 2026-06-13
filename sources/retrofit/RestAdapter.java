package retrofit;

import defpackage.ju0;
import defpackage.ku;
import defpackage.tx2;
import defpackage.ux2;
import defpackage.wc0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import retrofit.Profiler;
import retrofit.client.Client;
import retrofit.client.Header;
import retrofit.client.Request;
import retrofit.client.Response;
import retrofit.converter.ConversionException;
import retrofit.converter.Converter;
import retrofit.d;
import retrofit.e;
import retrofit.mime.MimeUtil;
import retrofit.mime.TypedByteArray;
import retrofit.mime.TypedInput;
import retrofit.mime.TypedOutput;

/* JADX INFO: loaded from: classes3.dex */
public class RestAdapter {
    public static final String IDLE_THREAD_NAME = "Retrofit-Idle";
    public static final String THREAD_PREFIX = "Retrofit-";
    public final Executor callbackExecutor;
    private final Client.Provider clientProvider;
    public final Converter converter;
    public final ErrorHandler errorHandler;
    public final Executor httpExecutor;
    public final Log log;
    public volatile LogLevel logLevel;
    private final Profiler profiler;
    public final RequestInterceptor requestInterceptor;
    private d rxSupport;
    public final Endpoint server;
    private final Map<Class<?>, Map<Method, ux2>> serviceMethodInfoCache;

    public interface Log {
        public static final Log NONE = new a();

        public static class a implements Log {
            @Override // retrofit.RestAdapter.Log
            public final void log(String str) {
            }
        }

        void log(String str);
    }

    public enum LogLevel {
        NONE,
        BASIC,
        HEADERS,
        HEADERS_AND_ARGS,
        FULL;

        public boolean log() {
            return this != NONE;
        }
    }

    public class b implements InvocationHandler {
        public final Map<Method, ux2> a;

        public class a implements d.b {
            public final /* synthetic */ Object[] a;

            public a(Object[] objArr) {
                this.a = objArr;
            }
        }

        /* JADX INFO: renamed from: retrofit.RestAdapter$b$b, reason: collision with other inner class name */
        public class C0178b extends ku {
            public final /* synthetic */ c d;
            public final /* synthetic */ ux2 e;
            public final /* synthetic */ Object[] f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0178b(Callback callback, Executor executor, ErrorHandler errorHandler, c cVar, ux2 ux2Var, Object[] objArr) {
                super(callback, executor, errorHandler);
                this.d = cVar;
                this.e = ux2Var;
                this.f = objArr;
            }
        }

        public b(Map<Method, ux2> map) {
            this.a = map;
        }

        public final Object a(RequestInterceptor requestInterceptor, ux2 ux2Var, Object[] objArr) {
            int i;
            String str = null;
            try {
                try {
                    try {
                        ux2Var.b();
                        String url = RestAdapter.this.server.getUrl();
                        retrofit.b bVar = new retrofit.b(url, ux2Var, RestAdapter.this.converter);
                        bVar.f(objArr);
                        requestInterceptor.intercept(bVar);
                        Request requestE = bVar.e();
                        String url2 = requestE.getUrl();
                        try {
                            if (!ux2Var.c) {
                                int iIndexOf = url2.indexOf("?", url.length());
                                if (iIndexOf == -1) {
                                    iIndexOf = url2.length();
                                }
                                Thread.currentThread().setName(RestAdapter.THREAD_PREFIX + url2.substring(url.length(), iIndexOf));
                            }
                            if (RestAdapter.this.logLevel.log()) {
                                requestE = RestAdapter.this.logAndReplaceRequest("HTTP", requestE, objArr);
                            }
                            Object objBeforeCall = RestAdapter.this.profiler != null ? RestAdapter.this.profiler.beforeCall() : null;
                            long jNanoTime = System.nanoTime();
                            Response responseExecute = RestAdapter.this.clientProvider.get().execute(requestE);
                            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
                            int status = responseExecute.getStatus();
                            if (RestAdapter.this.profiler != null) {
                                Profiler.RequestInformation requestInfo = RestAdapter.getRequestInfo(url, ux2Var, requestE);
                                i = status;
                                RestAdapter.this.profiler.afterCall(requestInfo, millis, status, objBeforeCall);
                            } else {
                                i = status;
                            }
                            if (RestAdapter.this.logLevel.log()) {
                                responseExecute = RestAdapter.this.logAndReplaceResponse(url2, responseExecute, millis);
                            }
                            Response responseA = responseExecute;
                            Type type = ux2Var.e;
                            if (i < 200 || i >= 300) {
                                throw RetrofitError.httpError(url2, e.a(responseA), RestAdapter.this.converter, type);
                            }
                            if (type.equals(Response.class)) {
                                if (!ux2Var.n) {
                                    responseA = e.a(responseA);
                                }
                                boolean z = ux2Var.c;
                                if (z) {
                                    if (!z) {
                                        Thread.currentThread().setName(RestAdapter.IDLE_THREAD_NAME);
                                    }
                                    return responseA;
                                }
                                tx2 tx2Var = new tx2(responseA, responseA);
                                if (!z) {
                                    Thread.currentThread().setName(RestAdapter.IDLE_THREAD_NAME);
                                }
                                return tx2Var;
                            }
                            TypedInput body = responseA.getBody();
                            if (body == null) {
                                boolean z2 = ux2Var.c;
                                if (z2) {
                                    if (!z2) {
                                        Thread.currentThread().setName(RestAdapter.IDLE_THREAD_NAME);
                                    }
                                    return null;
                                }
                                tx2 tx2Var2 = new tx2(responseA, null);
                                if (!z2) {
                                    Thread.currentThread().setName(RestAdapter.IDLE_THREAD_NAME);
                                }
                                return tx2Var2;
                            }
                            ju0 ju0Var = new ju0(body);
                            try {
                                Object objFromBody = RestAdapter.this.converter.fromBody(ju0Var, type);
                                RestAdapter.this.logResponseBody(body, objFromBody);
                                boolean z3 = ux2Var.c;
                                if (z3) {
                                    if (!z3) {
                                        Thread.currentThread().setName(RestAdapter.IDLE_THREAD_NAME);
                                    }
                                    return objFromBody;
                                }
                                tx2 tx2Var3 = new tx2(responseA, objFromBody);
                                if (!z3) {
                                    Thread.currentThread().setName(RestAdapter.IDLE_THREAD_NAME);
                                }
                                return tx2Var3;
                            } catch (ConversionException e) {
                                IOException iOException = ju0Var.b.b;
                                if (iOException != null) {
                                    throw iOException;
                                }
                                throw RetrofitError.conversionError(url2, e.b(responseA, null), RestAdapter.this.converter, type, e);
                            }
                        } catch (IOException e2) {
                            e = e2;
                            str = url2;
                            if (RestAdapter.this.logLevel.log()) {
                                RestAdapter.this.logException(e, str);
                            }
                            throw RetrofitError.networkError(str, e);
                        } catch (Throwable th) {
                            th = th;
                            str = url2;
                            if (RestAdapter.this.logLevel.log()) {
                                RestAdapter.this.logException(th, str);
                            }
                            throw RetrofitError.unexpectedError(str, th);
                        }
                    } catch (Throwable th2) {
                        if (!ux2Var.c) {
                            Thread.currentThread().setName(RestAdapter.IDLE_THREAD_NAME);
                        }
                        throw th2;
                    }
                } catch (RetrofitError e3) {
                    throw e3;
                }
            } catch (IOException e4) {
                e = e4;
            } catch (Throwable th3) {
                th = th3;
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            if (method.getDeclaringClass() == Object.class) {
                return method.invoke(this, objArr);
            }
            ux2 methodInfo = RestAdapter.getMethodInfo(this.a, method);
            if (methodInfo.c) {
                try {
                    return a(RestAdapter.this.requestInterceptor, methodInfo, objArr);
                } catch (RetrofitError e) {
                    Throwable thHandleError = RestAdapter.this.errorHandler.handleError(e);
                    if (thHandleError == null) {
                        throw new IllegalStateException("Error handler returned null for wrapped exception.", e);
                    }
                    throw thHandleError;
                }
            }
            RestAdapter restAdapter = RestAdapter.this;
            if (restAdapter.httpExecutor == null || restAdapter.callbackExecutor == null) {
                throw new IllegalStateException("Asynchronous invocation requires calling setExecutors.");
            }
            if (methodInfo.d) {
                if (restAdapter.rxSupport == null) {
                    if (!retrofit.a.b) {
                        throw new IllegalStateException("Observable method found but no RxJava on classpath.");
                    }
                    RestAdapter restAdapter2 = RestAdapter.this;
                    restAdapter2.rxSupport = new d(restAdapter2.httpExecutor, restAdapter2.errorHandler, restAdapter2.requestInterceptor);
                }
                return RestAdapter.this.rxSupport.a(new a(objArr));
            }
            c cVar = new c();
            RestAdapter.this.requestInterceptor.intercept(cVar);
            Callback callback = (Callback) objArr[objArr.length - 1];
            RestAdapter restAdapter3 = RestAdapter.this;
            restAdapter3.httpExecutor.execute(new C0178b(callback, restAdapter3.callbackExecutor, restAdapter3.errorHandler, cVar, methodInfo, objArr));
            return null;
        }
    }

    public static ux2 getMethodInfo(Map<Method, ux2> map, Method method) {
        ux2 ux2Var;
        synchronized (map) {
            ux2Var = map.get(method);
            if (ux2Var == null) {
                ux2Var = new ux2(method);
                map.put(method, ux2Var);
            }
        }
        return ux2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Profiler.RequestInformation getRequestInfo(String str, ux2 ux2Var, Request request) {
        long length;
        String strMimeType;
        TypedOutput body = request.getBody();
        if (body != null) {
            length = body.length();
            strMimeType = body.mimeType();
        } else {
            length = 0;
            strMimeType = null;
        }
        long j = length;
        return new Profiler.RequestInformation(ux2Var.g, str, ux2Var.i, j, strMimeType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Response logAndReplaceResponse(String str, Response response, long j) {
        this.log.log(String.format("<--- HTTP %s %s (%sms)", Integer.valueOf(response.getStatus()), str, Long.valueOf(j)));
        if (this.logLevel.ordinal() >= LogLevel.HEADERS.ordinal()) {
            Iterator<Header> it = response.getHeaders().iterator();
            while (it.hasNext()) {
                this.log.log(it.next().toString());
            }
            long length = 0;
            TypedInput body = response.getBody();
            if (body != null) {
                length = body.length();
                if (this.logLevel.ordinal() >= LogLevel.FULL.ordinal()) {
                    if (!response.getHeaders().isEmpty()) {
                        this.log.log("");
                    }
                    if (!(body instanceof TypedByteArray)) {
                        response = e.a(response);
                        body = response.getBody();
                    }
                    byte[] bytes = ((TypedByteArray) body).getBytes();
                    long length2 = bytes.length;
                    this.log.log(new String(bytes, MimeUtil.parseCharset(body.mimeType(), "UTF-8")));
                    length = length2;
                }
            }
            this.log.log(String.format("<--- END HTTP (%s-byte body)", Long.valueOf(length)));
        }
        return response;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logResponseBody(TypedInput typedInput, Object obj) {
        if (this.logLevel.ordinal() == LogLevel.HEADERS_AND_ARGS.ordinal()) {
            this.log.log("<--- BODY:");
            this.log.log(obj.toString());
        }
    }

    public <T> T create(Class<T> cls) {
        if (!cls.isInterface()) {
            throw new IllegalArgumentException("Only interface endpoint definitions are supported.");
        }
        if (cls.getInterfaces().length <= 0) {
            return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new b(getMethodInfoCache(cls)));
        }
        throw new IllegalArgumentException("Interface definitions must not extend other interfaces.");
    }

    public LogLevel getLogLevel() {
        return this.logLevel;
    }

    public Map<Method, ux2> getMethodInfoCache(Class<?> cls) {
        Map<Method, ux2> linkedHashMap;
        synchronized (this.serviceMethodInfoCache) {
            linkedHashMap = this.serviceMethodInfoCache.get(cls);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>();
                this.serviceMethodInfoCache.put(cls, linkedHashMap);
            }
        }
        return linkedHashMap;
    }

    public Request logAndReplaceRequest(String str, Request request, Object[] objArr) {
        String str2;
        this.log.log(String.format("---> %s %s %s", str, request.getMethod(), request.getUrl()));
        if (this.logLevel.ordinal() >= LogLevel.HEADERS.ordinal()) {
            Iterator<Header> it = request.getHeaders().iterator();
            while (it.hasNext()) {
                this.log.log(it.next().toString());
            }
            TypedOutput body = request.getBody();
            if (body != null) {
                String strMimeType = body.mimeType();
                if (strMimeType != null) {
                    this.log.log("Content-Type: " + strMimeType);
                }
                long length = body.length();
                str2 = length + "-byte";
                if (length != -1) {
                    this.log.log("Content-Length: " + length);
                }
                if (this.logLevel.ordinal() >= LogLevel.FULL.ordinal()) {
                    if (!request.getHeaders().isEmpty()) {
                        this.log.log("");
                    }
                    if (!(body instanceof TypedByteArray)) {
                        TypedOutput body2 = request.getBody();
                        if (body2 != null && !(body2 instanceof TypedByteArray)) {
                            String strMimeType2 = body2.mimeType();
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            body2.writeTo(byteArrayOutputStream);
                            request = new Request(request.getMethod(), request.getUrl(), request.getHeaders(), new TypedByteArray(strMimeType2, byteArrayOutputStream.toByteArray()));
                        }
                        body = request.getBody();
                    }
                    this.log.log(new String(((TypedByteArray) body).getBytes(), MimeUtil.parseCharset(body.mimeType(), "UTF-8")));
                } else if (this.logLevel.ordinal() >= LogLevel.HEADERS_AND_ARGS.ordinal()) {
                    if (!request.getHeaders().isEmpty()) {
                        this.log.log("---> REQUEST:");
                    }
                    for (int i = 0; i < objArr.length; i++) {
                        Log log = this.log;
                        StringBuilder sbE = wc0.e("#", i, ": ");
                        sbE.append(objArr[i]);
                        log.log(sbE.toString());
                    }
                }
            } else {
                str2 = "no";
            }
            this.log.log(String.format("---> END %s (%s body)", str, str2));
        }
        return request;
    }

    public void logException(Throwable th, String str) {
        Log log = this.log;
        Object[] objArr = new Object[1];
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        log.log(String.format("---- ERROR %s", objArr));
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        this.log.log(stringWriter.toString());
        this.log.log("---- END ERROR");
    }

    public void setLogLevel(LogLevel logLevel) {
        if (this.logLevel == null) {
            throw new NullPointerException("Log level may not be null.");
        }
        this.logLevel = logLevel;
    }

    public static class Builder {
        private Executor callbackExecutor;
        private Client.Provider clientProvider;
        private Converter converter;
        private Endpoint endpoint;
        private ErrorHandler errorHandler;
        private Executor httpExecutor;
        private Log log;
        private LogLevel logLevel = LogLevel.NONE;
        private Profiler profiler;
        private RequestInterceptor requestInterceptor;

        public class a implements Client.Provider {
            public final /* synthetic */ Client a;

            public a(Client client) {
                this.a = client;
            }

            @Override // retrofit.client.Client.Provider
            public final Client get() {
                return this.a;
            }
        }

        private void ensureSaneDefaults() {
            if (this.converter == null) {
                this.converter = retrofit.a.a.c();
            }
            if (this.clientProvider == null) {
                this.clientProvider = retrofit.a.a.b();
            }
            if (this.httpExecutor == null) {
                this.httpExecutor = retrofit.a.a.d();
            }
            if (this.callbackExecutor == null) {
                this.callbackExecutor = retrofit.a.a.a();
            }
            if (this.errorHandler == null) {
                this.errorHandler = ErrorHandler.DEFAULT;
            }
            if (this.log == null) {
                this.log = retrofit.a.a.e();
            }
            if (this.requestInterceptor == null) {
                this.requestInterceptor = RequestInterceptor.NONE;
            }
        }

        public RestAdapter build() {
            if (this.endpoint == null) {
                throw new IllegalArgumentException("Endpoint may not be null.");
            }
            ensureSaneDefaults();
            return new RestAdapter(this.endpoint, this.clientProvider, this.httpExecutor, this.callbackExecutor, this.requestInterceptor, this.converter, this.profiler, this.errorHandler, this.log, this.logLevel);
        }

        public Builder setClient(Client client) {
            if (client != null) {
                return setClient(new a(client));
            }
            throw new NullPointerException("Client may not be null.");
        }

        public Builder setConverter(Converter converter) {
            if (converter == null) {
                throw new NullPointerException("Converter may not be null.");
            }
            this.converter = converter;
            return this;
        }

        public Builder setEndpoint(String str) {
            if (str == null || str.trim().length() == 0) {
                throw new NullPointerException("Endpoint may not be blank.");
            }
            this.endpoint = Endpoints.newFixedEndpoint(str);
            return this;
        }

        public Builder setErrorHandler(ErrorHandler errorHandler) {
            if (errorHandler == null) {
                throw new NullPointerException("Error handler may not be null.");
            }
            this.errorHandler = errorHandler;
            return this;
        }

        public Builder setExecutors(Executor executor, Executor executor2) {
            if (executor == null) {
                throw new NullPointerException("HTTP executor may not be null.");
            }
            if (executor2 == null) {
                executor2 = new e.a();
            }
            this.httpExecutor = executor;
            this.callbackExecutor = executor2;
            return this;
        }

        public Builder setLog(Log log) {
            if (log == null) {
                throw new NullPointerException("Log may not be null.");
            }
            this.log = log;
            return this;
        }

        public Builder setLogLevel(LogLevel logLevel) {
            if (logLevel == null) {
                throw new NullPointerException("Log level may not be null.");
            }
            this.logLevel = logLevel;
            return this;
        }

        public Builder setProfiler(Profiler profiler) {
            if (profiler == null) {
                throw new NullPointerException("Profiler may not be null.");
            }
            this.profiler = profiler;
            return this;
        }

        public Builder setRequestInterceptor(RequestInterceptor requestInterceptor) {
            if (requestInterceptor == null) {
                throw new NullPointerException("Request interceptor may not be null.");
            }
            this.requestInterceptor = requestInterceptor;
            return this;
        }

        public Builder setClient(Client.Provider provider) {
            if (provider != null) {
                this.clientProvider = provider;
                return this;
            }
            throw new NullPointerException("Client provider may not be null.");
        }

        public Builder setEndpoint(Endpoint endpoint) {
            if (endpoint != null) {
                this.endpoint = endpoint;
                return this;
            }
            throw new NullPointerException("Endpoint may not be null.");
        }
    }

    private RestAdapter(Endpoint endpoint, Client.Provider provider, Executor executor, Executor executor2, RequestInterceptor requestInterceptor, Converter converter, Profiler profiler, ErrorHandler errorHandler, Log log, LogLevel logLevel) {
        this.serviceMethodInfoCache = new LinkedHashMap();
        this.server = endpoint;
        this.clientProvider = provider;
        this.httpExecutor = executor;
        this.callbackExecutor = executor2;
        this.requestInterceptor = requestInterceptor;
        this.converter = converter;
        this.profiler = profiler;
        this.errorHandler = errorHandler;
        this.log = log;
        this.logLevel = logLevel;
    }
}
