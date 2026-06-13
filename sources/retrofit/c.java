package retrofit;

import java.util.ArrayList;
import java.util.List;
import retrofit.RequestInterceptor;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements RequestInterceptor.RequestFacade, RequestInterceptor {
    public final List<C0188c> a = new ArrayList();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class b {
        public static final a a;
        public static final C0186b b;
        public static final C0187c c;
        public static final d d;
        public static final e e;
        public static final /* synthetic */ b[] f;

        public enum a extends b {
            public a() {
                super("ADD_HEADER", 0, null);
            }

            @Override // retrofit.c.b
            public final void a(RequestInterceptor.RequestFacade requestFacade, String str, String str2) {
                requestFacade.addHeader(str, str2);
            }
        }

        /* JADX INFO: renamed from: retrofit.c$b$b, reason: collision with other inner class name */
        public enum C0186b extends b {
            public C0186b() {
                super("ADD_PATH_PARAM", 1, null);
            }

            @Override // retrofit.c.b
            public final void a(RequestInterceptor.RequestFacade requestFacade, String str, String str2) {
                requestFacade.addPathParam(str, str2);
            }
        }

        /* JADX INFO: renamed from: retrofit.c$b$c, reason: collision with other inner class name */
        public enum C0187c extends b {
            public C0187c() {
                super("ADD_ENCODED_PATH_PARAM", 2, null);
            }

            @Override // retrofit.c.b
            public final void a(RequestInterceptor.RequestFacade requestFacade, String str, String str2) {
                requestFacade.addEncodedPathParam(str, str2);
            }
        }

        public enum d extends b {
            public d() {
                super("ADD_QUERY_PARAM", 3, null);
            }

            @Override // retrofit.c.b
            public final void a(RequestInterceptor.RequestFacade requestFacade, String str, String str2) {
                requestFacade.addQueryParam(str, str2);
            }
        }

        public enum e extends b {
            public e() {
                super("ADD_ENCODED_QUERY_PARAM", 4, null);
            }

            @Override // retrofit.c.b
            public final void a(RequestInterceptor.RequestFacade requestFacade, String str, String str2) {
                requestFacade.addEncodedQueryParam(str, str2);
            }
        }

        static {
            a aVar = new a();
            a = aVar;
            C0186b c0186b = new C0186b();
            b = c0186b;
            C0187c c0187c = new C0187c();
            c = c0187c;
            d dVar = new d();
            d = dVar;
            e eVar = new e();
            e = eVar;
            f = new b[]{aVar, c0186b, c0187c, dVar, eVar};
        }

        public b(String str, int i, a aVar) {
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f.clone();
        }

        public abstract void a(RequestInterceptor.RequestFacade requestFacade, String str, String str2);
    }

    /* JADX INFO: renamed from: retrofit.c$c, reason: collision with other inner class name */
    public static final class C0188c {
        public final b a;
        public final String b;
        public final String c;

        public C0188c(b bVar, String str, String str2) {
            this.a = bVar;
            this.b = str;
            this.c = str2;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<retrofit.c$c>] */
    @Override // retrofit.RequestInterceptor.RequestFacade
    public final void addEncodedPathParam(String str, String str2) {
        this.a.add(new C0188c(b.c, str, str2));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<retrofit.c$c>] */
    @Override // retrofit.RequestInterceptor.RequestFacade
    public final void addEncodedQueryParam(String str, String str2) {
        this.a.add(new C0188c(b.e, str, str2));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<retrofit.c$c>] */
    @Override // retrofit.RequestInterceptor.RequestFacade
    public final void addHeader(String str, String str2) {
        this.a.add(new C0188c(b.a, str, str2));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<retrofit.c$c>] */
    @Override // retrofit.RequestInterceptor.RequestFacade
    public final void addPathParam(String str, String str2) {
        this.a.add(new C0188c(b.b, str, str2));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<retrofit.c$c>] */
    @Override // retrofit.RequestInterceptor.RequestFacade
    public final void addQueryParam(String str, String str2) {
        this.a.add(new C0188c(b.d, str, str2));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<retrofit.c$c>] */
    @Override // retrofit.RequestInterceptor
    public final void intercept(RequestInterceptor.RequestFacade requestFacade) {
        for (C0188c c0188c : this.a) {
            c0188c.a.a(requestFacade, c0188c.b, c0188c.c);
        }
    }
}
