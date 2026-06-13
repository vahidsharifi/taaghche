package com.google.android.gms.auth.account;

import android.accounts.Account;
import com.google.android.gms.auth.account.WorkAccountApi;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.internal.PendingResultUtil;

/* JADX INFO: loaded from: classes.dex */
public final class a implements PendingResultUtil.ResultConverter<WorkAccountApi.AddAccountResult, Account> {
    @Override // com.google.android.gms.common.internal.PendingResultUtil.ResultConverter
    public final /* bridge */ /* synthetic */ Account convert(Result result) {
        return ((WorkAccountApi.AddAccountResult) result).getAccount();
    }
}
