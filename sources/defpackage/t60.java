package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class t60 implements x90<Object> {
    public static final t60 a = new t60();

    @Override // defpackage.x90
    public final qa0 getContext() {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    @Override // defpackage.x90
    public final void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    public final String toString() {
        return "This continuation is already complete";
    }
}
