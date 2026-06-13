package defpackage;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class p1 {
    public String text;
    public String backgroundColor = "#FFFFFF";
    public String textColor = "#000000";

    public boolean equals(@Nullable Object obj) {
        p1 p1Var = (p1) obj;
        return p1Var.text.equals(this.text) && p1Var.backgroundColor.equals(this.backgroundColor) && p1Var.textColor.equals(this.textColor);
    }
}
