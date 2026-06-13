package com.auth0.android.jwt;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.settings.SettingsJsonConstants;
import defpackage.nm1;
import defpackage.om1;
import defpackage.pm1;
import defpackage.yi;
import defpackage.z30;
import defpackage.z71;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Type;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class JWT implements Parcelable {
    public static final Parcelable.Creator<JWT> CREATOR = new a();
    public final String a;
    public Map<String, String> b;
    public pm1 c;

    public static class a implements Parcelable.Creator<JWT> {
        @Override // android.os.Parcelable.Creator
        public final JWT createFromParcel(Parcel parcel) {
            return new JWT(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final JWT[] newArray(int i) {
            return new JWT[i];
        }
    }

    public JWT(@NonNull String str) {
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length == 2 && str.endsWith(".")) {
            strArrSplit = new String[]{strArrSplit[0], strArrSplit[1], ""};
        }
        if (strArrSplit.length != 3) {
            throw new DecodeException(String.format("The token was expected to have 3 parts, but got %s.", Integer.valueOf(strArrSplit.length)));
        }
        this.b = (Map) d(a(strArrSplit[0]), new nm1().b);
        this.c = (pm1) d(a(strArrSplit[1]), pm1.class);
        String str2 = strArrSplit[2];
        this.a = str;
    }

    @Nullable
    public final String a(String str) {
        try {
            return new String(Base64.decode(str, 11), "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new DecodeException("Device doesn't support UTF-8 charset encoding.", e);
        } catch (IllegalArgumentException e2) {
            throw new DecodeException("Received bytes didn't correspond to a valid Base64 encoded string.", e2);
        }
    }

    @NonNull
    public final z30 c() {
        z30 z30Var = this.c.b.get(SettingsJsonConstants.SESSION_KEY);
        return z30Var != null ? z30Var : new yi();
    }

    public final <T> T d(String str, Type type) {
        try {
            z71 z71Var = new z71();
            z71Var.b(pm1.class, new om1());
            return (T) z71Var.a().d(str, type);
        } catch (Exception e) {
            throw new DecodeException("The token's payload had an invalid JSON format.", e);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
    }
}
