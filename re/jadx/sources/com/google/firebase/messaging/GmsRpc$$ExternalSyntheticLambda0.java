package com.google.firebase.messaging;

import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import com.amazon.bivis.middleware.utils.Logger;
import com.amazon.rabbitmessagebroker.Provider;
import com.google.android.gms.internal.mlkit_vision_text_common.zzct;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.encoders.FieldDescriptor;
import com.nimbusds.jose.shaded.gson.internal.ConstructorConstructor;
import com.nimbusds.jose.shaded.gson.internal.ObjectConstructor;
import java.io.IOException;
import java.lang.invoke.MethodHandles;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes14.dex */
public final /* synthetic */ class GmsRpc$$ExternalSyntheticLambda0 implements Provider, Continuation, ObjectConstructor {
    public static FieldDescriptor m(zzct zzctVar, FieldDescriptor.Builder builder) {
        builder.withProperty(zzctVar.zzb());
        return builder.build();
    }

    public static void m(String str, Logger logger, String str2, String str3) {
        Class<?> clsLookupClass = MethodHandles.lookup().lookupClass();
        Intrinsics.checkNotNullExpressionValue(clsLookupClass, str);
        Log.w(str3, logger.format(clsLookupClass, str2));
    }

    @Override // com.nimbusds.jose.shaded.gson.internal.ObjectConstructor
    public Object construct() {
        return ConstructorConstructor.lambda$newMapConstructor$15();
    }

    @Override // com.amazon.rabbitmessagebroker.Provider
    public Object get() {
        return Long.valueOf(SystemClock.elapsedRealtime());
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) throws IOException {
        Bundle bundle = (Bundle) task.getResult$1();
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            throw new IOException("INSTANCE_ID_RESET");
        }
        if (string3 != null) {
            throw new IOException(string3);
        }
        Log.w(Constants.TAG, "Unexpected response: " + bundle, new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }
}
