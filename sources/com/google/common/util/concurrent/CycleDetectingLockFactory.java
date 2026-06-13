package com.google.common.util.concurrent;

import com.google.common.collect.i;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.b50;
import defpackage.vz1;
import defpackage.wz1;
import java.util.ArrayList;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
@CanIgnoreReturnValue
public final class CycleDetectingLockFactory {

    public static class ExampleStackTrace extends IllegalStateException {
        static {
            i.R(CycleDetectingLockFactory.class.getName(), ExampleStackTrace.class.getName(), b.class.getName());
        }
    }

    public static final class PotentialDeadlockException extends ExampleStackTrace {
        @Override // java.lang.Throwable
        public final String getMessage() {
            String message = super.getMessage();
            message.getClass();
            return new StringBuilder(message).toString();
        }
    }

    public class a extends ThreadLocal<ArrayList<b>> {
        @Override // java.lang.ThreadLocal
        public final ArrayList<b> initialValue() {
            b50.c(3, "initialArraySize");
            return new ArrayList<>(3);
        }
    }

    public static class b {
    }

    static {
        vz1 vz1Var = new vz1();
        vz1Var.d(wz1.p.b);
        vz1Var.c();
        Logger.getLogger(CycleDetectingLockFactory.class.getName());
        new a();
    }
}
