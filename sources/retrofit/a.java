package retrofit;

import android.os.Process;
import defpackage.y71;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import retrofit.RestAdapter;
import retrofit.android.AndroidLog;
import retrofit.android.MainThreadExecutor;
import retrofit.appengine.UrlFetchClient;
import retrofit.client.Client;
import retrofit.client.OkClient;
import retrofit.client.UrlConnectionClient;
import retrofit.converter.Converter;
import retrofit.converter.GsonConverter;
import retrofit.e;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final a a;
    public static final boolean b;

    /* JADX INFO: renamed from: retrofit.a$a, reason: collision with other inner class name */
    public static class C0179a extends a {

        /* JADX INFO: renamed from: retrofit.a$a$a, reason: collision with other inner class name */
        public class C0180a implements Client.Provider {
            public final /* synthetic */ Client a;

            public C0180a(Client client) {
                this.a = client;
            }

            @Override // retrofit.client.Client.Provider
            public final Client get() {
                return this.a;
            }
        }

        /* JADX INFO: renamed from: retrofit.a$a$b */
        public class b implements ThreadFactory {

            /* JADX INFO: renamed from: retrofit.a$a$b$a, reason: collision with other inner class name */
            public class RunnableC0181a implements Runnable {
                public final /* synthetic */ Runnable a;

                public RunnableC0181a(Runnable runnable) {
                    this.a = runnable;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Process.setThreadPriority(10);
                    this.a.run();
                }
            }

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(new RunnableC0181a(runnable), RestAdapter.IDLE_THREAD_NAME);
            }
        }

        @Override // retrofit.a
        public final Executor a() {
            return new MainThreadExecutor();
        }

        @Override // retrofit.a
        public final Client.Provider b() {
            boolean z;
            try {
                Class.forName("com.squareup.okhttp.OkHttpClient");
                z = true;
            } catch (ClassNotFoundException unused) {
                z = false;
            }
            return new C0180a(z ? new OkClient() : new UrlConnectionClient());
        }

        @Override // retrofit.a
        public final Converter c() {
            return new GsonConverter(new y71());
        }

        @Override // retrofit.a
        public final Executor d() {
            return Executors.newCachedThreadPool(new b());
        }

        @Override // retrofit.a
        public final RestAdapter.Log e() {
            return new AndroidLog("Retrofit");
        }
    }

    public static class b extends c {

        /* JADX INFO: renamed from: retrofit.a$b$a, reason: collision with other inner class name */
        public class C0182a implements Client.Provider {
            public final /* synthetic */ UrlFetchClient a;

            public C0182a(UrlFetchClient urlFetchClient) {
                this.a = urlFetchClient;
            }

            @Override // retrofit.client.Client.Provider
            public final Client get() {
                return this.a;
            }
        }

        @Override // retrofit.a.c, retrofit.a
        public final Client.Provider b() {
            return new C0182a(new UrlFetchClient());
        }
    }

    public static class c extends a {

        /* JADX INFO: renamed from: retrofit.a$c$a, reason: collision with other inner class name */
        public class C0183a implements Client.Provider {
            public final /* synthetic */ Client a;

            public C0183a(Client client) {
                this.a = client;
            }

            @Override // retrofit.client.Client.Provider
            public final Client get() {
                return this.a;
            }
        }

        public class b implements ThreadFactory {

            /* JADX INFO: renamed from: retrofit.a$c$b$a, reason: collision with other inner class name */
            public class RunnableC0184a implements Runnable {
                public final /* synthetic */ Runnable a;

                public RunnableC0184a(Runnable runnable) {
                    this.a = runnable;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Thread.currentThread().setPriority(1);
                    this.a.run();
                }
            }

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(new RunnableC0184a(runnable), RestAdapter.IDLE_THREAD_NAME);
            }
        }

        /* JADX INFO: renamed from: retrofit.a$c$c, reason: collision with other inner class name */
        public class C0185c implements RestAdapter.Log {
            @Override // retrofit.RestAdapter.Log
            public final void log(String str) {
                System.out.println(str);
            }
        }

        @Override // retrofit.a
        public final Executor a() {
            return new e.a();
        }

        @Override // retrofit.a
        public Client.Provider b() {
            boolean z;
            try {
                Class.forName("com.squareup.okhttp.OkHttpClient");
                z = true;
            } catch (ClassNotFoundException unused) {
                z = false;
            }
            return new C0183a(z ? new OkClient() : new UrlConnectionClient());
        }

        @Override // retrofit.a
        public final Converter c() {
            return new GsonConverter(new y71());
        }

        @Override // retrofit.a
        public final Executor d() {
            return Executors.newCachedThreadPool(new b());
        }

        @Override // retrofit.a
        public final RestAdapter.Log e() {
            return new C0185c();
        }
    }

    static {
        a bVar;
        boolean z;
        try {
            Class.forName("android.os.Build");
            bVar = new C0179a();
        } catch (ClassNotFoundException unused) {
            bVar = System.getProperty("com.google.appengine.runtime.version") != null ? new b() : new c();
        }
        a = bVar;
        try {
            Class.forName("rx.Observable");
            z = true;
        } catch (ClassNotFoundException unused2) {
            z = false;
        }
        b = z;
    }

    public abstract Executor a();

    public abstract Client.Provider b();

    public abstract Converter c();

    public abstract Executor d();

    public abstract RestAdapter.Log e();
}
