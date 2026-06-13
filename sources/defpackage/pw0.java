package defpackage;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Parcelable;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"QueryPermissionsNeeded"})
public final class pw0 {
    public final Context a;
    public String b;
    public final a c;
    public final Intent d;
    public final List<ResolveInfo> e;

    public interface a {
        void a();
    }

    public pw0(Context context, String str, a aVar) {
        this.a = context;
        this.b = str;
        this.c = aVar;
        Intent intent = new Intent("android.intent.action.VIEW");
        this.d = intent;
        intent.setData(Uri.parse(this.b));
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        kb.e(listQueryIntentActivities, "context.packageManager.q…tActivities(prototype, 0)");
        this.e = listQueryIntentActivities;
    }

    public final void a(String str) {
        kb.f(str, "text");
        Object systemService = this.a.getSystemService("clipboard");
        kb.d(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("URL", str));
    }

    public final Intent b() throws Exception {
        ArrayList arrayList = new ArrayList();
        if (!this.e.isEmpty()) {
            for (ResolveInfo resolveInfo : this.e) {
                if (!kb.a(resolveInfo.activityInfo.packageName, this.a.getPackageName())) {
                    Object objClone = this.d.clone();
                    kb.d(objClone, "null cannot be cast to non-null type android.content.Intent");
                    Intent intent = (Intent) objClone;
                    intent.setPackage(resolveInfo.activityInfo.packageName);
                    ActivityInfo activityInfo = resolveInfo.activityInfo;
                    intent.setClassName(activityInfo.packageName, activityInfo.name);
                    arrayList.add(intent);
                }
            }
            if (!arrayList.isEmpty()) {
                Intent intentCreateChooser = Intent.createChooser((Intent) arrayList.get(0), this.a.getString(R.string.open_link_with));
                arrayList.remove(0);
                intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Parcelable[arrayList.size()]));
                return intentCreateChooser;
            }
        }
        throw new Exception();
    }
}
