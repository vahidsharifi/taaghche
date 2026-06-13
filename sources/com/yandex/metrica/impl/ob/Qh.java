package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.Revenue;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import com.yandex.metrica.plugins.IPluginReporter;
import com.yandex.metrica.plugins.PluginErrorDetails;
import com.yandex.metrica.profile.UserProfile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Qh implements W0, IPluginReporter {

    @NonNull
    private final List<Mh> a = new ArrayList();

    @Nullable
    private volatile W0 b;

    public class a implements Mh {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public a(Qh qh, String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // com.yandex.metrica.impl.ob.Mh
        public void a(@NonNull W0 w0) {
            w0.d(this.a, this.b);
        }
    }

    public class b implements Mh {
        public b(Qh qh) {
        }

        @Override // com.yandex.metrica.impl.ob.Mh
        public void a(@NonNull W0 w0) {
            w0.sendEventsBuffer();
        }
    }

    public class c implements Mh {
        public final /* synthetic */ C0621p7 a;

        public c(Qh qh, C0621p7 c0621p7) {
            this.a = c0621p7;
        }

        @Override // com.yandex.metrica.impl.ob.Mh
        public void a(@NonNull W0 w0) {
            w0.a(this.a);
        }
    }

    public class d implements Mh {
        public final /* synthetic */ String a;

        public d(Qh qh, String str) {
            this.a = str;
        }

        @Override // com.yandex.metrica.impl.ob.Mh
        public void a(@NonNull W0 w0) {
            w0.reportEvent(this.a);
        }
    }

    public class e implements Mh {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public e(Qh qh, String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // com.yandex.metrica.impl.ob.Mh
        public void a(@NonNull W0 w0) {
            w0.reportEvent(this.a, this.b);
        }
    }

    public class f implements Mh {
        public final /* synthetic */ String a;
        public final /* synthetic */ Map b;

        public f(Qh qh, String str, Map map) {
            this.a = str;
            this.b = map;
        }

        @Override // com.yandex.metrica.impl.ob.Mh
        public void a(@NonNull W0 w0) {
            w0.reportEvent(this.a, this.b);
        }
    }

    public class g implements Mh {
        public final /* synthetic */ String a;
        public final /* synthetic */ Throwable b;

        public g(Qh qh, String str, Throwable th) {
            this.a = str;
            this.b = th;
        }

        @Override // com.yandex.metrica.impl.ob.Mh
        public void a(@NonNull W0 w0) {
            w0.reportError(this.a, this.b);
        }
    }

    public class h implements Mh {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ Throwable c;

        public h(Qh qh, String str, String str2, Throwable th) {
            this.a = str;
            this.b = str2;
            this.c = th;
        }

        @Override // com.yandex.metrica.impl.ob.Mh
        public void a(@NonNull W0 w0) {
            w0.reportError(this.a, this.b, this.c);
        }
    }

    public class i implements Mh {
        public final /* synthetic */ Throwable a;

        public i(Qh qh, Throwable th) {
            this.a = th;
        }

        @Override // com.yandex.metrica.impl.ob.Mh
        public void a(@NonNull W0 w0) {
            w0.reportUnhandledException(this.a);
        }
    }

    public class j implements Mh {
        public j(Qh qh) {
        }

        @Override // com.yandex.metrica.impl.ob.Mh
        public void a(@NonNull W0 w0) {
            w0.resumeSession();
        }
    }

    public class k implements Mh {
        public k(Qh qh) {
        }

        @Override // com.yandex.metrica.impl.ob.Mh
        public void a(@NonNull W0 w0) {
            w0.pauseSession();
        }
    }

    public class l implements Mh {
        public final /* synthetic */ String a;

        public l(Qh qh, String str) {
            this.a = str;
        }

        @Override // com.yandex.metrica.impl.ob.Mh
        public void a(@NonNull W0 w0) {
            w0.setUserProfileID(this.a);
        }
    }

    public class m implements Mh {
        public final /* synthetic */ UserProfile a;

        public m(Qh qh, UserProfile userProfile) {
            this.a = userProfile;
        }

        @Override // com.yandex.metrica.impl.ob.Mh
        public void a(@NonNull W0 w0) {
            w0.reportUserProfile(this.a);
        }
    }

    public class n implements Mh {
        public final /* synthetic */ C0347e7 a;

        public n(Qh qh, C0347e7 c0347e7) {
            this.a = c0347e7;
        }

        @Override // com.yandex.metrica.impl.ob.Mh
        public void a(@NonNull W0 w0) {
            w0.a(this.a);
        }
    }

    public class o implements Mh {
        public final /* synthetic */ Revenue a;

        public o(Qh qh, Revenue revenue) {
            this.a = revenue;
        }

        @Override // com.yandex.metrica.impl.ob.Mh
        public void a(@NonNull W0 w0) {
            w0.reportRevenue(this.a);
        }
    }

    public class p implements Mh {
        public final /* synthetic */ ECommerceEvent a;

        public p(Qh qh, ECommerceEvent eCommerceEvent) {
            this.a = eCommerceEvent;
        }

        @Override // com.yandex.metrica.impl.ob.Mh
        public void a(@NonNull W0 w0) {
            w0.reportECommerce(this.a);
        }
    }

    public class q implements Mh {
        public final /* synthetic */ boolean a;

        public q(Qh qh, boolean z) {
            this.a = z;
        }

        @Override // com.yandex.metrica.impl.ob.Mh
        public void a(@NonNull W0 w0) {
            w0.setStatisticsSending(this.a);
        }
    }

    public class r implements Mh {
        public final /* synthetic */ PluginErrorDetails a;

        public r(Qh qh, PluginErrorDetails pluginErrorDetails) {
            this.a = pluginErrorDetails;
        }

        @Override // com.yandex.metrica.impl.ob.Mh
        public void a(@NonNull W0 w0) {
            w0.getPluginExtension().reportUnhandledException(this.a);
        }
    }

    public class s implements Mh {
        public final /* synthetic */ PluginErrorDetails a;
        public final /* synthetic */ String b;

        public s(Qh qh, PluginErrorDetails pluginErrorDetails, String str) {
            this.a = pluginErrorDetails;
            this.b = str;
        }

        @Override // com.yandex.metrica.impl.ob.Mh
        public void a(@NonNull W0 w0) {
            w0.getPluginExtension().reportError(this.a, this.b);
        }
    }

    public class t implements Mh {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ PluginErrorDetails c;

        public t(Qh qh, String str, String str2, PluginErrorDetails pluginErrorDetails) {
            this.a = str;
            this.b = str2;
            this.c = pluginErrorDetails;
        }

        @Override // com.yandex.metrica.impl.ob.Mh
        public void a(@NonNull W0 w0) {
            w0.getPluginExtension().reportError(this.a, this.b, this.c);
        }
    }

    public class u implements Mh {
        public u(Qh qh) {
        }

        @Override // com.yandex.metrica.impl.ob.Mh
        public void a(@NonNull W0 w0) {
            w0.b();
        }
    }

    public class v implements Mh {
        public final /* synthetic */ String a;
        public final /* synthetic */ JSONObject b;

        public v(Qh qh, String str, JSONObject jSONObject) {
            this.a = str;
            this.b = jSONObject;
        }

        @Override // com.yandex.metrica.impl.ob.Mh
        public void a(@NonNull W0 w0) {
            w0.a(this.a, this.b);
        }
    }

    public class w implements Mh {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public w(Qh qh, String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // com.yandex.metrica.impl.ob.Mh
        public void a(@NonNull W0 w0) {
            w0.b(this.a, this.b);
        }
    }

    public synchronized void a(@NonNull Context context) {
        this.b = C0729tg.a().a(context, "20799a27-fa80-4b36-b2db-0f8141f24180");
        Iterator<Mh> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(this.b);
        }
        this.a.clear();
    }

    @Override // com.yandex.metrica.impl.ob.W0
    public void b() {
        a(new u(this));
    }

    @Override // com.yandex.metrica.impl.ob.W0, defpackage.xy3
    public void d(@NonNull String str, @Nullable String str2) {
        a(new a(this, str, str2));
    }

    @Override // com.yandex.metrica.IReporter
    @NonNull
    public IPluginReporter getPluginExtension() {
        return this;
    }

    @Override // com.yandex.metrica.IReporter
    public void pauseSession() {
        a(new k(this));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportECommerce(@NonNull ECommerceEvent eCommerceEvent) {
        a(new p(this, eCommerceEvent));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable Throwable th) {
        a(new g(this, str, th));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str) {
        a(new d(this, str));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportRevenue(@NonNull Revenue revenue) {
        a(new o(this, revenue));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportUnhandledException(@NonNull Throwable th) {
        a(new i(this, th));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportUserProfile(@NonNull UserProfile userProfile) {
        a(new m(this, userProfile));
    }

    @Override // com.yandex.metrica.IReporter
    public void resumeSession() {
        a(new j(this));
    }

    @Override // com.yandex.metrica.IReporter
    public void sendEventsBuffer() {
        a(new b(this));
    }

    @Override // com.yandex.metrica.IReporter
    public void setStatisticsSending(boolean z) {
        a(new q(this, z));
    }

    @Override // com.yandex.metrica.IReporter
    public void setUserProfileID(@Nullable String str) {
        a(new l(this, str));
    }

    @Override // com.yandex.metrica.impl.ob.W0, defpackage.xy3
    public void b(@Nullable String str, @Nullable String str2) {
        a(new w(this, str, str2));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable String str2) {
        a(new h(this, str, str2, null));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str, @Nullable String str2) {
        a(new e(this, str, str2));
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportUnhandledException(@NonNull PluginErrorDetails pluginErrorDetails) {
        a(new r(this, pluginErrorDetails));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable String str2, @NonNull Throwable th) {
        a(new h(this, str, str2, th));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str, @Nullable Map<String, Object> map) {
        a(new f(this, str, map));
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportError(@NonNull PluginErrorDetails pluginErrorDetails, @Nullable String str) {
        a(new s(this, pluginErrorDetails, str));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0264b1
    public void a(@NonNull C0621p7 c0621p7) {
        a(new c(this, c0621p7));
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportError(@NonNull String str, @Nullable String str2, @Nullable PluginErrorDetails pluginErrorDetails) {
        a(new t(this, str, str2, pluginErrorDetails));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0264b1
    public void a(@NonNull C0347e7 c0347e7) {
        a(new n(this, c0347e7));
    }

    @Override // com.yandex.metrica.impl.ob.W0
    public void a(@NonNull String str, @NonNull JSONObject jSONObject) {
        a(new v(this, str, jSONObject));
    }

    private synchronized void a(@NonNull Mh mh) {
        if (this.b == null) {
            this.a.add(mh);
        } else {
            mh.a(this.b);
        }
    }
}
