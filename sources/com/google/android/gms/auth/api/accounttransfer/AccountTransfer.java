package com.google.android.gms.auth.api.accounttransfer;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.internal.auth.zzao;
import com.google.android.gms.internal.auth.zzap;
import defpackage.j34;

/* JADX INFO: loaded from: classes.dex */
public final class AccountTransfer {

    @NonNull
    public static final String ACTION_ACCOUNT_EXPORT_DATA_AVAILABLE = "com.google.android.gms.auth.ACCOUNT_EXPORT_DATA_AVAILABLE";

    @NonNull
    public static final String ACTION_ACCOUNT_IMPORT_DATA_AVAILABLE = "com.google.android.gms.auth.ACCOUNT_IMPORT_DATA_AVAILABLE";

    @NonNull
    public static final String ACTION_START_ACCOUNT_EXPORT = "com.google.android.gms.auth.START_ACCOUNT_EXPORT";

    @NonNull
    public static final String KEY_EXTRA_ACCOUNT_TYPE = "key_extra_account_type";
    public static final Api.AbstractClientBuilder<zzap, zzq> a;

    @NonNull
    public static final Api<zzq> zza;

    @Deprecated
    public static final zzao zzb;

    @Deprecated
    public static final zzao zzc;

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        j34 j34Var = new j34();
        a = j34Var;
        zza = new Api<>("AccountTransfer.ACCOUNT_TRANSFER_API", j34Var, clientKey);
        zzb = new zzao();
        zzc = new zzao();
    }

    @NonNull
    public static AccountTransferClient getAccountTransferClient(@NonNull Activity activity) {
        return new AccountTransferClient(activity);
    }

    @NonNull
    public static AccountTransferClient getAccountTransferClient(@NonNull Context context) {
        return new AccountTransferClient(context);
    }
}
