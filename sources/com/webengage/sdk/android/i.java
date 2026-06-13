package com.webengage.sdk.android;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.webengage.sdk.android.actions.render.InAppNotificationData;
import com.webengage.sdk.android.actions.render.PushNotificationData;
import com.webengage.sdk.android.callbacks.CustomPushRender;
import com.webengage.sdk.android.callbacks.CustomPushRerender;
import com.webengage.sdk.android.callbacks.InAppNotificationCallbacks;
import com.webengage.sdk.android.callbacks.LifeCycleCallbacks;
import com.webengage.sdk.android.callbacks.PushNotificationCallbacks;
import com.webengage.sdk.android.callbacks.StateChangeCallbacks;
import defpackage.hg0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class i extends StateChangeCallbacks implements PushNotificationCallbacks, LifeCycleCallbacks, InAppNotificationCallbacks, CustomPushRender, CustomPushRerender {
    public static volatile i a;
    public static List<LifeCycleCallbacks> b;
    public static List<PushNotificationCallbacks> c;
    public static CustomPushRender d;
    public static CustomPushRerender e;
    public static List<InAppNotificationCallbacks> f;
    public static List<StateChangeCallbacks> g;
    public Context h;
    public Handler i;

    public class a implements Runnable {
        public final /* synthetic */ LifeCycleCallbacks a;
        public final /* synthetic */ String b;

        public a(LifeCycleCallbacks lifeCycleCallbacks, String str) {
            this.a = lifeCycleCallbacks;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            LifeCycleCallbacks lifeCycleCallbacks = this.a;
            if (lifeCycleCallbacks != null) {
                lifeCycleCallbacks.onGCMRegistered(i.this.h, this.b);
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ LifeCycleCallbacks a;
        public final /* synthetic */ Intent b;

        public b(LifeCycleCallbacks lifeCycleCallbacks, Intent intent) {
            this.a = lifeCycleCallbacks;
            this.b = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            LifeCycleCallbacks lifeCycleCallbacks = this.a;
            if (lifeCycleCallbacks != null) {
                lifeCycleCallbacks.onGCMMessageReceived(i.this.h, this.b);
            }
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ LifeCycleCallbacks a;
        public final /* synthetic */ Intent b;

        public c(LifeCycleCallbacks lifeCycleCallbacks, Intent intent) {
            this.a = lifeCycleCallbacks;
            this.b = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            LifeCycleCallbacks lifeCycleCallbacks = this.a;
            if (lifeCycleCallbacks != null) {
                lifeCycleCallbacks.onAppInstalled(i.this.h, this.b);
            }
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ LifeCycleCallbacks a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;

        public d(LifeCycleCallbacks lifeCycleCallbacks, int i, int i2) {
            this.a = lifeCycleCallbacks;
            this.b = i;
            this.c = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            LifeCycleCallbacks lifeCycleCallbacks = this.a;
            if (lifeCycleCallbacks != null) {
                lifeCycleCallbacks.onAppUpgraded(i.this.h, this.b, this.c);
            }
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ PushNotificationCallbacks a;
        public final /* synthetic */ PushNotificationData b;

        public e(PushNotificationCallbacks pushNotificationCallbacks, PushNotificationData pushNotificationData) {
            this.a = pushNotificationCallbacks;
            this.b = pushNotificationData;
        }

        @Override // java.lang.Runnable
        public void run() {
            PushNotificationCallbacks pushNotificationCallbacks = this.a;
            if (pushNotificationCallbacks != null) {
                pushNotificationCallbacks.onPushNotificationShown(i.this.h, this.b);
            }
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ PushNotificationCallbacks a;
        public final /* synthetic */ PushNotificationData b;

        public f(PushNotificationCallbacks pushNotificationCallbacks, PushNotificationData pushNotificationData) {
            this.a = pushNotificationCallbacks;
            this.b = pushNotificationData;
        }

        @Override // java.lang.Runnable
        public void run() {
            PushNotificationCallbacks pushNotificationCallbacks = this.a;
            if (pushNotificationCallbacks != null) {
                pushNotificationCallbacks.onPushNotificationDismissed(i.this.h, this.b);
            }
        }
    }

    public class g implements Runnable {
        public final /* synthetic */ InAppNotificationCallbacks a;
        public final /* synthetic */ InAppNotificationData b;

        public g(InAppNotificationCallbacks inAppNotificationCallbacks, InAppNotificationData inAppNotificationData) {
            this.a = inAppNotificationCallbacks;
            this.b = inAppNotificationData;
        }

        @Override // java.lang.Runnable
        public void run() {
            InAppNotificationCallbacks inAppNotificationCallbacks = this.a;
            if (inAppNotificationCallbacks != null) {
                inAppNotificationCallbacks.onInAppNotificationShown(i.this.h, this.b);
            }
        }
    }

    public class h implements Runnable {
        public final /* synthetic */ InAppNotificationCallbacks a;
        public final /* synthetic */ InAppNotificationData b;

        public h(InAppNotificationCallbacks inAppNotificationCallbacks, InAppNotificationData inAppNotificationData) {
            this.a = inAppNotificationCallbacks;
            this.b = inAppNotificationData;
        }

        @Override // java.lang.Runnable
        public void run() {
            InAppNotificationCallbacks inAppNotificationCallbacks = this.a;
            if (inAppNotificationCallbacks != null) {
                inAppNotificationCallbacks.onInAppNotificationDismissed(i.this.h, this.b);
            }
        }
    }

    /* JADX INFO: renamed from: com.webengage.sdk.android.i$i, reason: collision with other inner class name */
    public class RunnableC0108i implements Runnable {
        public final /* synthetic */ StateChangeCallbacks a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ String c;

        public RunnableC0108i(StateChangeCallbacks stateChangeCallbacks, Context context, String str) {
            this.a = stateChangeCallbacks;
            this.b = context;
            this.c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onAnonymousIdChanged(this.b, this.c);
        }
    }

    private i(Context context) {
        this.h = null;
        this.i = null;
        this.h = context.getApplicationContext();
        this.i = new Handler(Looper.getMainLooper());
    }

    public static i a(Context context) {
        if (a == null) {
            synchronized (i.class) {
                if (a == null) {
                    a = new i(context);
                }
            }
        }
        return a;
    }

    public static void a(CustomPushRender customPushRender) {
        if (customPushRender != null) {
            d = customPushRender;
        }
    }

    public static void a(CustomPushRerender customPushRerender) {
        if (customPushRerender != null) {
            e = customPushRerender;
        }
    }

    public static void a(InAppNotificationCallbacks inAppNotificationCallbacks) {
        if (inAppNotificationCallbacks != null) {
            if (f == null) {
                f = new ArrayList();
            }
            if (f.contains(inAppNotificationCallbacks)) {
                return;
            }
            f.add(inAppNotificationCallbacks);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(LifeCycleCallbacks lifeCycleCallbacks) {
        if (lifeCycleCallbacks != null) {
            lifeCycleCallbacks.onNewSessionStarted();
        }
    }

    public static void a(PushNotificationCallbacks pushNotificationCallbacks) {
        if (pushNotificationCallbacks != null) {
            if (c == null) {
                c = new ArrayList();
            }
            if (c.contains(pushNotificationCallbacks)) {
                return;
            }
            c.add(pushNotificationCallbacks);
        }
    }

    public static void a(StateChangeCallbacks stateChangeCallbacks) {
        List<StateChangeCallbacks> list = g;
        if (list != null) {
            list.remove(stateChangeCallbacks);
        }
    }

    public static void a(StateChangeCallbacks stateChangeCallbacks, Analytics analytics, Context context) {
        if (stateChangeCallbacks != null) {
            if (g == null) {
                g = new ArrayList();
            }
            if (g.contains(stateChangeCallbacks)) {
                return;
            }
            g.add(stateChangeCallbacks);
            if (analytics == null || !(analytics instanceof com.webengage.sdk.android.d) || context == null) {
                return;
            }
            String strG = analytics.a().g();
            if (strG.isEmpty()) {
                strG = null;
            }
            stateChangeCallbacks.onAnonymousIdChanged(context, strG);
        }
    }

    public static void b(InAppNotificationCallbacks inAppNotificationCallbacks) {
        List<InAppNotificationCallbacks> list = f;
        if (list != null) {
            list.remove(inAppNotificationCallbacks);
        }
    }

    public static void b(LifeCycleCallbacks lifeCycleCallbacks) {
        if (lifeCycleCallbacks != null) {
            if (b == null) {
                b = new ArrayList();
            }
            if (b.contains(lifeCycleCallbacks)) {
                return;
            }
            b.add(lifeCycleCallbacks);
        }
    }

    public static void b(PushNotificationCallbacks pushNotificationCallbacks) {
        List<PushNotificationCallbacks> list = c;
        if (list != null) {
            list.remove(pushNotificationCallbacks);
        }
    }

    public static void c(LifeCycleCallbacks lifeCycleCallbacks) {
        List<LifeCycleCallbacks> list = b;
        if (list != null) {
            list.remove(lifeCycleCallbacks);
        }
    }

    public boolean a() {
        return d != null;
    }

    @Override // com.webengage.sdk.android.callbacks.StateChangeCallbacks
    public void onAnonymousIdChanged(Context context, String str) {
        List<StateChangeCallbacks> list = g;
        if (list != null) {
            for (StateChangeCallbacks stateChangeCallbacks : list) {
                if (stateChangeCallbacks != null) {
                    this.i.post(new RunnableC0108i(stateChangeCallbacks, context, str));
                }
            }
        }
    }

    @Override // com.webengage.sdk.android.callbacks.LifeCycleCallbacks
    public void onAppInstalled(Context context, Intent intent) {
        if (b != null) {
            for (int i = 0; i < b.size(); i++) {
                this.i.post(new c(b.get(i), intent));
            }
        }
    }

    @Override // com.webengage.sdk.android.callbacks.LifeCycleCallbacks
    public void onAppUpgraded(Context context, int i, int i2) {
        if (b != null) {
            for (int i3 = 0; i3 < b.size(); i3++) {
                this.i.post(new d(b.get(i3), i, i2));
            }
        }
    }

    @Override // com.webengage.sdk.android.callbacks.LifeCycleCallbacks
    public void onGCMMessageReceived(Context context, Intent intent) {
        if (b != null) {
            for (int i = 0; i < b.size(); i++) {
                this.i.post(new b(b.get(i), intent));
            }
        }
    }

    @Override // com.webengage.sdk.android.callbacks.LifeCycleCallbacks
    public void onGCMRegistered(Context context, String str) {
        if (b != null) {
            for (int i = 0; i < b.size(); i++) {
                this.i.post(new a(b.get(i), str));
            }
        }
    }

    @Override // com.webengage.sdk.android.callbacks.InAppNotificationCallbacks
    public boolean onInAppNotificationClicked(Context context, InAppNotificationData inAppNotificationData, String str) {
        if (f == null) {
            return false;
        }
        boolean zOnInAppNotificationClicked = false;
        for (int i = 0; i < f.size(); i++) {
            InAppNotificationCallbacks inAppNotificationCallbacks = f.get(i);
            if (inAppNotificationCallbacks != null) {
                zOnInAppNotificationClicked |= inAppNotificationCallbacks.onInAppNotificationClicked(this.h, inAppNotificationData, str);
            }
        }
        return zOnInAppNotificationClicked;
    }

    @Override // com.webengage.sdk.android.callbacks.InAppNotificationCallbacks
    public void onInAppNotificationDismissed(Context context, InAppNotificationData inAppNotificationData) {
        if (f != null) {
            for (int i = 0; i < f.size(); i++) {
                this.i.post(new h(f.get(i), inAppNotificationData));
            }
        }
    }

    @Override // com.webengage.sdk.android.callbacks.InAppNotificationCallbacks
    public InAppNotificationData onInAppNotificationPrepared(Context context, InAppNotificationData inAppNotificationData) {
        if (f != null) {
            for (int i = 0; i < f.size(); i++) {
                InAppNotificationCallbacks inAppNotificationCallbacks = f.get(i);
                if (inAppNotificationCallbacks != null) {
                    inAppNotificationData = inAppNotificationCallbacks.onInAppNotificationPrepared(this.h, inAppNotificationData);
                }
            }
        }
        return inAppNotificationData;
    }

    @Override // com.webengage.sdk.android.callbacks.InAppNotificationCallbacks
    public void onInAppNotificationShown(Context context, InAppNotificationData inAppNotificationData) {
        if (f != null) {
            for (int i = 0; i < f.size(); i++) {
                this.i.post(new g(f.get(i), inAppNotificationData));
            }
        }
    }

    @Override // com.webengage.sdk.android.callbacks.LifeCycleCallbacks
    public void onNewSessionStarted() {
        if (b != null) {
            for (int i = 0; i < b.size(); i++) {
                this.i.post(new hg0(b.get(i), 1));
            }
        }
    }

    @Override // com.webengage.sdk.android.callbacks.PushNotificationCallbacks
    public boolean onPushNotificationActionClicked(Context context, PushNotificationData pushNotificationData, String str) {
        if (c == null) {
            return false;
        }
        boolean zOnPushNotificationActionClicked = false;
        for (int i = 0; i < c.size(); i++) {
            PushNotificationCallbacks pushNotificationCallbacks = c.get(i);
            if (pushNotificationCallbacks != null) {
                zOnPushNotificationActionClicked |= pushNotificationCallbacks.onPushNotificationActionClicked(this.h, pushNotificationData, str);
            }
        }
        return zOnPushNotificationActionClicked;
    }

    @Override // com.webengage.sdk.android.callbacks.PushNotificationCallbacks
    public boolean onPushNotificationClicked(Context context, PushNotificationData pushNotificationData) {
        if (c == null) {
            return false;
        }
        boolean zOnPushNotificationClicked = false;
        for (int i = 0; i < c.size(); i++) {
            PushNotificationCallbacks pushNotificationCallbacks = c.get(i);
            if (pushNotificationCallbacks != null) {
                zOnPushNotificationClicked |= pushNotificationCallbacks.onPushNotificationClicked(this.h, pushNotificationData);
            }
        }
        return zOnPushNotificationClicked;
    }

    @Override // com.webengage.sdk.android.callbacks.PushNotificationCallbacks
    public void onPushNotificationDismissed(Context context, PushNotificationData pushNotificationData) {
        if (c != null) {
            for (int i = 0; i < c.size(); i++) {
                this.i.post(new f(c.get(i), pushNotificationData));
            }
        }
    }

    @Override // com.webengage.sdk.android.callbacks.PushNotificationCallbacks
    public PushNotificationData onPushNotificationReceived(Context context, PushNotificationData pushNotificationData) {
        if (c != null) {
            for (int i = 0; i < c.size(); i++) {
                PushNotificationCallbacks pushNotificationCallbacks = c.get(i);
                if (pushNotificationCallbacks != null) {
                    pushNotificationData = pushNotificationCallbacks.onPushNotificationReceived(this.h, pushNotificationData);
                }
            }
        }
        return pushNotificationData;
    }

    @Override // com.webengage.sdk.android.callbacks.PushNotificationCallbacks
    public void onPushNotificationShown(Context context, PushNotificationData pushNotificationData) {
        if (c != null) {
            for (int i = 0; i < c.size(); i++) {
                this.i.post(new e(c.get(i), pushNotificationData));
            }
        }
    }

    @Override // com.webengage.sdk.android.callbacks.CustomPushRender
    public boolean onRender(Context context, PushNotificationData pushNotificationData) {
        CustomPushRender customPushRender = d;
        if (customPushRender != null) {
            return customPushRender.onRender(context, pushNotificationData);
        }
        return false;
    }

    @Override // com.webengage.sdk.android.callbacks.CustomPushRerender
    public boolean onRerender(Context context, PushNotificationData pushNotificationData, Bundle bundle) {
        CustomPushRerender customPushRerender = e;
        if (customPushRerender != null) {
            return customPushRerender.onRerender(context, pushNotificationData, bundle);
        }
        return false;
    }
}
