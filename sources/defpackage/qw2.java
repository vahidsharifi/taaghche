package defpackage;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.collection.ArrayMap;
import androidx.fragment.app.FragmentActivity;
import defpackage.pw2;
import defpackage.wh3;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class qw2 implements Handler.Callback {
    public static final a f = new a();
    public volatile ow2 a;

    @VisibleForTesting
    public final Map<FragmentManager, pw2> b = new HashMap();

    @VisibleForTesting
    public final Map<androidx.fragment.app.FragmentManager, wh3> c = new HashMap();
    public final Handler d;
    public final b e;

    public class a implements b {
    }

    public interface b {
    }

    public qw2(@Nullable b bVar) {
        new ArrayMap();
        new ArrayMap();
        new Bundle();
        this.e = bVar == null ? f : bVar;
        this.d = new Handler(Looper.getMainLooper(), this);
    }

    @TargetApi(17)
    public static void a(@NonNull Activity activity) {
        if (Build.VERSION.SDK_INT >= 17 && activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    @Nullable
    public static Activity b(@NonNull Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return b(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static boolean f(Context context) {
        Activity activityB = b(context);
        return activityB == null || !activityB.isFinishing();
    }

    @NonNull
    public final ow2 c(@NonNull Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (ns3.h() && !(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                FragmentActivity fragmentActivity = (FragmentActivity) context;
                if (ns3.g()) {
                    return c(fragmentActivity.getApplicationContext());
                }
                a(fragmentActivity);
                wh3 wh3VarE = e(fragmentActivity.getSupportFragmentManager(), f(fragmentActivity));
                ow2 ow2Var = wh3VarE.e;
                if (ow2Var != null) {
                    return ow2Var;
                }
                com.bumptech.glide.a aVarB = com.bumptech.glide.a.b(fragmentActivity);
                b bVar = this.e;
                a2 a2Var = wh3VarE.a;
                wh3.a aVar = wh3VarE.b;
                ((a) bVar).getClass();
                ow2 ow2Var2 = new ow2(aVarB, a2Var, aVar, fragmentActivity);
                wh3VarE.e = ow2Var2;
                return ow2Var2;
            }
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (ns3.g()) {
                    return c(activity.getApplicationContext());
                }
                a(activity);
                pw2 pw2VarD = d(activity.getFragmentManager(), f(activity));
                ow2 ow2Var3 = pw2VarD.d;
                if (ow2Var3 != null) {
                    return ow2Var3;
                }
                com.bumptech.glide.a aVarB2 = com.bumptech.glide.a.b(activity);
                b bVar2 = this.e;
                a2 a2Var2 = pw2VarD.a;
                pw2.a aVar2 = pw2VarD.b;
                ((a) bVar2).getClass();
                ow2 ow2Var4 = new ow2(aVarB2, a2Var2, aVar2, activity);
                pw2VarD.d = ow2Var4;
                return ow2Var4;
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return c(contextWrapper.getBaseContext());
                }
            }
        }
        if (this.a == null) {
            synchronized (this) {
                if (this.a == null) {
                    com.bumptech.glide.a aVarB3 = com.bumptech.glide.a.b(context.getApplicationContext());
                    b bVar3 = this.e;
                    fp0 fp0Var = new fp0();
                    a8 a8Var = new a8();
                    Context applicationContext = context.getApplicationContext();
                    ((a) bVar3).getClass();
                    this.a = new ow2(aVarB3, fp0Var, a8Var, applicationContext);
                }
            }
        }
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.HashMap, java.util.Map<android.app.FragmentManager, pw2>] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.HashMap, java.util.Map<android.app.FragmentManager, pw2>] */
    @NonNull
    public final pw2 d(@NonNull FragmentManager fragmentManager, boolean z) {
        pw2 pw2Var = (pw2) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (pw2Var == null && (pw2Var = (pw2) this.b.get(fragmentManager)) == null) {
            pw2Var = new pw2();
            pw2Var.f = null;
            if (z) {
                pw2Var.a.d();
            }
            this.b.put(fragmentManager, pw2Var);
            fragmentManager.beginTransaction().add(pw2Var, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.d.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return pw2Var;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.HashMap, java.util.Map<androidx.fragment.app.FragmentManager, wh3>] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.HashMap, java.util.Map<androidx.fragment.app.FragmentManager, wh3>] */
    @NonNull
    public final wh3 e(@NonNull androidx.fragment.app.FragmentManager fragmentManager, boolean z) {
        wh3 wh3Var = (wh3) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (wh3Var == null && (wh3Var = (wh3) this.c.get(fragmentManager)) == null) {
            wh3Var = new wh3();
            wh3Var.f = null;
            if (z) {
                wh3Var.a.d();
            }
            this.c.put(fragmentManager, wh3Var);
            fragmentManager.beginTransaction().add(wh3Var, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.d.obtainMessage(2, fragmentManager).sendToTarget();
        }
        return wh3Var;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.HashMap, java.util.Map<android.app.FragmentManager, pw2>] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.HashMap, java.util.Map<androidx.fragment.app.FragmentManager, wh3>] */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        Object obj;
        Object objRemove;
        Object obj2;
        int i = message.what;
        Object obj3 = null;
        boolean z = true;
        if (i == 1) {
            obj = (FragmentManager) message.obj;
            objRemove = this.b.remove(obj);
        } else {
            if (i != 2) {
                z = false;
                obj2 = null;
                if (z && obj3 == null && Log.isLoggable("RMRetriever", 5)) {
                    l2.c(obj2);
                }
                return z;
            }
            obj = (androidx.fragment.app.FragmentManager) message.obj;
            objRemove = this.c.remove(obj);
        }
        obj2 = obj;
        obj3 = objRemove;
        if (z) {
            l2.c(obj2);
        }
        return z;
    }
}
