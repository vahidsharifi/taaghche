package com.yandex.metrica.impl.ob;

import android.app.Activity;
import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.Revenue;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import com.yandex.metrica.impl.ob.C0837y;
import com.yandex.metrica.plugins.PluginErrorDetails;
import com.yandex.metrica.profile.UserProfile;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Nj extends Pj implements U0 {
    @Override // com.yandex.metrica.impl.ob.S0
    public void a(int i, String str, String str2, Map<String, String> map) {
    }

    @Override // com.yandex.metrica.impl.ob.U0
    public void a(@Nullable Activity activity) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0789w1
    public void a(@Nullable Location location) {
    }

    @Override // com.yandex.metrica.impl.ob.U0
    public void a(@NonNull Rl rl, boolean z) {
        rl.onError("Device user is in locked state");
    }

    @Override // com.yandex.metrica.impl.ob.U0
    public void a(@NonNull X2 x2) {
    }

    @Override // com.yandex.metrica.impl.ob.Pj, com.yandex.metrica.impl.ob.InterfaceC0264b1
    public void a(@NonNull C0347e7 c0347e7) {
    }

    @Override // com.yandex.metrica.impl.ob.Pj, com.yandex.metrica.impl.ob.InterfaceC0264b1
    public void a(@NonNull C0621p7 c0621p7) {
    }

    @Override // com.yandex.metrica.impl.ob.U0
    public void a(@NonNull C0837y.c cVar) {
    }

    @Override // com.yandex.metrica.impl.ob.U0
    public void a(@NonNull String str) {
    }

    @Override // com.yandex.metrica.impl.ob.S0
    public void a(@NonNull String str, @Nullable String str2) {
    }

    @Override // com.yandex.metrica.impl.ob.Pj, com.yandex.metrica.impl.ob.W0
    public void a(@NonNull String str, @NonNull JSONObject jSONObject) {
    }

    @Override // com.yandex.metrica.impl.ob.U0
    public void a(@NonNull String str, boolean z) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0561mm
    public void a(@NonNull JSONObject jSONObject) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0789w1
    public void a(boolean z) {
    }

    @Override // com.yandex.metrica.impl.ob.Pj, com.yandex.metrica.impl.ob.W0
    public void b() {
    }

    @Override // com.yandex.metrica.impl.ob.U0
    public void b(@Nullable Activity activity) {
    }

    @Override // com.yandex.metrica.impl.ob.S0
    public void b(@NonNull String str) {
    }

    @Override // com.yandex.metrica.impl.ob.Pj, com.yandex.metrica.impl.ob.W0, defpackage.xy3
    public void b(@Nullable String str, @Nullable String str2) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0561mm
    public void b(@NonNull JSONObject jSONObject) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0789w1
    public void b(boolean z) {
    }

    @Override // com.yandex.metrica.impl.ob.S0
    public void c(@Nullable String str) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0789w1
    public void c(String str, String str2) {
    }

    @Override // com.yandex.metrica.impl.ob.Pj, com.yandex.metrica.impl.ob.W0, defpackage.xy3
    public void d(@NonNull String str, @Nullable String str2) {
    }

    @Override // com.yandex.metrica.impl.ob.Pj, com.yandex.metrica.IReporter
    public void pauseSession() {
    }

    @Override // com.yandex.metrica.impl.ob.Pj, com.yandex.metrica.IReporter
    public void reportECommerce(@NonNull ECommerceEvent eCommerceEvent) {
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportError(@NonNull PluginErrorDetails pluginErrorDetails, @Nullable String str) {
    }

    @Override // com.yandex.metrica.impl.ob.Pj, com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable String str2) {
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportError(@NonNull String str, @Nullable String str2, @Nullable PluginErrorDetails pluginErrorDetails) {
    }

    @Override // com.yandex.metrica.impl.ob.Pj, com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable String str2, @Nullable Throwable th) {
    }

    @Override // com.yandex.metrica.impl.ob.Pj, com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable Throwable th) {
    }

    @Override // com.yandex.metrica.impl.ob.Pj, com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str) {
    }

    @Override // com.yandex.metrica.impl.ob.Pj, com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str, @Nullable String str2) {
    }

    @Override // com.yandex.metrica.impl.ob.Pj, com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str, @Nullable Map map) {
    }

    @Override // com.yandex.metrica.impl.ob.Pj, com.yandex.metrica.IReporter
    public void reportRevenue(@NonNull Revenue revenue) {
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportUnhandledException(@NonNull PluginErrorDetails pluginErrorDetails) {
    }

    @Override // com.yandex.metrica.impl.ob.Pj, com.yandex.metrica.IReporter
    public void reportUnhandledException(@NonNull Throwable th) {
    }

    @Override // com.yandex.metrica.impl.ob.Pj, com.yandex.metrica.IReporter
    public void reportUserProfile(@NonNull UserProfile userProfile) {
    }

    @Override // com.yandex.metrica.impl.ob.Pj, com.yandex.metrica.IReporter
    public void resumeSession() {
    }

    @Override // com.yandex.metrica.impl.ob.Pj, com.yandex.metrica.IReporter
    public void sendEventsBuffer() {
    }

    @Override // com.yandex.metrica.impl.ob.Pj, com.yandex.metrica.IReporter
    public void setStatisticsSending(boolean z) {
    }

    @Override // com.yandex.metrica.impl.ob.Pj, com.yandex.metrica.IReporter
    public void setUserProfileID(@Nullable String str) {
    }
}
