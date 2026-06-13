package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class jn2 {
    public int chapterIndex;
    public long endAtomId;
    public int endOffset;
    public String quote;
    public String sign;
    public long startAtomId;
    public int startOffset;

    public String getQuoteWithQuotes() {
        if (this.quote == null) {
            return "";
        }
        StringBuilder sbA = p12.a("”");
        sbA.append(this.quote.replaceAll("\\s*$", ""));
        sbA.append("“");
        return sbA.toString();
    }
}
