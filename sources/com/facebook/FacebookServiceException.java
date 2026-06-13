package com.facebook;

import defpackage.v1;

/* JADX INFO: loaded from: classes.dex */
public class FacebookServiceException extends FacebookException {
    public final FacebookRequestError a;

    public FacebookServiceException(FacebookRequestError facebookRequestError, String str) {
        super(str);
        this.a = facebookRequestError;
    }

    @Override // com.facebook.FacebookException, java.lang.Throwable
    public final String toString() {
        StringBuilder sbE = v1.e("{FacebookServiceException: ", "httpResponseCode: ");
        sbE.append(this.a.a);
        sbE.append(", facebookErrorCode: ");
        sbE.append(this.a.b);
        sbE.append(", facebookErrorType: ");
        sbE.append(this.a.d);
        sbE.append(", message: ");
        sbE.append(this.a.a());
        sbE.append("}");
        return sbE.toString();
    }
}
