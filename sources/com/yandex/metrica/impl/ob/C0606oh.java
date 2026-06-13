package com.yandex.metrica.impl.ob;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.oh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0606oh implements InterfaceC0656qh<C0476jc> {
    public void a(@NonNull Uri.Builder builder, @NonNull C0476jc c0476jc) {
        a(builder, "adv_id", "limit_ad_tracking", c0476jc.a().a);
        a(builder, "oaid", "limit_oaid_tracking", c0476jc.b().a);
        a(builder, "yandex_adv_id", "limit_yandex_adv_id_tracking", c0476jc.c().a);
    }

    private void a(@NonNull Uri.Builder builder, @NonNull String str, @NonNull String str2, @Nullable C0327dc c0327dc) {
        String str3 = "";
        if (c0327dc == null) {
            builder.appendQueryParameter(str, "");
            builder.appendQueryParameter(str2, "");
            return;
        }
        builder.appendQueryParameter(str, O2.b(c0327dc.b));
        Boolean bool = c0327dc.c;
        if (bool != null) {
            str3 = bool.booleanValue() ? "1" : "0";
        }
        builder.appendQueryParameter(str2, str3);
    }
}
