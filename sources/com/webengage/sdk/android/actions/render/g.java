package com.webengage.sdk.android.actions.render;

import android.content.Context;
import android.webkit.JavascriptInterface;

/* JADX INFO: loaded from: classes2.dex */
class g {
    public InAppNotificationData a;
    public m b;
    public Context c;

    public g(InAppNotificationData inAppNotificationData, m mVar) {
        this.a = inAppNotificationData;
        this.b = mVar;
        this.c = mVar.getActivity().getApplicationContext();
    }

    @JavascriptInterface
    public String getData() {
        return this.a.getData().toString();
    }

    @JavascriptInterface
    public String getLayoutId() {
        return this.a.getLayoutId();
    }

    @JavascriptInterface
    public void onClick(String str, String str2, boolean z) {
        this.b.a(str, str2, z);
    }

    @JavascriptInterface
    public void onClose() {
        this.b.b();
    }

    @JavascriptInterface
    public void onError(String str) {
        this.b.a(str);
    }

    @JavascriptInterface
    public void onOpen() {
        this.b.c();
    }
}
