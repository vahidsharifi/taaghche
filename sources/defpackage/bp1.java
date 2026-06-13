package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class bp1 {
    private boolean hasMore;
    private String next;
    private ArrayList<n43> suggestions;
    private String term;
    private String text;
    private String type;

    public bp1(ArrayList<n43> arrayList, String str, String str2, String str3, boolean z, String str4) {
        kb.f(arrayList, "suggestions");
        kb.f(str, FirebaseAnalytics.Param.TERM);
        kb.f(str2, "text");
        kb.f(str3, "type");
        kb.f(str4, "next");
        this.suggestions = arrayList;
        this.term = str;
        this.text = str2;
        this.type = str3;
        this.hasMore = z;
        this.next = str4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ bp1 copy$default(bp1 bp1Var, ArrayList arrayList, String str, String str2, String str3, boolean z, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            arrayList = bp1Var.suggestions;
        }
        if ((i & 2) != 0) {
            str = bp1Var.term;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            str2 = bp1Var.text;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            str3 = bp1Var.type;
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            z = bp1Var.hasMore;
        }
        boolean z2 = z;
        if ((i & 32) != 0) {
            str4 = bp1Var.next;
        }
        return bp1Var.copy(arrayList, str5, str6, str7, z2, str4);
    }

    public final ArrayList<n43> component1() {
        return this.suggestions;
    }

    public final String component2() {
        return this.term;
    }

    public final String component3() {
        return this.text;
    }

    public final String component4() {
        return this.type;
    }

    public final boolean component5() {
        return this.hasMore;
    }

    public final String component6() {
        return this.next;
    }

    public final bp1 copy(ArrayList<n43> arrayList, String str, String str2, String str3, boolean z, String str4) {
        kb.f(arrayList, "suggestions");
        kb.f(str, FirebaseAnalytics.Param.TERM);
        kb.f(str2, "text");
        kb.f(str3, "type");
        kb.f(str4, "next");
        return new bp1(arrayList, str, str2, str3, z, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bp1)) {
            return false;
        }
        bp1 bp1Var = (bp1) obj;
        return kb.a(this.suggestions, bp1Var.suggestions) && kb.a(this.term, bp1Var.term) && kb.a(this.text, bp1Var.text) && kb.a(this.type, bp1Var.type) && this.hasMore == bp1Var.hasMore && kb.a(this.next, bp1Var.next);
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getNext() {
        return this.next;
    }

    public final ArrayList<n43> getSuggestions() {
        return this.suggestions;
    }

    public final String getTerm() {
        return this.term;
    }

    public final String getText() {
        return this.text;
    }

    public final String getType() {
        return this.type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public int hashCode() {
        int iA = i0.a(this.type, i0.a(this.text, i0.a(this.term, this.suggestions.hashCode() * 31, 31), 31), 31);
        boolean z = this.hasMore;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return this.next.hashCode() + ((iA + r1) * 31);
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setNext(String str) {
        kb.f(str, "<set-?>");
        this.next = str;
    }

    public final void setSuggestions(ArrayList<n43> arrayList) {
        kb.f(arrayList, "<set-?>");
        this.suggestions = arrayList;
    }

    public final void setTerm(String str) {
        kb.f(str, "<set-?>");
        this.term = str;
    }

    public final void setText(String str) {
        kb.f(str, "<set-?>");
        this.text = str;
    }

    public final void setType(String str) {
        kb.f(str, "<set-?>");
        this.type = str;
    }

    public String toString() {
        StringBuilder sbA = p12.a("Label(suggestions=");
        sbA.append(this.suggestions);
        sbA.append(", term=");
        sbA.append(this.term);
        sbA.append(", text=");
        sbA.append(this.text);
        sbA.append(", type=");
        sbA.append(this.type);
        sbA.append(", hasMore=");
        sbA.append(this.hasMore);
        sbA.append(", next=");
        return b7.a(sbA, this.next, ')');
    }

    public /* synthetic */ bp1(ArrayList arrayList, String str, String str2, String str3, boolean z, String str4, int i, ah0 ah0Var) {
        this((i & 1) != 0 ? new ArrayList() : arrayList, str, str2, str3, z, str4);
    }
}
