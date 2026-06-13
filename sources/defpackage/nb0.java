package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class nb0 extends fk2 {
    private final String title;

    public /* synthetic */ nb0(String str, boolean z, boolean z2, int i, ah0 ah0Var) {
        this(str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2);
    }

    public final String getTitle() {
        return this.title;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb0(String str, boolean z, boolean z2) {
        super("", z, z2);
        kb.f(str, "title");
        this.title = str;
    }
}
