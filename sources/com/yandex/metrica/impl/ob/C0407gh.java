package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import retrofit.mime.MultipartTypedOutput;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0407gh {
    private String a;
    private C0289c0 b;
    private C0790w2 c;

    @NonNull
    private final String d = z();

    @NonNull
    private String e = B2.a();
    private String f;
    private String g;
    private C0501kc h;

    @NonNull
    private C0476jc i;

    @Nullable
    private String j;
    private String k;
    private Ti l;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gh$a */
    public static abstract class a<I, O> implements InterfaceC0382fh<I, O> {

        @Nullable
        public final String a;

        @Nullable
        public final String b;

        @Nullable
        public final String c;

        public a(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.a = str;
            this.b = str2;
            this.c = str3;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gh$b */
    public static abstract class b<T extends C0407gh, A extends a> implements d<T, c<A>> {

        @NonNull
        public final Context a;

        @NonNull
        public final String b;

        public b(@NonNull Context context, @NonNull String str) {
            this.a = context;
            this.b = str;
        }

        @NonNull
        public abstract T a();
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gh$c */
    public static class c<A> {

        @NonNull
        public final Ti a;

        @NonNull
        public final A b;

        public c(@NonNull Ti ti, A a) {
            this.a = ti;
            this.b = a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gh$d */
    public interface d<T extends C0407gh, D> {
        @NonNull
        T a(D d);
    }

    @NonNull
    private static String z() {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty("public")) {
            sb.append("public");
        }
        if (!TextUtils.isEmpty(MultipartTypedOutput.DEFAULT_TRANSFER_ENCODING)) {
            sb.append("_binary");
        }
        if (!TextUtils.isEmpty("")) {
            sb.append("_");
        }
        return sb.toString();
    }

    public void a(C0289c0 c0289c0) {
        this.b = c0289c0;
    }

    public String b() {
        String str = this.g;
        return str == null ? "" : str;
    }

    @NonNull
    public String c() {
        return this.e;
    }

    @NonNull
    public synchronized String d() {
        String strA;
        C0501kc c0501kc = this.h;
        strA = c0501kc == null ? null : c0501kc.a();
        if (strA == null) {
            strA = "";
        }
        return strA;
    }

    public void e(String str) {
        this.a = str;
    }

    public String f() {
        String str = this.f;
        return str == null ? "" : str;
    }

    @NonNull
    public synchronized String g() {
        String strI;
        strI = this.l.i();
        if (strI == null) {
            strI = "";
        }
        return strI;
    }

    @NonNull
    public synchronized String h() {
        String strJ;
        strJ = this.l.j();
        if (strJ == null) {
            strJ = "";
        }
        return strJ;
    }

    @NonNull
    public String i() {
        return this.b.e;
    }

    @NonNull
    public String j() {
        String str = this.j;
        return str == null ? "phone" : str;
    }

    @NonNull
    public String k() {
        return this.d;
    }

    @NonNull
    public String l() {
        String str = this.k;
        return str == null ? "" : str;
    }

    @NonNull
    public String m() {
        String str = this.b.a;
        return str == null ? "" : str;
    }

    @NonNull
    public String n() {
        return this.b.b;
    }

    public int o() {
        return this.b.d;
    }

    @NonNull
    public String p() {
        return this.b.c;
    }

    public String q() {
        return this.a;
    }

    @NonNull
    public Fi r() {
        return this.l.J();
    }

    public float s() {
        return this.c.d();
    }

    public int t() {
        return this.c.b();
    }

    public int u() {
        return this.c.c();
    }

    public int v() {
        return this.c.e();
    }

    public Ti w() {
        return this.l;
    }

    @NonNull
    public synchronized String x() {
        String strV;
        strV = this.l.V();
        if (strV == null) {
            strV = "";
        }
        return strV;
    }

    public synchronized boolean y() {
        return Ri.a(this.l);
    }

    public void a(@NonNull C0790w2 c0790w2) {
        this.c = c0790w2;
    }

    public void b(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f = str;
    }

    public void c(@Nullable String str) {
        this.j = str;
    }

    public final void d(String str) {
        this.k = str;
    }

    @NonNull
    public synchronized String e() {
        String str;
        C0501kc c0501kc = this.h;
        str = c0501kc == null ? null : c0501kc.b().a;
        if (str == null) {
            str = "";
        }
        return str;
    }

    public void a(Ti ti) {
        this.l = ti;
    }

    public void a(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.g = str;
    }

    public synchronized void a(@NonNull C0501kc c0501kc) {
        this.h = c0501kc;
    }

    @NonNull
    public C0476jc a() {
        return this.i;
    }

    public void a(@NonNull C0476jc c0476jc) {
        this.i = c0476jc;
    }
}
