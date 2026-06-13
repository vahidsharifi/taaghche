package defpackage;

import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.CallSuper;
import ir.mservices.mybook.widget.TextWidgetProvider;

/* JADX INFO: loaded from: classes.dex */
public abstract class qd1 extends AppWidgetProvider {
    public volatile boolean a = false;
    public final Object b = new Object();

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    @CallSuper
    public void onReceive(Context context, Intent intent) {
        if (!this.a) {
            synchronized (this.b) {
                if (!this.a) {
                    ((mk3) t81.d(context)).f((TextWidgetProvider) this);
                    this.a = true;
                }
            }
        }
        super.onReceive(context, intent);
    }
}
