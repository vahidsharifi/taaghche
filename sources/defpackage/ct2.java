package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ct2 {
    public final String a(x41 x41Var) {
        String string = x41Var.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }
}
