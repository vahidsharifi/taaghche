package com.facebook;

import defpackage.p12;

/* JADX INFO: loaded from: classes.dex */
public class FacebookGraphResponseException extends FacebookException {
    @Override // com.facebook.FacebookException, java.lang.Throwable
    public final String toString() {
        StringBuilder sbA = p12.a("{FacebookGraphResponseException: ");
        String message = getMessage();
        if (message != null) {
            sbA.append(message);
            sbA.append(" ");
        }
        return sbA.toString();
    }
}
