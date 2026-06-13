package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class fq2 {
    private final int audio;
    private final int text;
    private final int total;

    public fq2(int i, int i2, int i3) {
        this.audio = i;
        this.text = i2;
        this.total = i3;
    }

    public static /* synthetic */ fq2 copy$default(fq2 fq2Var, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = fq2Var.audio;
        }
        if ((i4 & 2) != 0) {
            i2 = fq2Var.text;
        }
        if ((i4 & 4) != 0) {
            i3 = fq2Var.total;
        }
        return fq2Var.copy(i, i2, i3);
    }

    public final int component1() {
        return this.audio;
    }

    public final int component2() {
        return this.text;
    }

    public final int component3() {
        return this.total;
    }

    public final fq2 copy(int i, int i2, int i3) {
        return new fq2(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fq2)) {
            return false;
        }
        fq2 fq2Var = (fq2) obj;
        return this.audio == fq2Var.audio && this.text == fq2Var.text && this.total == fq2Var.total;
    }

    public final int getAudio() {
        return this.audio;
    }

    public final int getText() {
        return this.text;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        return (((this.audio * 31) + this.text) * 31) + this.total;
    }

    public String toString() {
        StringBuilder sbA = p12.a("ReadingTime(audio=");
        sbA.append(this.audio);
        sbA.append(", text=");
        sbA.append(this.text);
        sbA.append(", total=");
        return ui1.a(sbA, this.total, ')');
    }
}
