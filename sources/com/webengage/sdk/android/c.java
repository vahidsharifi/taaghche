package com.webengage.sdk.android;

import android.content.Context;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    public static Analytics a;
    public static Analytics b;
    public static Analytics c;

    public static Analytics a() {
        if (b == null) {
            b = new e();
        }
        return b;
    }

    public static Analytics a(Context context) {
        if (a == null) {
            f fVar = new f(context.getApplicationContext());
            a = new d(context, fVar, new b0(fVar, context.getApplicationContext()), new a0(context.getApplicationContext()));
        }
        return a;
    }

    public static Analytics a(Queue<f0> queue) {
        if (c == null) {
            c = new x(queue);
        }
        return c;
    }
}
