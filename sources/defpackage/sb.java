package defpackage;

import android.content.Context;
import com.facebook.c;
import defpackage.jb;
import defpackage.m0;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class sb {
    public static final /* synthetic */ int a = 0;

    public static class a extends ObjectInputStream {
        public a(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.ObjectInputStream
        public final ObjectStreamClass readClassDescriptor() throws ClassNotFoundException, IOException {
            ObjectStreamClass classDescriptor = super.readClassDescriptor();
            return classDescriptor.getName().equals("com.facebook.appevents.AppEventsLogger$AccessTokenAppIdPair$SerializationProxyV1") ? ObjectStreamClass.lookup(m0.a.class) : classDescriptor.getName().equals("com.facebook.appevents.AppEventsLogger$AppEvent$SerializationProxyV1") ? ObjectStreamClass.lookup(jb.a.class) : classDescriptor;
        }
    }

    public static synchronized gg2 a() {
        gg2 gg2Var;
        a aVar;
        Throwable th;
        File fileStreamPath;
        HashSet<uv1> hashSet = c.a;
        at3.d();
        Context context = c.i;
        gg2Var = null;
        try {
            try {
                aVar = new a(new BufferedInputStream(context.openFileInput("AppEventsLogger.persistedevents")));
                try {
                    gg2 gg2Var2 = (gg2) aVar.readObject();
                    us3.d(aVar);
                    try {
                        context.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                    } catch (Exception unused) {
                    }
                    gg2Var = gg2Var2;
                } catch (FileNotFoundException unused2) {
                    us3.d(aVar);
                    fileStreamPath = context.getFileStreamPath("AppEventsLogger.persistedevents");
                    fileStreamPath.delete();
                } catch (Exception unused3) {
                    us3.d(aVar);
                    fileStreamPath = context.getFileStreamPath("AppEventsLogger.persistedevents");
                    fileStreamPath.delete();
                } catch (Throwable th2) {
                    th = th2;
                    us3.d(aVar);
                    try {
                        context.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                    } catch (Exception unused4) {
                    }
                    throw th;
                }
            } catch (Exception unused5) {
            }
        } catch (FileNotFoundException unused6) {
            aVar = null;
        } catch (Exception unused7) {
            aVar = null;
        } catch (Throwable th3) {
            aVar = null;
            th = th3;
        }
        if (gg2Var == null) {
            gg2Var = new gg2();
        }
        return gg2Var;
    }

    public static void b(gg2 gg2Var) throws Throwable {
        ObjectOutputStream objectOutputStream;
        HashSet<uv1> hashSet = c.a;
        at3.d();
        Context context = c.i;
        ObjectOutputStream objectOutputStream2 = null;
        try {
            try {
                objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(context.openFileOutput("AppEventsLogger.persistedevents", 0)));
            } catch (Throwable th) {
                th = th;
                objectOutputStream = objectOutputStream2;
            }
        } catch (Exception unused) {
        }
        try {
            objectOutputStream.writeObject(gg2Var);
            us3.d(objectOutputStream);
        } catch (Exception unused2) {
            objectOutputStream2 = objectOutputStream;
            try {
                context.getFileStreamPath("AppEventsLogger.persistedevents").delete();
            } catch (Exception unused3) {
            }
            us3.d(objectOutputStream2);
        } catch (Throwable th2) {
            th = th2;
            us3.d(objectOutputStream);
            throw th;
        }
    }
}
