package defpackage;

import defpackage.b00;

/* JADX INFO: loaded from: classes3.dex */
public interface w63<E> {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static <E> boolean b(w63<? super E> w63Var, E e) throws Throwable {
            Object objMo20trySendJP2dKIU = w63Var.mo20trySendJP2dKIU(e);
            if (!(objMo20trySendJP2dKIU instanceof b00.b)) {
                return true;
            }
            Throwable thA = b00.a(objMo20trySendJP2dKIU);
            if (thA == null) {
                return false;
            }
            String str = ke3.a;
            throw thA;
        }
    }

    boolean close(Throwable th);

    c63<E, w63<E>> getOnSend();

    void invokeOnClose(y31<? super Throwable, jq3> y31Var);

    boolean isClosedForSend();

    boolean offer(E e);

    Object send(E e, x90<? super jq3> x90Var);

    /* JADX INFO: renamed from: trySend-JP2dKIU */
    Object mo20trySendJP2dKIU(E e);
}
