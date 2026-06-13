package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fs3 implements Runnable {
    public final /* synthetic */ String a = "com.facebook.appevents.UserDataStore.internalUserData";
    public final /* synthetic */ String b;

    public fs3(String str) {
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!gs3.b.get()) {
            gs3.a();
        }
        gs3.a.edit().putString(this.a, this.b).apply();
    }
}
