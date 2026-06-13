package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.A;
import com.yandex.metrica.impl.ob.Ee;
import com.yandex.metrica.impl.ob.P3;
import com.yandex.metrica.impl.ob.Pa;
import com.yandex.metrica.impl.ob.Q1;
import com.yandex.metrica.impl.ob.Ti;
import com.yandex.metrica.impl.ob.Ui;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class G2 extends Q1 {

    @NonNull
    private final L9 a;

    @NonNull
    private final Context b;

    @NonNull
    private final I8 c;

    public class a extends SparseArray<Q1.a> {
        public a() {
            put(29, new j(G2.this.b));
            put(39, new k());
            put(47, new l(G2.this.a));
            put(60, new m(G2.this.a));
            put(62, new n());
            put(66, new o());
            put(67, new g(Pa.b.a(Ui.class).b(G2.this.b), new M9(Ta.a(G2.this.b).q(), G2.this.b.getPackageName())));
            put(68, new u());
            put(72, new f(Pa.b.b(C0528le.class).b(G2.this.b), Pa.b.a(Ui.class).b(G2.this.b)));
            put(82, new h(Pa.b.b(C0528le.class).b(G2.this.b), Pa.b.a(C0329de.class).b(G2.this.b)));
            put(87, new i(Pa.b.a(Ui.class).b(G2.this.b)));
            put(92, new c(Pa.b.a(Ui.class).b(G2.this.b)));
            put(93, new e(G2.this.b, Pa.b.a(Oe.class).b(G2.this.b), Pa.b.a(Ee.class).b(G2.this.b)));
            put(94, new p(G2.this.b, Pa.b.a(Ui.class).b(G2.this.b)));
            put(98, new t(G2.this.a));
            put(100, new b(new M9(Ta.a(G2.this.b).q(), G2.this.b.getPackageName())));
            put(101, new q(G2.this.a, Pa.b.a(Ui.class).b(G2.this.b)));
            put(102, new r(Pa.b.a(Ee.class).b(G2.this.b)));
            put(103, new d(Pa.b.a(C0715t2.class).b(G2.this.b), Pa.b.a(P3.class).b(G2.this.b), G2.this.a));
            put(104, new s(Ta.a(G2.this.b).o()));
        }
    }

    public static class b implements Q1.a {
        private final M9 a;

        public b(@NonNull M9 m9) {
            this.a = m9;
        }

        @Override // com.yandex.metrica.impl.ob.Q1.a
        public void a(Context context) {
            this.a.f();
        }
    }

    public static class c implements Q1.a {

        @NonNull
        private final T9 a;

        public c(@NonNull T9 t9) {
            this.a = t9;
        }

        @Override // com.yandex.metrica.impl.ob.Q1.a
        public void a(Context context) {
            Ui ui = (Ui) this.a.b();
            this.a.a(ui.a(ui.s).h(ui.q).a());
        }
    }

    public static class d implements Q1.a {

        @NonNull
        private final T9 a;

        @NonNull
        private final T9 b;

        @NonNull
        private final L9 c;

        public d(@NonNull T9 t9, @NonNull T9 t92, @NonNull L9 l9) {
            this.a = t9;
            this.b = t92;
            this.c = l9;
        }

        @Override // com.yandex.metrica.impl.ob.Q1.a
        public void a(Context context) {
            C0715t2 c0715t2 = (C0715t2) this.a.b();
            this.a.a();
            if (c0715t2.b) {
                if (!U2.b(c0715t2.a)) {
                    P3.a aVar = new P3.a(c0715t2.a, E0.SATELLITE);
                    this.b.a(new P3(aVar, Collections.singletonList(aVar)));
                }
                this.c.h();
            }
        }
    }

    public static class e implements Q1.a {

        @NonNull
        private final Ke a;

        @NonNull
        private final T9 b;

        @NonNull
        private final T9 c;

        public e(@NonNull Context context, @NonNull T9 t9, @NonNull T9 t92) {
            this(t9, t92, new Ke(context));
        }

        @Override // com.yandex.metrica.impl.ob.Q1.a
        public void a(Context context) {
            Oe oeInvoke;
            Oe oe = (Oe) this.b.b();
            ArrayList arrayList = new ArrayList();
            E0 e0 = oe.e;
            if (e0 != E0.UNDEFINED) {
                arrayList.add(new Ee.a(oe.a, oe.b, e0));
            }
            if (oe.e == E0.RETAIL && (oeInvoke = this.a.invoke()) != null) {
                arrayList.add(new Ee.a(oeInvoke.a, oeInvoke.b, oeInvoke.e));
            }
            this.c.a(new Ee(oe, arrayList));
            this.b.a();
        }

        @VisibleForTesting
        public e(@NonNull T9 t9, @NonNull T9 t92, @NonNull Ke ke) {
            this.b = t9;
            this.c = t92;
            this.a = ke;
        }
    }

    public static class f implements Q1.a {

        @NonNull
        private final T9 a;

        @NonNull
        private final T9 b;

        @NonNull
        private final L0 c;

        public f(@NonNull T9 t9, @NonNull T9 t92) {
            this(t9, t92, new L0());
        }

        @Override // com.yandex.metrica.impl.ob.Q1.a
        public void a(@NonNull Context context) {
            JSONObject jSONObject;
            String strOptString;
            D8 d8H = Ta.a(context).h();
            List<C0528le> listB = d8H.b();
            if (listB != null) {
                this.a.a(listB);
                d8H.a();
            }
            Ui ui = (Ui) this.b.b();
            Ui.b bVarA = ui.a(ui.s);
            String strOptString2 = null;
            try {
                jSONObject = new JSONObject(V0.a(this.c.b(context.getFilesDir(), "credentials.dat")));
            } catch (Throwable unused) {
                jSONObject = null;
            }
            if (jSONObject == null && U2.a(21)) {
                try {
                    jSONObject = new JSONObject(V0.a(this.c.b(context.getNoBackupFilesDir(), "credentials.dat")));
                } catch (Throwable unused2) {
                }
            }
            if (jSONObject != null) {
                strOptString2 = jSONObject.optString("device_id", null);
                strOptString = jSONObject.optString("device_id_hash", null);
            } else {
                strOptString = null;
            }
            if (!TextUtils.isEmpty(strOptString2)) {
                bVarA.c(strOptString2);
            }
            if (!TextUtils.isEmpty(strOptString)) {
                bVarA.e(strOptString);
            }
            bVarA.b(true);
            this.b.a(bVarA.a());
            context.getSharedPreferences("com.yandex.metrica.configuration", 0).edit().clear().apply();
        }

        @VisibleForTesting
        public f(@NonNull T9 t9, @NonNull T9 t92, @NonNull L0 l0) {
            this.a = t9;
            this.b = t92;
            this.c = l0;
        }
    }

    public static class g implements Q1.a {

        @NonNull
        private T9 a;

        @NonNull
        private M9 b;

        public g(@NonNull T9 t9, @NonNull M9 m9) {
            this.a = t9;
            this.b = m9;
        }

        @Override // com.yandex.metrica.impl.ob.Q1.a
        public void a(Context context) {
            this.a.a(this.b.g());
        }
    }

    public static class h implements Q1.a {

        @NonNull
        private final T9 a;

        @NonNull
        private final T9 b;

        public h(@NonNull T9 t9, @NonNull T9 t92) {
            this.a = t9;
            this.b = t92;
        }

        @Override // com.yandex.metrica.impl.ob.Q1.a
        public void a(Context context) {
            this.b.a(new C0329de(new ArrayList((Collection) this.a.b()), null, new ArrayList()));
        }
    }

    public static class i implements Q1.a {

        @NonNull
        private final T9 a;

        public i(@NonNull T9 t9) {
            this.a = t9;
        }

        @Override // com.yandex.metrica.impl.ob.Q1.a
        public void a(Context context) {
            T9 t9 = this.a;
            Ui ui = (Ui) t9.b();
            t9.a(ui.a(ui.s).b(true).a());
        }
    }

    public static class j implements Q1.a {
        private C0882ze a;
        private M9 b;

        public j(@NonNull Context context) {
            this.a = new C0882ze(context);
            this.b = new M9(Ta.a(context).p(), context.getPackageName());
        }

        @Override // com.yandex.metrica.impl.ob.Q1.a
        public void a(Context context) {
            String strB = this.a.b((String) null);
            if (TextUtils.isEmpty(strB)) {
                return;
            }
            this.b.i(strB).d();
            C0882ze.b(context);
        }
    }

    public static class k implements Q1.a {
        @Override // com.yandex.metrica.impl.ob.Q1.a
        public void a(Context context) {
            C0802we c0802we = new C0802we(context, context.getPackageName());
            SharedPreferences sharedPreferencesA = C0439i.a(context, "_boundentrypreferences");
            Be be = C0802we.H;
            String string = sharedPreferencesA.getString(be.b(), null);
            Be be2 = C0802we.I;
            long j = sharedPreferencesA.getLong(be2.b(), -1L);
            if (string == null || j == -1) {
                return;
            }
            c0802we.a(new A.a(string, j)).b();
            sharedPreferencesA.edit().remove(be.b()).remove(be2.b()).apply();
        }
    }

    public static class l implements Q1.a {

        @NonNull
        private final L9 a;

        public l(@NonNull L9 l9) {
            this.a = l9;
        }

        @Override // com.yandex.metrica.impl.ob.Q1.a
        public void a(Context context) {
            L9 l9 = this.a;
            Ae ae = new Ae(context, null);
            if (ae.f()) {
                l9.d(true);
                ae.g();
            }
            L9 l92 = this.a;
            C0852ye c0852ye = new C0852ye(context, context.getPackageName());
            long jA = c0852ye.a(0);
            if (jA != 0) {
                l92.l(jA);
            }
            c0852ye.f();
            new C0802we(context, new C0643q4(context.getPackageName(), null).b()).i().b();
            this.a.d();
            C0677re c0677re = new C0677re(context);
            c0677re.a();
            c0677re.b();
        }
    }

    public static class m implements Q1.a {

        @NonNull
        private final L9 a;

        public m(@NonNull L9 l9) {
            this.a = l9;
        }

        @Override // com.yandex.metrica.impl.ob.Q1.a
        public void a(Context context) {
            boolean z = new M9(Ta.a(context).q(), context.getPackageName()).g().w > 0;
            boolean z2 = this.a.b(-1) > 0;
            if (z || z2) {
                this.a.c(false).d();
            }
        }
    }

    public static class n implements Q1.a {
        @Override // com.yandex.metrica.impl.ob.Q1.a
        public void a(Context context) {
            M9 m9 = new M9(Ta.a(context).q(), context.getPackageName());
            String strH = m9.h(null);
            if (strH != null) {
                m9.b(Collections.singletonList(strH));
            }
            String strG = m9.g(null);
            if (strG != null) {
                m9.a(Collections.singletonList(strG));
            }
        }
    }

    public static class o implements Q1.a {

        @NonNull
        private final L0 a;

        public static class a implements FilenameFilter {
            public final Iterable<FilenameFilter> a;

            public a(Iterable<FilenameFilter> iterable) {
                this.a = iterable;
            }

            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                Iterator<FilenameFilter> it = this.a.iterator();
                while (it.hasNext()) {
                    if (it.next().accept(file, str)) {
                        return true;
                    }
                }
                return false;
            }
        }

        public static class b implements FilenameFilter {
            private final FilenameFilter a;

            public b(FilenameFilter filenameFilter) {
                this.a = filenameFilter;
            }

            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                if (!str.startsWith("db_metrica_")) {
                    return false;
                }
                try {
                    FilenameFilter filenameFilter = this.a;
                    if (str.endsWith("-journal")) {
                        str = str.replace("-journal", "");
                    }
                    return filenameFilter.accept(file, str);
                } catch (Throwable unused) {
                    return false;
                }
            }
        }

        public static class c implements FilenameFilter {
            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                return str.endsWith("null");
            }
        }

        public static class d implements FilenameFilter {
            private final String a;

            public d(@NonNull String str) {
                this.a = str;
            }

            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                return !str.contains(this.a);
            }
        }

        public o() {
            this(new L0());
        }

        @Override // com.yandex.metrica.impl.ob.Q1.a
        public void a(Context context) {
            for (File file : b(context) == null ? new File[0] : b(context).listFiles(new a(Arrays.asList(new b(new d(context.getPackageName())), new b(new c()))))) {
                try {
                    if (!file.delete()) {
                        ((Qh) Rh.a()).reportEvent("Can not delete file", new JSONObject().put("fileName", file.getName()).toString());
                    }
                } catch (Throwable th) {
                    ((Qh) Rh.a()).reportError("Can not delete file", th);
                }
            }
            new M9(Ta.a(context).q(), context.getPackageName()).f(new Be("LAST_STARTUP_CLIDS_SAVE_TIME", null).a()).d();
        }

        @Nullable
        @VisibleForTesting
        public File b(@NonNull Context context) {
            if (U2.a(21)) {
                return context.getNoBackupFilesDir();
            }
            File filesDir = context.getFilesDir();
            if (filesDir != null) {
                return this.a.b(filesDir.getParentFile(), "databases");
            }
            return null;
        }

        @VisibleForTesting
        public o(@NonNull L0 l0) {
            this.a = l0;
        }
    }

    public static class r implements Q1.a {

        @NonNull
        private final T9 a;

        public r(@NonNull T9 t9) {
            this.a = t9;
        }

        @Override // com.yandex.metrica.impl.ob.Q1.a
        public void a(Context context) {
            Ee ee = (Ee) this.a.b();
            ArrayList arrayList = new ArrayList();
            Ee.a aVar = null;
            for (Ee.a aVar2 : ee.b) {
                if (aVar2.c != E0.APP) {
                    arrayList.add(aVar2);
                } else if (aVar == null) {
                    arrayList.add(aVar2);
                    aVar = aVar2;
                }
            }
            this.a.a(new Ee(ee.a, arrayList));
        }
    }

    public static class s implements Q1.a {

        @NonNull
        private final InterfaceC0876z8 a;

        public s(@NonNull InterfaceC0876z8 interfaceC0876z8) {
            this.a = interfaceC0876z8;
        }

        @Override // com.yandex.metrica.impl.ob.Q1.a
        public void a(Context context) {
            this.a.b("notification_cache_state");
        }
    }

    public static class t implements Q1.a {
        private final L9 a;

        public t(@NonNull L9 l9) {
            this.a = l9;
        }

        @Override // com.yandex.metrica.impl.ob.Q1.a
        public void a(Context context) {
            this.a.f(new Be("REFERRER", null).a()).f(new Be("REFERRER_HOLDER_STATE", null).a()).d();
        }
    }

    public static class u implements Q1.a {
        @Override // com.yandex.metrica.impl.ob.Q1.a
        public void a(Context context) {
            T9 t9B = Pa.b.a(Ui.class).b(context);
            Ui ui = (Ui) t9B.b();
            t9B.a(ui.a(ui.s).a(ui.w > 0).b(true).a());
        }
    }

    @VisibleForTesting
    public G2(@NonNull Context context, @NonNull L9 l9, @NonNull I8 i8) {
        this.b = context;
        this.a = l9;
        this.c = i8;
    }

    public static class q implements Q1.a {

        @NonNull
        private final L9 a;

        @NonNull
        private final T9 b;

        @NonNull
        private final I8 c;

        @NonNull
        private final String d;

        @NonNull
        private final String e;

        @NonNull
        private final String f;

        @NonNull
        private final String g;

        @NonNull
        private final String h;

        public q(@NonNull L9 l9, @NonNull T9 t9) {
            this(l9, t9, P0.i().y().b());
        }

        @Override // com.yandex.metrica.impl.ob.Q1.a
        public void a(Context context) {
            Ui ui = (Ui) this.b.b();
            C0827xe c0827xe = new C0827xe(context);
            int iF = c0827xe.f();
            if (iF == -1) {
                iF = this.a.a(-1);
            }
            this.c.a(ui.b, ui.d, this.a.a(this.d, (String) null), this.a.c(this.e) ? Boolean.valueOf(this.a.a(this.e, false)) : null, this.a.c(this.f) ? Long.valueOf(this.a.a(this.f, -1L)) : null, this.a.c(this.g) ? Long.valueOf(this.a.a(this.g, -1L)) : null, this.a.c(this.h) ? Long.valueOf(this.a.a(this.h, -1L)) : null, iF == -1 ? null : Integer.valueOf(iF));
            this.a.j().f(this.d).f(this.e).f(this.f).f(this.g).f(this.h).d();
            c0827xe.h().b();
        }

        @VisibleForTesting
        public q(@NonNull L9 l9, @NonNull T9 t9, @NonNull I8 i8) {
            this.d = new Be("REFERRER_FROM_PLAY_SERVICES").a();
            this.e = new Be("REFERRER_CHECKED").a();
            this.f = new Be("L_ID").a();
            this.g = new Be("LBS_ID").a();
            this.h = new Be("L_REQ_NUM").a();
            this.a = l9;
            this.b = t9;
            this.c = i8;
        }
    }

    @Override // com.yandex.metrica.impl.ob.Q1
    public SparseArray<Q1.a> a() {
        return new a();
    }

    public static class p implements Q1.a {

        @NonNull
        private final T9 a;

        @NonNull
        private final Hj b;

        public p(@NonNull Context context, @NonNull T9 t9) {
            this(t9, Ij.a(context).b(context, new Mj(new Ti.b(context))));
        }

        @Override // com.yandex.metrica.impl.ob.Q1.a
        public void a(Context context) {
            String str = this.b.a().a;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Ui ui = (Ui) this.a.b();
            if (str.equals(ui.a)) {
                return;
            }
            this.a.a(ui.a(ui.s).l(str).a());
        }

        @VisibleForTesting
        public p(@NonNull T9 t9, @NonNull Hj hj) {
            this.a = t9;
            this.b = hj;
        }
    }

    @Override // com.yandex.metrica.impl.ob.Q1
    public int a(C0827xe c0827xe) {
        int iF = c0827xe.f();
        if (iF == -1) {
            iF = this.a.a(-1);
        }
        return iF == -1 ? this.c.c() : iF;
    }

    @Override // com.yandex.metrica.impl.ob.Q1
    public void a(C0827xe c0827xe, int i2) {
        this.c.a(i2);
    }
}
