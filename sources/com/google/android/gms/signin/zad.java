package com.google.android.gms.signin;

import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.signin.internal.SignInClientImpl;
import defpackage.h04;
import defpackage.oz3;

/* JADX INFO: loaded from: classes2.dex */
public final class zad {
    public static final Api.AbstractClientBuilder<SignInClientImpl, zac> a;
    public static final Api.ClientKey<SignInClientImpl> zaa;

    @ShowFirstParty
    public static final Api.ClientKey<SignInClientImpl> zab;
    public static final Api.AbstractClientBuilder<SignInClientImpl, SignInOptions> zac;
    public static final Scope zae;
    public static final Scope zaf;
    public static final Api<SignInOptions> zag;
    public static final Api<zac> zah;

    static {
        Api.ClientKey<SignInClientImpl> clientKey = new Api.ClientKey<>();
        zaa = clientKey;
        Api.ClientKey<SignInClientImpl> clientKey2 = new Api.ClientKey<>();
        zab = clientKey2;
        oz3 oz3Var = new oz3();
        zac = oz3Var;
        h04 h04Var = new h04();
        a = h04Var;
        zae = new Scope(Scopes.PROFILE);
        zaf = new Scope("email");
        zag = new Api<>("SignIn.API", oz3Var, clientKey);
        zah = new Api<>("SignIn.INTERNAL_API", h04Var, clientKey2);
    }
}
