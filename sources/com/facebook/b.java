package com.facebook;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.facebook.AccessToken;
import com.facebook.GraphRequest;
import com.facebook.e;
import com.google.firebase.crashlytics.internal.settings.SettingsJsonConstants;
import defpackage.at3;
import defpackage.n0;
import defpackage.o71;
import defpackage.pf1;
import defpackage.us3;
import defpackage.uv1;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static volatile b f;
    public final LocalBroadcastManager a;
    public final n0 b;
    public AccessToken c;
    public AtomicBoolean d = new AtomicBoolean(false);
    public Date e = new Date(0);

    public class a implements GraphRequest.c {
        public final /* synthetic */ AtomicBoolean a;
        public final /* synthetic */ Set b;
        public final /* synthetic */ Set c;
        public final /* synthetic */ Set d;

        public a(AtomicBoolean atomicBoolean, Set set, Set set2, Set set3) {
            this.a = atomicBoolean;
            this.b = set;
            this.c = set2;
            this.d = set3;
        }

        @Override // com.facebook.GraphRequest.c
        public final void a(o71 o71Var) {
            JSONArray jSONArrayOptJSONArray;
            JSONObject jSONObject = o71Var.b;
            if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("data")) == null) {
                return;
            }
            this.a.set(true);
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("permission");
                    String strOptString2 = jSONObjectOptJSONObject.optString("status");
                    if (!us3.q(strOptString) && !us3.q(strOptString2)) {
                        String lowerCase = strOptString2.toLowerCase(Locale.US);
                        if (lowerCase.equals("granted")) {
                            this.b.add(strOptString);
                        } else if (lowerCase.equals("declined")) {
                            this.c.add(strOptString);
                        } else if (lowerCase.equals("expired")) {
                            this.d.add(strOptString);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.b$b, reason: collision with other inner class name */
    public class C0068b implements GraphRequest.c {
        public final /* synthetic */ d a;

        public C0068b(d dVar) {
            this.a = dVar;
        }

        @Override // com.facebook.GraphRequest.c
        public final void a(o71 o71Var) {
            JSONObject jSONObject = o71Var.b;
            if (jSONObject == null) {
                return;
            }
            this.a.a = jSONObject.optString("access_token");
            this.a.b = jSONObject.optInt(SettingsJsonConstants.EXPIRES_AT_KEY);
            this.a.c = Long.valueOf(jSONObject.optLong("data_access_expiration_time"));
            this.a.d = jSONObject.optString("graph_domain", null);
        }
    }

    public class c implements e.a {
        public final /* synthetic */ AccessToken a;
        public final /* synthetic */ AccessToken.b b;
        public final /* synthetic */ AtomicBoolean c;
        public final /* synthetic */ d d;
        public final /* synthetic */ Set e;
        public final /* synthetic */ Set f;
        public final /* synthetic */ Set g;

        public c(AccessToken accessToken, AccessToken.b bVar, AtomicBoolean atomicBoolean, d dVar, Set set, Set set2, Set set3) {
            this.a = accessToken;
            this.b = bVar;
            this.c = atomicBoolean;
            this.d = dVar;
            this.e = set;
            this.f = set2;
            this.g = set3;
        }

        @Override // com.facebook.e.a
        public final void a() throws Throwable {
            AccessToken accessToken;
            try {
                if (b.a().c != null && b.a().c.i == this.a.i) {
                    if (!this.c.get()) {
                        d dVar = this.d;
                        if (dVar.a == null && dVar.b == 0) {
                            AccessToken.b bVar = this.b;
                            if (bVar != null) {
                                new FacebookException("Failed to refresh access token");
                                bVar.a();
                            }
                        }
                    }
                    String str = this.d.a;
                    if (str == null) {
                        str = this.a.e;
                    }
                    String str2 = str;
                    AccessToken accessToken2 = this.a;
                    String str3 = accessToken2.h;
                    String str4 = accessToken2.i;
                    Set<String> set = this.c.get() ? this.e : this.a.b;
                    Set<String> set2 = this.c.get() ? this.f : this.a.c;
                    Set<String> set3 = this.c.get() ? this.g : this.a.d;
                    AccessToken accessToken3 = this.a;
                    accessToken = new AccessToken(str2, str3, str4, set, set2, set3, accessToken3.f, this.d.b != 0 ? new Date(((long) this.d.b) * 1000) : accessToken3.a, new Date(), this.d.c != null ? new Date(1000 * this.d.c.longValue()) : this.a.j, this.d.d);
                    try {
                        b.a().d(accessToken, true);
                        b.this.d.set(false);
                        AccessToken.b bVar2 = this.b;
                        if (bVar2 != null) {
                            bVar2.b();
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        b.this.d.set(false);
                        AccessToken.b bVar3 = this.b;
                        if (bVar3 != null && accessToken != null) {
                            bVar3.b();
                        }
                        throw th;
                    }
                }
                AccessToken.b bVar4 = this.b;
                if (bVar4 != null) {
                    new FacebookException("No current access token to refresh");
                    bVar4.a();
                }
                b.this.d.set(false);
            } catch (Throwable th2) {
                th = th2;
                accessToken = null;
            }
        }
    }

    public static class d {
        public String a;
        public int b;
        public Long c;
        public String d;
    }

    public b(LocalBroadcastManager localBroadcastManager, n0 n0Var) {
        at3.b(localBroadcastManager, "localBroadcastManager");
        int i = at3.a;
        this.a = localBroadcastManager;
        this.b = n0Var;
    }

    public static b a() {
        if (f == null) {
            synchronized (b.class) {
                if (f == null) {
                    HashSet<uv1> hashSet = com.facebook.c.a;
                    at3.d();
                    f = new b(LocalBroadcastManager.getInstance(com.facebook.c.i), new n0());
                }
            }
        }
        return f;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void b(AccessToken.b bVar) {
        AccessToken accessToken = this.c;
        if (accessToken == null) {
            if (bVar != null) {
                new FacebookException("No current access token to refresh");
                bVar.a();
                return;
            }
            return;
        }
        if (!this.d.compareAndSet(false, true)) {
            if (bVar != null) {
                new FacebookException("Refresh already in progress");
                bVar.a();
                return;
            }
            return;
        }
        this.e = new Date();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        d dVar = new d();
        a aVar = new a(atomicBoolean, hashSet, hashSet2, hashSet3);
        Bundle bundle = new Bundle();
        pf1 pf1Var = pf1.GET;
        C0068b c0068b = new C0068b(dVar);
        Bundle bundle2 = new Bundle();
        bundle2.putString("grant_type", "fb_extend_sso_token");
        bundle2.putString("client_id", accessToken.h);
        e eVar = new e(new GraphRequest(accessToken, "me/permissions", bundle, pf1Var, aVar), new GraphRequest(accessToken, "oauth/access_token", bundle2, pf1Var, c0068b));
        c cVar = new c(accessToken, bVar, atomicBoolean, dVar, hashSet, hashSet2, hashSet3);
        if (!eVar.d.contains(cVar)) {
            eVar.d.add(cVar);
        }
        GraphRequest.g(eVar);
    }

    public final void c(AccessToken accessToken, AccessToken accessToken2) {
        HashSet<uv1> hashSet = com.facebook.c.a;
        at3.d();
        Intent intent = new Intent(com.facebook.c.i, (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN", accessToken);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN", accessToken2);
        this.a.sendBroadcast(intent);
    }

    public final void d(AccessToken accessToken, boolean z) {
        AccessToken accessToken2 = this.c;
        this.c = accessToken;
        this.d.set(false);
        this.e = new Date(0L);
        if (z) {
            if (accessToken != null) {
                this.b.a(accessToken);
            } else {
                this.b.a.edit().remove("com.facebook.AccessTokenManager.CachedAccessToken").apply();
                HashSet<uv1> hashSet = com.facebook.c.a;
                at3.d();
                Context context = com.facebook.c.i;
                us3.c(context, "facebook.com");
                us3.c(context, ".facebook.com");
                us3.c(context, "https://facebook.com");
                us3.c(context, "https://.facebook.com");
            }
        }
        if (us3.b(accessToken2, accessToken)) {
            return;
        }
        c(accessToken2, accessToken);
        HashSet<uv1> hashSet2 = com.facebook.c.a;
        at3.d();
        Context context2 = com.facebook.c.i;
        AccessToken accessTokenC = AccessToken.c();
        AlarmManager alarmManager = (AlarmManager) context2.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (!AccessToken.d() || accessTokenC.a == null || alarmManager == null) {
            return;
        }
        Intent intent = new Intent(context2, (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        try {
            alarmManager.set(1, accessTokenC.a.getTime(), PendingIntent.getBroadcast(context2, 0, intent, 0));
        } catch (Exception unused) {
        }
    }
}
