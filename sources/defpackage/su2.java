package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class su2 extends p51 {
    public static final a Companion = new a(null);
    public static final String REMINDER_TIME_KEY = "ReadingNotification";
    private final List<jc> appMessages;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ah0 ah0Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su2(List<jc> list) {
        super(null, null, 0L, null, null, null, null, null, null, null, null, null, 4095, null);
        kb.f(list, "appMessages");
        this.appMessages = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ su2 copy$default(su2 su2Var, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = su2Var.appMessages;
        }
        return su2Var.copy(list);
    }

    public final List<jc> component1() {
        return this.appMessages;
    }

    public final su2 copy(List<jc> list) {
        kb.f(list, "appMessages");
        return new su2(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof su2) && kb.a(this.appMessages, ((su2) obj).appMessages);
    }

    public final List<jc> getAppMessages() {
        return this.appMessages;
    }

    public final String getMessage(String str) {
        kb.f(str, "key");
        for (jc jcVar : this.appMessages) {
            if (kb.a(jcVar.getKey(), str)) {
                return jcVar.getValue();
            }
        }
        return null;
    }

    public int hashCode() {
        return this.appMessages.hashCode();
    }

    public String toString() {
        StringBuilder sbA = p12.a("ReminderMessageResponse(appMessages=");
        sbA.append(this.appMessages);
        sbA.append(')');
        return sbA.toString();
    }
}
