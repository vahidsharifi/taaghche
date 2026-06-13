package retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class Endpoints {
    private static final String DEFAULT_NAME = "default";

    public static class a implements Endpoint {
        public final String a;
        public final String b;

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // retrofit.Endpoint
        public final String getName() {
            return this.b;
        }

        @Override // retrofit.Endpoint
        public final String getUrl() {
            return this.a;
        }
    }

    private Endpoints() {
    }

    public static Endpoint newFixedEndpoint(String str) {
        return new a(str, DEFAULT_NAME);
    }

    public static Endpoint newFixedEndpoint(String str, String str2) {
        return new a(str, str2);
    }
}
