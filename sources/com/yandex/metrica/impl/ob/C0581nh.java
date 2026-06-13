package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0407gh;
import com.yandex.metrica.impl.ob.C0481jh;
import com.yandex.metrica.impl.ob.P3;
import defpackage.p12;
import defpackage.s31;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0581nh extends C0481jh {

    @Nullable
    private List<String> o;

    @Nullable
    private List<String> p;

    @Nullable
    private String q;

    @Nullable
    private String r;

    @Nullable
    private Map<String, String> s;

    @NonNull
    private P3.a t;

    @Nullable
    private List<String> u;
    private boolean v;
    private boolean w;
    private String x;
    private long y;

    @NonNull
    private final Xg z;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nh$b */
    public static class b extends C0407gh.a<b, b> {

        @Nullable
        public final String d;

        @Nullable
        public final String e;

        @Nullable
        public final Map<String, String> f;
        public final boolean g;

        @Nullable
        public final List<String> h;

        public b(@NonNull T3 t3) {
            this(t3.b().a.getAsString("CFG_DEVICE_SIZE_TYPE"), t3.b().a.getAsString("CFG_APP_VERSION"), t3.b().a.getAsString("CFG_APP_VERSION_CODE"), t3.a().d(), t3.a().e(), t3.a().a(), t3.a().j(), t3.a().b());
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0382fh
        public /* bridge */ /* synthetic */ boolean b(@NonNull Object obj) {
            return false;
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0382fh
        @NonNull
        public b a(@NonNull b bVar) {
            String str = this.a;
            String str2 = bVar.a;
            if (str != null) {
                str2 = str;
            }
            String str3 = this.b;
            String str4 = bVar.b;
            if (str3 != null) {
                str4 = str3;
            }
            String str5 = this.c;
            String str6 = bVar.c;
            if (str5 != null) {
                str6 = str5;
            }
            String str7 = this.d;
            String str8 = bVar.d;
            if (str7 != null) {
                str8 = str7;
            }
            String str9 = this.e;
            String str10 = bVar.e;
            if (str9 != null) {
                str10 = str9;
            }
            Map<String, String> map = this.f;
            Map<String, String> map2 = bVar.f;
            if (map != null) {
                map2 = map;
            }
            return new b(str2, str4, str6, str8, str10, map2, this.g || bVar.g, bVar.g ? bVar.h : this.h);
        }

        public b(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Map<String, String> map, boolean z, @Nullable List<String> list) {
            super(str, str2, str3);
            this.d = str4;
            this.e = str5;
            this.f = map;
            this.g = z;
            this.h = list;
        }

        public b() {
            this(null, null, null, null, null, null, false, null);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nh$c */
    public static class c extends C0481jh.a<C0581nh, b> {

        @NonNull
        private final Q d;

        public c(@NonNull Context context, @NonNull String str) {
            this(context, str, new Zn(), P0.i().e());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yandex.metrica.impl.ob.C0407gh.d
        public C0407gh a(@NonNull Object obj) {
            C0407gh.c cVar = (C0407gh.c) obj;
            C0581nh c0581nhA = a(cVar);
            Ti ti = cVar.a;
            c0581nhA.c(ti.t());
            c0581nhA.b(ti.s());
            String str = ((b) cVar.b).d;
            if (str != null) {
                C0581nh.a(c0581nhA, str);
                C0581nh.b(c0581nhA, ((b) cVar.b).e);
            }
            Map<String, String> map = ((b) cVar.b).f;
            c0581nhA.a(map);
            c0581nhA.a(this.d.a(new P3.a(map, E0.APP)));
            c0581nhA.a(((b) cVar.b).g);
            c0581nhA.a(((b) cVar.b).h);
            c0581nhA.b(cVar.a.r());
            c0581nhA.h(cVar.a.g());
            c0581nhA.b(cVar.a.p());
            return c0581nhA;
        }

        public c(@NonNull Context context, @NonNull String str, @NonNull Zn zn, @NonNull Q q) {
            super(context, str, zn);
            this.d = q;
        }

        @Override // com.yandex.metrica.impl.ob.C0407gh.b
        @NonNull
        public C0407gh a() {
            return new C0581nh();
        }
    }

    @NonNull
    public P3.a C() {
        return this.t;
    }

    @Nullable
    public Map<String, String> D() {
        return this.s;
    }

    public String E() {
        return this.x;
    }

    @Nullable
    public String F() {
        return this.q;
    }

    @Nullable
    public String G() {
        return this.r;
    }

    @Nullable
    public List<String> H() {
        return this.u;
    }

    @NonNull
    public Xg I() {
        return this.z;
    }

    public List<String> J() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (!U2.b(this.o)) {
            linkedHashSet.addAll(this.o);
        }
        if (!U2.b(this.p)) {
            linkedHashSet.addAll(this.p);
        }
        linkedHashSet.add("https://startup.mobile.yandex.net/");
        if (!TextUtils.isEmpty("")) {
            linkedHashSet.add("");
        }
        if (!TextUtils.isEmpty("")) {
            linkedHashSet.add("");
        }
        if (!TextUtils.isEmpty("")) {
            linkedHashSet.add("");
        }
        return new ArrayList(linkedHashSet);
    }

    public List<String> K() {
        return this.p;
    }

    @Nullable
    public boolean L() {
        return this.v;
    }

    public boolean M() {
        return this.w;
    }

    public long a(long j) {
        if (this.y == 0) {
            this.y = j;
        }
        return this.y;
    }

    public void b(boolean z) {
        this.w = z;
    }

    public void c(@Nullable List<String> list) {
        this.o = list;
    }

    public void h(String str) {
        this.x = str;
    }

    @Override // com.yandex.metrica.impl.ob.C0481jh
    public String toString() {
        StringBuilder sbA = p12.a("StartupRequestConfig{mStartupHostsFromStartup=");
        sbA.append(this.o);
        sbA.append(", mStartupHostsFromClient=");
        sbA.append(this.p);
        sbA.append(", mDistributionReferrer='");
        s31.b(sbA, this.q, '\'', ", mInstallReferrerSource='");
        s31.b(sbA, this.r, '\'', ", mClidsFromClient=");
        sbA.append(this.s);
        sbA.append(", mNewCustomHosts=");
        sbA.append(this.u);
        sbA.append(", mHasNewCustomHosts=");
        sbA.append(this.v);
        sbA.append(", mSuccessfulStartup=");
        sbA.append(this.w);
        sbA.append(", mCountryInit='");
        s31.b(sbA, this.x, '\'', ", mFirstStartupTime=");
        sbA.append(this.y);
        sbA.append(", mReferrerHolder=");
        sbA.append(this.z);
        sbA.append("} ");
        sbA.append(super.toString());
        return sbA.toString();
    }

    private C0581nh() {
        this(P0.i().o());
    }

    public void b(long j) {
        if (this.y == 0) {
            this.y = j;
        }
    }

    @VisibleForTesting
    public C0581nh(@NonNull Xg xg) {
        this.t = new P3.a(null, E0.APP);
        this.y = 0L;
        this.z = xg;
    }

    public void a(@Nullable Map<String, String> map) {
        this.s = map;
    }

    public void b(@Nullable List<String> list) {
        this.p = list;
    }

    public static void b(C0581nh c0581nh, String str) {
        c0581nh.r = str;
    }

    public void a(@NonNull P3.a aVar) {
        this.t = aVar;
    }

    public static void a(C0581nh c0581nh, String str) {
        c0581nh.q = str;
    }

    public void a(@Nullable List<String> list) {
        this.u = list;
    }

    public void a(boolean z) {
        this.v = z;
    }
}
