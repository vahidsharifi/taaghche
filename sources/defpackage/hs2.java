package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hs2 implements r80 {
    public static final /* synthetic */ hs2 b = new hs2(0);
    public static final /* synthetic */ hs2 c = new hs2(1);
    public final /* synthetic */ int a;

    public /* synthetic */ hs2(int i) {
        this.a = i;
    }

    @Override // defpackage.r80
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                ((Throwable) obj).printStackTrace();
                break;
            default:
                Throwable th = (Throwable) obj;
                int i = o62.i;
                th.getMessage();
                th.printStackTrace();
                break;
        }
    }
}
