package com.webengage.sdk.android.actions.rules;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private String a;
    private String b;
    private String c;
    private String d;
    private com.webengage.sdk.android.actions.rules.k.d e;

    public static class b {
        private String a;
        private String b;
        private String c;
        private String d;
        private com.webengage.sdk.android.actions.rules.k.d e;

        public b a(com.webengage.sdk.android.actions.rules.k.d dVar) {
            this.e = dVar;
            return this;
        }

        public b a(String str) {
            this.c = str;
            return this;
        }

        public d a() {
            return new d(this);
        }

        public b b(String str) {
            this.d = str;
            return this;
        }

        public b c(String str) {
            this.b = str;
            return this;
        }

        public b d(String str) {
            this.a = str;
            return this;
        }
    }

    private d(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
    }

    public String a() {
        return this.c;
    }

    public String b() {
        return this.d;
    }

    public com.webengage.sdk.android.actions.rules.k.d c() {
        return this.e;
    }

    public String d() {
        return this.b;
    }

    public String e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        return ((d) obj).e().equals(e());
    }

    public int hashCode() {
        return e().hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String property = System.getProperty("line.separator");
        sb.append(d.class.getName() + " Object { " + property);
        sb.append(" Id : " + e() + property);
        sb.append(" Function : " + d().toString() + property);
        sb.append(" Attribute : " + a() + property);
        sb.append(" Attribute Category : " + b() + property);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(" Rule : ");
        sb2.append(c().toString());
        sb.append(sb2.toString());
        sb.append("}");
        return sb.toString();
    }
}
