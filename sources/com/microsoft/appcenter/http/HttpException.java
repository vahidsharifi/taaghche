package com.microsoft.appcenter.http;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import defpackage.qf1;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class HttpException extends IOException {
    public final qf1 a;

    /* JADX WARN: Illegal instructions before constructor call */
    public HttpException(@NonNull qf1 qf1Var) {
        String strValueOf;
        int i = qf1Var.a;
        String str = qf1Var.b;
        if (TextUtils.isEmpty(str)) {
            strValueOf = String.valueOf(i);
        } else {
            strValueOf = i + " - " + str;
        }
        super(strValueOf);
        this.a = qf1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.a.equals(((HttpException) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
