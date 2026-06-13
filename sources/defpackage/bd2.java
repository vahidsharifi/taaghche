package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bd2 {
    public static /* synthetic */ String a(int i) {
        return i == 1 ? "FULL" : i == 2 ? "MEM_ONLY" : "null";
    }

    public static /* synthetic */ int b(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("NORMAL")) {
            return 1;
        }
        if (str.equals("BOLD")) {
            return 2;
        }
        throw new IllegalArgumentException("No enum constant ir.taaghche.partial_reader.style.Style.FontWeight.".concat(str));
    }
}
