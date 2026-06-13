package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ru3 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;

    public ru3(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tu3.a(this.a, this.b, new float[0]);
    }
}
