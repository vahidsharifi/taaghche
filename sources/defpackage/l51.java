package defpackage;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class l51 {
    private m51[] items;

    public boolean equals(@Nullable Object obj) {
        return ((l51) obj).items == this.items;
    }

    public m51[] getItems() {
        if (this.items == null) {
            this.items = new m51[0];
        }
        return this.items;
    }
}
