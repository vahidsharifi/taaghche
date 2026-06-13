package com.webengage.sdk.android;

import android.content.Context;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
class k0 {
    public static User a;
    public static User b;
    public static User c;

    public static User a() {
        if (b == null) {
            b = new m0();
        }
        return b;
    }

    public static User a(Context context, Analytics analytics) {
        if (a == null) {
            a = new l0(context.getApplicationContext(), analytics);
        }
        return a;
    }

    public static User a(Queue<f0> queue) {
        if (c == null) {
            c = new y(queue);
        }
        return c;
    }
}
