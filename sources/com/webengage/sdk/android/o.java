package com.webengage.sdk.android;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.firebase.messaging.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class o {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[g0.values().length];
            a = iArr;
            try {
                iArr[g0.a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[g0.b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[g0.c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[g0.f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[g0.e.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[g0.g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[g0.h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[g0.j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[g0.d.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[g0.k.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[g0.i.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[g0.m.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[g0.l.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[g0.o.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[g0.n.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Intent a(g0 g0Var, Object obj, Context context) {
        Serializable serializable;
        Serializable serializable2;
        Intent intent = new Intent();
        intent.putExtra(Constants.FirelogAnalytics.PARAM_TOPIC, g0Var);
        switch (a.a[g0Var.ordinal()]) {
            case 1:
            case 9:
            case 12:
            case 13:
            case 14:
                intent.setClass(context, ExecutorService.class);
                return intent;
            case 2:
            case 7:
                serializable = (l) obj;
                intent.putExtra("data", serializable);
                intent.setClass(context, ExecutorService.class);
                return intent;
            case 3:
                intent.putExtra("data", (Bundle) obj);
                intent.setClass(context, ExecutorService.class);
                return intent;
            case 4:
                intent.putExtra("data", (Intent) obj);
                intent.setClass(context, ExecutorService.class);
                return intent;
            case 5:
                intent.setClass(context, EventLogService.class);
                serializable2 = (ArrayList) obj;
                intent.putExtra("data", serializable2);
                return intent;
            case 6:
                intent.setClass(context, ExecutorService.class);
                serializable2 = (Exception) obj;
                intent.putExtra("data", serializable2);
                return intent;
            case 8:
                serializable = (d0) obj;
                intent.putExtra("data", serializable);
                intent.setClass(context, ExecutorService.class);
                return intent;
            case 10:
            case 15:
                serializable = (ArrayList) obj;
                intent.putExtra("data", serializable);
                intent.setClass(context, ExecutorService.class);
                return intent;
            case 11:
                serializable = (HashMap) obj;
                intent.putExtra("data", serializable);
                intent.setClass(context, ExecutorService.class);
                return intent;
            default:
                return intent;
        }
    }
}
