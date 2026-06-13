package defpackage;

import android.content.Context;
import ir.mservices.mybook.R;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class bg implements Serializable {
    public static final int AUTHOR = 1;
    public static final int COLLECTOR = 5;
    public static final int EDITOR = 3;
    public static final int NARRATOR = 4;
    public static final int TRANSLATOR = 2;
    private static final long serialVersionUID = 1370197106526246551L;
    public String firstName;
    public int id;
    public String lastName;
    public int type;

    public String getFullName() {
        String string = this.firstName;
        if (string == null) {
            string = "";
        } else if (this.lastName != null) {
            string = th3.a(string, " ");
        }
        if (this.lastName != null) {
            StringBuilder sbA = p12.a(string);
            sbA.append(this.lastName);
            string = sbA.toString();
        }
        if (string.equalsIgnoreCase("")) {
            return null;
        }
        return string;
    }

    public String getFullNameWithTypeString(Context context) {
        String typeString = getTypeString(context);
        if (!je0.u(typeString)) {
            typeString = th3.a(typeString, ": ");
        }
        StringBuilder sbA = p12.a(typeString);
        sbA.append(getFullName());
        return sbA.toString();
    }

    public String getTypeString(Context context) {
        int i = this.type;
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "" : context.getString(R.string.collector) : context.getString(R.string.narrator) : context.getString(R.string.editor) : context.getString(R.string.translator) : context.getString(R.string.author);
    }
}
