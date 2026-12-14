package com.amazon.identity.auth.device.token;

import com.amazon.lastmile.schedulingmodule.NativeSchedulingModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.proto.AtProtobuf;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class j$a$$ExternalSyntheticOutline1 implements NativeSchedulingModulePackage.ModuleFactory {
    public static FieldDescriptor m(AtProtobuf atProtobuf, FieldDescriptor.Builder builder) {
        builder.withProperty(new AtProtobuf.ProtobufImpl(atProtobuf.tag, atProtobuf.intEncoding));
        return builder.build();
    }

    public static String m(int i2, String str) {
        return str + i2;
    }

    public static String m(IllegalArgumentException illegalArgumentException, StringBuilder sb) {
        sb.append(illegalArgumentException.getMessage());
        return sb.toString();
    }

    public static String m(String str, String str2, List list) {
        return str + list + str2;
    }

    @Override // com.amazon.lastmile.schedulingmodule.NativeSchedulingModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCheckinPickupModules$lambda$19(reactApplicationContext);
    }
}
