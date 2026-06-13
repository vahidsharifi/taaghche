package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.CueDecoder;
import com.yandex.metrica.impl.ob.Zl;
import defpackage.p12;
import defpackage.s31;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Hl extends Zl {

    @NonNull
    public String h;
    public final int i;

    @Nullable
    public Integer j;
    public final boolean k;

    @NonNull
    public final b l;

    @Nullable
    public final Float m;

    @Nullable
    public final Float n;

    @Nullable
    public final Float o;

    @Nullable
    public final String p;

    @Nullable
    public final Boolean q;

    @Nullable
    public final Boolean r;

    @Nullable
    public Integer s;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[TextUtils.TruncateAt.values().length];
            a = iArr;
            try {
                iArr[TextUtils.TruncateAt.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[TextUtils.TruncateAt.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[TextUtils.TruncateAt.MIDDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[TextUtils.TruncateAt.MARQUEE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum b {
        START("START"),
        END("END"),
        MIDDLE("MIDDLE"),
        MARQUEE("MARQUEE"),
        NONE("NONE"),
        UNKNOWN("UNKNOWN");


        @NonNull
        public final String a;

        b(@NonNull String str) {
            this.a = str;
        }
    }

    public Hl(@NonNull String str, @NonNull String str2, @Nullable Zl.b bVar, int i, boolean z, @NonNull Zl.a aVar, @NonNull String str3, @Nullable Float f, @Nullable Float f2, @Nullable Float f3, @Nullable String str4, @Nullable Boolean bool, @Nullable Boolean bool2, boolean z2, int i2, @NonNull b bVar2) {
        super(str, str2, null, i, z, Zl.c.VIEW, aVar);
        this.h = str3;
        this.i = i2;
        this.l = bVar2;
        this.k = z2;
        this.m = f;
        this.n = f2;
        this.o = f3;
        this.p = str4;
        this.q = bool;
        this.r = bool2;
    }

    @Override // com.yandex.metrica.impl.ob.Zl
    @Nullable
    public Zl.b a(@NonNull C0361el c0361el) {
        Zl.b bVar = this.c;
        return bVar == null ? c0361el.a(this.h) : bVar;
    }

    @Override // com.yandex.metrica.impl.ob.Zl
    public boolean a() {
        return true;
    }

    @Override // com.yandex.metrica.impl.ob.Zl
    public String toString() {
        StringBuilder sbA = p12.a("TextViewElement{mText='");
        s31.b(sbA, this.h, '\'', ", mVisibleTextLength=");
        sbA.append(this.i);
        sbA.append(", mOriginalTextLength=");
        sbA.append(this.j);
        sbA.append(", mIsVisible=");
        sbA.append(this.k);
        sbA.append(", mTextShorteningType=");
        sbA.append(this.l);
        sbA.append(", mSizePx=");
        sbA.append(this.m);
        sbA.append(", mSizeDp=");
        sbA.append(this.n);
        sbA.append(", mSizeSp=");
        sbA.append(this.o);
        sbA.append(", mColor='");
        s31.b(sbA, this.p, '\'', ", mIsBold=");
        sbA.append(this.q);
        sbA.append(", mIsItalic=");
        sbA.append(this.r);
        sbA.append(", mRelativeTextSize=");
        sbA.append(this.s);
        sbA.append(", mClassName='");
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

    @Override // com.yandex.metrica.impl.ob.Zl
    @Nullable
    public JSONArray a(@NonNull Nl nl) {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            String strSubstring = this.h;
            if (strSubstring.length() > nl.l) {
                this.j = Integer.valueOf(this.h.length());
                strSubstring = this.h.substring(0, nl.l);
            }
            jSONObject.put("t", "TEXT");
            jSONObject.put("vl", strSubstring);
            jSONObject.put("i", a(nl, strSubstring));
            jSONArray.put(jSONObject);
        } catch (Throwable unused) {
        }
        return jSONArray;
    }

    @NonNull
    private JSONObject a(@NonNull Nl nl, @NonNull String str) {
        int length;
        JSONObject jSONObject = new JSONObject();
        try {
            if (nl.a) {
                jSONObject.putOpt("sp", this.m).putOpt("sd", this.n).putOpt("ss", this.o);
            }
            if (nl.b) {
                jSONObject.put("rts", this.s);
            }
            if (nl.d) {
                jSONObject.putOpt(CueDecoder.BUNDLED_CUES, this.p).putOpt("ib", this.q).putOpt("ii", this.r);
            }
            if (nl.c) {
                jSONObject.put("vtl", this.i).put("iv", this.k).put("tst", this.l.a);
            }
            Integer num = this.j;
            if (num != null) {
                length = num.intValue();
            } else {
                length = this.h.length();
            }
            if (nl.g) {
                jSONObject.put("tl", str.length()).put("otl", length);
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
