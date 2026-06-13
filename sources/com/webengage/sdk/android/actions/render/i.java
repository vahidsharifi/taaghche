package com.webengage.sdk.android.actions.render;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public class i {
    private final Context a;
    private final PushNotificationData b;
    private final CallToAction c;
    private final String d;
    private final String e;
    private final Bundle f;
    private final Bundle g;
    private final boolean h;
    private final boolean i;
    private final boolean j;

    public static final class b {
        private final Context a;
        private final PushNotificationData b;
        private final CallToAction c;
        private String d;
        private String e;
        private Bundle f;
        private Bundle g;
        private boolean h;
        private boolean i;
        private boolean j;

        public b(Context context, PushNotificationData pushNotificationData, CallToAction callToAction) {
            this.d = null;
            this.e = null;
            this.f = null;
            this.g = null;
            this.h = true;
            this.i = true;
            this.j = false;
            this.a = context;
            this.b = pushNotificationData;
            this.c = callToAction;
        }

        public b(Context context, PushNotificationData pushNotificationData, String str) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.h = true;
            this.i = true;
            this.j = false;
            this.a = context;
            this.b = pushNotificationData;
            this.c = null;
            this.d = str;
        }

        public PendingIntent a() {
            return new i(this).a();
        }

        public b a(Bundle bundle) {
            this.f = bundle;
            return this;
        }

        public b a(String str) {
            this.e = str;
            return this;
        }

        public b a(boolean z) {
            this.i = z;
            return this;
        }

        public b b(Bundle bundle) {
            this.g = bundle;
            return this;
        }

        public b b(String str) {
            this.d = str;
            return this;
        }

        public b b(boolean z) {
            this.h = z;
            return this;
        }

        public b c(boolean z) {
            this.j = z;
            return this;
        }
    }

    private i(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.g = bVar.g;
        this.h = bVar.h;
        this.i = bVar.i;
        this.j = bVar.j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.app.PendingIntent a() {
        /*
            Method dump skipped, instruction units count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.render.i.a():android.app.PendingIntent");
    }
}
