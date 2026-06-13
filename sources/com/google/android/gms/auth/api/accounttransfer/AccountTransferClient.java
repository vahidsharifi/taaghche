package com.google.android.gms.auth.api.accounttransfer;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.ApiExceptionMapper;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.auth.zzap;
import com.google.android.gms.internal.auth.zzaq;
import com.google.android.gms.internal.auth.zzav;
import com.google.android.gms.internal.auth.zzax;
import com.google.android.gms.internal.auth.zzaz;
import com.google.android.gms.internal.auth.zzbb;
import com.google.android.gms.tasks.Task;
import defpackage.ce4;
import defpackage.j94;
import defpackage.ki4;
import defpackage.l74;
import defpackage.ml4;
import defpackage.xj4;

/* JADX INFO: loaded from: classes.dex */
public class AccountTransferClient extends GoogleApi<zzq> {
    public static final Api.AbstractClientBuilder<zzap, zzq> k;
    public static final Api<zzq> l;
    public static final /* synthetic */ int zza = 0;

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        l74 l74Var = new l74();
        k = l74Var;
        l = new Api<>("AccountTransfer.ACCOUNT_TRANSFER_API", l74Var, clientKey);
    }

    public AccountTransferClient(@NonNull Activity activity) {
        super(activity, l, zzq.zza, new GoogleApi.Settings.Builder().setMapper(new ApiExceptionMapper()).build());
    }

    @NonNull
    public Task<DeviceMetaData> getDeviceMetaData(@NonNull String str) {
        Preconditions.checkNotNull(str);
        return doRead(new ki4(new zzaq(str)));
    }

    @NonNull
    public Task<Void> notifyCompletion(@NonNull String str, int i) {
        Preconditions.checkNotNull(str);
        return doWrite(new ml4(new zzav(str, i)));
    }

    @NonNull
    public Task<byte[]> retrieveData(@NonNull String str) {
        Preconditions.checkNotNull(str);
        return doRead(new ce4(new zzax(str)));
    }

    @NonNull
    public Task<Void> sendData(@NonNull String str, @NonNull byte[] bArr) {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(bArr);
        return doWrite(new j94(new zzaz(str, bArr)));
    }

    @NonNull
    public Task<Void> showUserChallenge(@NonNull String str, @NonNull PendingIntent pendingIntent) {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(pendingIntent);
        return doWrite(new xj4(new zzbb(str, pendingIntent)));
    }

    public AccountTransferClient(@NonNull Context context) {
        super(context, l, zzq.zza, new GoogleApi.Settings.Builder().setMapper(new ApiExceptionMapper()).build());
    }
}
