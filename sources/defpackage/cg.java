package defpackage;

import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import com.google.firebase.remoteconfig.RemoteConfigConstants;

/* JADX INFO: loaded from: classes.dex */
public final class cg implements Configurator {
    public static final cg a = new cg();

    public static final class a implements ObjectEncoder<o5> {
        public static final a a = new a();

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
            o5 o5Var = (o5) obj;
            ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
            objectEncoderContext2.add(RemoteConfigConstants.RequestFieldKey.SDK_VERSION, o5Var.l());
            objectEncoderContext2.add("model", o5Var.i());
            objectEncoderContext2.add("hardware", o5Var.e());
            objectEncoderContext2.add("device", o5Var.c());
            objectEncoderContext2.add("product", o5Var.k());
            objectEncoderContext2.add("osBuild", o5Var.j());
            objectEncoderContext2.add("manufacturer", o5Var.g());
            objectEncoderContext2.add("fingerprint", o5Var.d());
            objectEncoderContext2.add("locale", o5Var.f());
            objectEncoderContext2.add("country", o5Var.b());
            objectEncoderContext2.add("mccMnc", o5Var.h());
            objectEncoderContext2.add("applicationBuild", o5Var.a());
        }
    }

    public static final class b implements ObjectEncoder<bl> {
        public static final b a = new b();

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add("logRequest", ((bl) obj).a());
        }
    }

    public static final class c implements ObjectEncoder<l40> {
        public static final c a = new c();

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
            l40 l40Var = (l40) obj;
            ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
            objectEncoderContext2.add("clientType", l40Var.b());
            objectEncoderContext2.add("androidClientInfo", l40Var.a());
        }
    }

    public static final class d implements ObjectEncoder<iv1> {
        public static final d a = new d();

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
            iv1 iv1Var = (iv1) obj;
            ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
            objectEncoderContext2.add("eventTimeMs", iv1Var.b());
            objectEncoderContext2.add("eventCode", iv1Var.a());
            objectEncoderContext2.add("eventUptimeMs", iv1Var.c());
            objectEncoderContext2.add("sourceExtension", iv1Var.e());
            objectEncoderContext2.add("sourceExtensionJsonProto3", iv1Var.f());
            objectEncoderContext2.add("timezoneOffsetSeconds", iv1Var.g());
            objectEncoderContext2.add("networkConnectionInfo", iv1Var.d());
        }
    }

    public static final class e implements ObjectEncoder<kv1> {
        public static final e a = new e();

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
            kv1 kv1Var = (kv1) obj;
            ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
            objectEncoderContext2.add("requestTimeMs", kv1Var.f());
            objectEncoderContext2.add("requestUptimeMs", kv1Var.g());
            objectEncoderContext2.add("clientInfo", kv1Var.a());
            objectEncoderContext2.add("logSource", kv1Var.c());
            objectEncoderContext2.add("logSourceName", kv1Var.d());
            objectEncoderContext2.add("logEvent", kv1Var.b());
            objectEncoderContext2.add("qosTier", kv1Var.e());
        }
    }

    public static final class f implements ObjectEncoder<l82> {
        public static final f a = new f();

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
            l82 l82Var = (l82) obj;
            ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
            objectEncoderContext2.add("networkType", l82Var.b());
            objectEncoderContext2.add("mobileSubtype", l82Var.a());
        }
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public final void configure(EncoderConfig<?> encoderConfig) {
        b bVar = b.a;
        encoderConfig.registerEncoder(bl.class, bVar);
        encoderConfig.registerEncoder(rg.class, bVar);
        e eVar = e.a;
        encoderConfig.registerEncoder(kv1.class, eVar);
        encoderConfig.registerEncoder(yg.class, eVar);
        c cVar = c.a;
        encoderConfig.registerEncoder(l40.class, cVar);
        encoderConfig.registerEncoder(sg.class, cVar);
        a aVar = a.a;
        encoderConfig.registerEncoder(o5.class, aVar);
        encoderConfig.registerEncoder(og.class, aVar);
        d dVar = d.a;
        encoderConfig.registerEncoder(iv1.class, dVar);
        encoderConfig.registerEncoder(xg.class, dVar);
        f fVar = f.a;
        encoderConfig.registerEncoder(l82.class, fVar);
        encoderConfig.registerEncoder(ah.class, fVar);
    }
}
