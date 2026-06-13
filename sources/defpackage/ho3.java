package defpackage;

import defpackage.ho3;

/* JADX INFO: loaded from: classes.dex */
public abstract class ho3<CHILD extends ho3<CHILD, TranscodeType>, TranscodeType> implements Cloneable {
    public final CHILD b() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public final Object clone() {
        try {
            return (ho3) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}
