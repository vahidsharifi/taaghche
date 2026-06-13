package com.webengage.sdk.android.utils.m;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    private int a;
    private Exception b;
    private Map<String, List<String>> c;
    private boolean d;
    private InputStream e;
    private InputStream f;
    private int g;
    private String h;
    private int i;
    private String j;
    private long k;

    public static class b {
        private int a = -1;
        private Exception b = null;
        private Map<String, List<String>> c = null;
        private boolean d = true;
        private InputStream e = null;
        private InputStream f = null;
        private int g = -1;
        private String h = "";
        private int i = 0;
        private String j = null;
        private long k = 0;

        public b a(int i) {
            this.i = i | this.i;
            return this;
        }

        public b a(long j) {
            this.k = j;
            return this;
        }

        public b a(InputStream inputStream) {
            this.f = inputStream;
            return this;
        }

        public b a(Exception exc) {
            this.b = exc;
            return this;
        }

        public b a(String str) {
            this.j = str;
            return this;
        }

        public b a(Map<String, List<String>> map) {
            this.c = map;
            return this;
        }

        public b a(boolean z) {
            this.d = z;
            return this;
        }

        public g a() {
            return new g(this);
        }

        public b b(int i) {
            this.a = i;
            return this;
        }

        public b b(InputStream inputStream) {
            this.e = inputStream;
            return this;
        }

        public b b(String str) {
            this.h = str;
            return this;
        }

        public b c(int i) {
            this.g = i;
            return this;
        }
    }

    private g(b bVar) {
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.g = bVar.g;
        this.h = bVar.h;
        this.i = bVar.i;
        this.j = bVar.j;
        this.k = bVar.k;
        this.a = bVar.a;
    }

    public void a() {
        InputStream inputStream = this.f;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception unused) {
            }
        }
    }

    public void b() {
        InputStream inputStream = this.e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception unused) {
            }
        }
    }

    public String c() {
        return this.j;
    }

    public b d() {
        return new b().b(this.a).a(this.b).a(this.c).a(this.d).c(this.g).b(this.e).a(this.f).b(this.h).a(this.i).a(this.j).a(this.k);
    }

    public InputStream e() {
        return this.f;
    }

    public Exception f() {
        return this.b;
    }

    public int g() {
        return this.i;
    }

    public InputStream h() {
        return this.e;
    }

    public int i() {
        return this.g;
    }

    public Map<String, List<String>> j() {
        return this.c;
    }

    public String k() {
        return this.h;
    }

    public long l() {
        return this.k;
    }

    public String m() {
        return this.j;
    }

    public boolean n() {
        return this.b == null && this.e != null && this.f == null;
    }

    public boolean o() {
        return this.d;
    }
}
