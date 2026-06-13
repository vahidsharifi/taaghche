package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.p12;
import defpackage.s31;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Zl {

    @NonNull
    public final String a;

    @NonNull
    public final String b;

    @Nullable
    public final b c;
    public final int d;
    public final boolean e;

    @NonNull
    public final c f;

    @NonNull
    public final a g;

    public enum a {
        LIST("LIST"),
        LABEL("LABEL"),
        BUTTON("BUTTON"),
        CONTAINER("CONTAINER"),
        TOOLBAR("TOOLBAR"),
        INPUT("INPUT"),
        IMAGE("IMAGE"),
        WEBVIEW("WEBVIEW"),
        OTHER("OTHER");


        @NonNull
        private final String a;

        a(@NonNull String str) {
            this.a = str;
        }
    }

    public enum b {
        TEXT_TOO_LONG("TEXT_TOO_LONG"),
        REGEXP_NOT_MATCHED("REGEXP_NOT_MATCHED"),
        IRRELEVANT_CLASS("IRRELEVANT_CLASS"),
        BAD_REGEXP_MATCHED("BAD_REGEXP_MATCHED"),
        EQUALS("EQUALS"),
        CONTAINS("CONTAINS");


        @NonNull
        private final String a;

        b(@NonNull String str) {
            this.a = str;
        }
    }

    public enum c {
        VIEW_CONTAINER("VIEW_CONTAINER"),
        VIEW("VIEW");


        @NonNull
        private final String a;

        c(@NonNull String str) {
            this.a = str;
        }
    }

    public Zl(@NonNull String str, @NonNull String str2, @Nullable b bVar, int i, boolean z, @NonNull c cVar, @NonNull a aVar) {
        this.a = str;
        this.b = str2;
        this.c = bVar;
        this.d = i;
        this.e = z;
        this.f = cVar;
        this.g = aVar;
    }

    @Nullable
    public b a(@NonNull C0361el c0361el) {
        return this.c;
    }

    @Nullable
    public JSONArray a(@NonNull Nl nl) {
        return null;
    }

    public boolean a() {
        return false;
    }

    public String toString() {
        StringBuilder sbA = p12.a("UiElement{mClassName='");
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
        sbA.append('}');
        return sbA.toString();
    }

    @NonNull
    public JSONObject a(@NonNull Nl nl, @Nullable b bVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("t", this.f.a);
            if (bVar == null) {
                jSONObject.put("cnt", a(nl));
            }
            if (nl.e) {
                JSONObject jSONObjectPut = new JSONObject().put("ct", this.g.a).put("cn", this.a).put("rid", this.b).put("d", this.d).put("lc", this.e).put("if", bVar != null);
                if (bVar != null) {
                    jSONObjectPut.put("fr", bVar.a);
                }
                jSONObject.put("i", jSONObjectPut);
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
