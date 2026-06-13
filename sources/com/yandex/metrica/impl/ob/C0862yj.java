package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.C0781vi;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0862yj {

    @Nullable
    private Ci A;

    @Nullable
    private C0362em B;

    @Nullable
    private Nl C;

    @Nullable
    private Nl D;

    @Nullable
    private Nl E;

    @Nullable
    private C0613p F;
    private boolean G;

    @NonNull
    private Yi H;

    @NonNull
    private C0706si I;

    @Nullable
    private C0248ab J;

    @Nullable
    private List<String> K;

    @Nullable
    private C0681ri L;

    @Nullable
    private G0 M;

    @Nullable
    private C0831xi N;

    @Nullable
    private Wi O;
    private a a;
    private List<String> c;
    private List<String> e;
    private List<String> g;
    private String h;

    @Nullable
    private String i;
    private String j;
    private String k;
    private String l;

    @Nullable
    private List<Zc> o;

    @Nullable
    private Hd p;
    private Long q;
    private List<Ei> r;
    private String s;
    private List<String> t;

    @Nullable
    private List<String> u;

    @Nullable
    private Map<String, List<String>> v;
    private Xi w;

    @Nullable
    private Gi x;

    @NonNull
    private Fi y;

    @NonNull
    private C0781vi b = new C0781vi.a().a();
    private String d = "";
    private String f = "";
    private Hi m = null;

    @Nullable
    private Di n = null;
    private List<C0528le> z = new ArrayList();

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yj$a */
    public enum a {
        BAD,
        OK
    }

    @Nullable
    public Fi A() {
        return this.y;
    }

    @NonNull
    public Gi B() {
        return this.x;
    }

    @Nullable
    public String C() {
        return this.h;
    }

    public Hi D() {
        return this.m;
    }

    @Nullable
    public Wi E() {
        return this.O;
    }

    public List<String> F() {
        return this.c;
    }

    public Xi G() {
        return this.w;
    }

    @NonNull
    public Yi H() {
        return this.H;
    }

    @Nullable
    public Nl I() {
        return this.E;
    }

    @Nullable
    public Nl J() {
        return this.C;
    }

    @Nullable
    public C0362em K() {
        return this.B;
    }

    @Nullable
    public Nl L() {
        return this.D;
    }

    public Long M() {
        return this.q;
    }

    public Hd N() {
        return this.p;
    }

    public boolean O() {
        return this.G;
    }

    public void a(@NonNull C0781vi c0781vi) {
        this.b = c0781vi;
    }

    public void b(String str) {
        this.s = str;
    }

    public void c(List<String> list) {
        this.g = list;
    }

    @Nullable
    public String d() {
        return this.i;
    }

    @NonNull
    public C0781vi e() {
        return this.b;
    }

    public void f(String str) {
        this.d = str;
    }

    public void g(String str) {
        this.f = str;
    }

    public void h(List<String> list) {
        this.c = list;
    }

    public String i() {
        return this.j;
    }

    public List<String> j() {
        return this.t;
    }

    @Nullable
    public C0248ab k() {
        return this.J;
    }

    @Nullable
    public G0 l() {
        return this.M;
    }

    @Nullable
    public C0831xi m() {
        return this.N;
    }

    public String n() {
        return this.l;
    }

    public String o() {
        return this.d;
    }

    @Nullable
    public Ci p() {
        return this.A;
    }

    @Nullable
    public List<Zc> q() {
        return this.o;
    }

    public List<String> r() {
        return this.g;
    }

    @Nullable
    public List<String> s() {
        return this.K;
    }

    @Nullable
    public List<String> t() {
        return this.u;
    }

    public List<C0528le> u() {
        return this.z;
    }

    @Nullable
    public Di v() {
        return this.n;
    }

    public String w() {
        return this.f;
    }

    public List<String> x() {
        return this.e;
    }

    public List<Ei> y() {
        return this.r;
    }

    public a z() {
        return this.a;
    }

    public void a(@NonNull String str, boolean z) {
        this.z.add(new C0528le(str, z));
    }

    public void b(@NonNull List<Zc> list) {
        this.o = list;
    }

    public void c(String str) {
        this.k = str;
    }

    public void d(String str) {
        this.j = str;
    }

    public void e(String str) {
        this.l = str;
    }

    public void f(List<String> list) {
        this.e = list;
    }

    public void g(List<Ei> list) {
        this.r = list;
    }

    public void h(@Nullable String str) {
        this.h = str;
    }

    public void a(@Nullable String str) {
        this.i = str;
    }

    public void b(@NonNull Nl nl) {
        this.C = nl;
    }

    public void c(@NonNull Nl nl) {
        this.D = nl;
    }

    public void d(@Nullable List<String> list) {
        this.K = list;
    }

    public void e(@NonNull List<String> list) {
        this.u = list;
    }

    public String f() {
        return this.s;
    }

    @Nullable
    public Map<String, List<String>> g() {
        return this.v;
    }

    public String h() {
        return this.k;
    }

    public void a(a aVar) {
        this.a = aVar;
    }

    @Nullable
    public C0613p b() {
        return this.F;
    }

    @NonNull
    public C0706si c() {
        return this.I;
    }

    public void a(Hi hi) {
        this.m = hi;
    }

    public void a(@NonNull Di di) {
        this.n = di;
    }

    public void a(Long l) {
        this.q = l;
    }

    public void a(List<String> list) {
        this.t = list;
    }

    public void a(@NonNull Map<String, List<String>> map) {
        this.v = map;
    }

    public void a(Xi xi) {
        this.w = xi;
    }

    public void a(@NonNull Gi gi) {
        this.x = gi;
    }

    public void a(@NonNull Hd hd) {
        this.p = hd;
    }

    public void a(@Nullable Ci ci) {
        this.A = ci;
    }

    public void a(@NonNull Fi fi2) {
        this.y = fi2;
    }

    public void a(@NonNull C0362em c0362em) {
        this.B = c0362em;
    }

    public void a(@NonNull Nl nl) {
        this.E = nl;
    }

    public void a(@NonNull C0613p c0613p) {
        this.F = c0613p;
    }

    public void a(boolean z) {
        this.G = z;
    }

    public void a(Yi yi) {
        this.H = yi;
    }

    public void a(@NonNull C0706si c0706si) {
        this.I = c0706si;
    }

    public void a(@NonNull C0248ab c0248ab) {
        this.J = c0248ab;
    }

    @Nullable
    public C0681ri a() {
        return this.L;
    }

    public void a(@NonNull C0681ri c0681ri) {
        this.L = c0681ri;
    }

    public void a(@NonNull G0 g0) {
        this.M = g0;
    }

    public void a(@NonNull C0831xi c0831xi) {
        this.N = c0831xi;
    }

    public void a(@NonNull Wi wi) {
        this.O = wi;
    }
}
