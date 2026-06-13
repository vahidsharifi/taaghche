package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.Zl;
import defpackage.p12;
import defpackage.s31;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0661qm extends Zl {

    @Nullable
    public volatile String h;

    @Nullable
    public volatile String i;

    public C0661qm(@NonNull String str, @NonNull String str2, @Nullable Zl.b bVar, int i, boolean z) {
        super(str, str2, null, i, z, Zl.c.VIEW, Zl.a.WEBVIEW);
        this.h = null;
        this.i = null;
    }

    @Override // com.yandex.metrica.impl.ob.Zl
    @Nullable
    public JSONArray a(@NonNull Nl nl) {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("t", "HTML");
            if (nl.j) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("u", U2.a(this.h, nl.o));
                jSONObject2.putOpt("ou", U2.a(this.i, nl.o));
                if (jSONObject2.length() > 0) {
                    jSONObject.put("i", jSONObject2);
                }
            }
            jSONArray.put(jSONObject);
        } catch (Throwable unused) {
        }
        return jSONArray;
    }

    @Override // com.yandex.metrica.impl.ob.Zl
    public boolean a() {
        return true;
    }

    @Override // com.yandex.metrica.impl.ob.Zl
    public String toString() {
        StringBuilder sbA = p12.a("WebViewElement{url='");
        s31.b(sbA, this.h, '\'', ", originalUrl='");
        s31.b(sbA, this.i, '\'', ", mClassName='");
        s31.b(sbA, this.a, '\'', ", mId='");
        s31.b(sbA, this.b, '\'', ", mParseFilterReason=");
        sbA.append(this.c);
        sbA.append(", mDepth=");
        sbA.append(this.d);
        sbA.append(", mListItem=");
        sbA.append(this.e);
        sbA.append(", mViewType=");
        sbA.append(this.f);
        sbA.append(", mClassType=");
        sbA.append(this.g);
        sbA.append("} ");
        return sbA.toString();
    }
}
