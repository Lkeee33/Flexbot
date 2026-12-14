package org.bouncycastle.asn1.cms;

import android.os.Bundle;
import androidx.fragment.app.FragmentResultListener;
import com.amazon.lastmile.auth.NativeAuthPackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.ParametersParser;
import com.google.crypto.tink.internal.ProtoParametersSerialization;
import com.google.crypto.tink.internal.Serialization;
import com.google.crypto.tink.mac.HmacProtoSerialization;
import com.withpersona.sdk2.inquiry.permissions.permissionRequest.PermissionsHelper;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Sequence;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes20.dex */
public final /* synthetic */ class CCMParameters$$ExternalSyntheticOutline0 implements NativeAuthPackage.ModuleFactory, ParametersParser.ParametersParsingFunction, FragmentResultListener {
    public static int m(int i2, ASN1Sequence aSN1Sequence) {
        return ASN1Integer.getInstance(aSN1Sequence.getObjectAt(i2)).intValueExact();
    }

    public static StringBuilder m(long j2, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j2);
        sb.append(str2);
        return sb;
    }

    public static Iterator m(Iterable iterable, String str, Function1 function1, String str2) {
        Intrinsics.checkNotNullParameter(iterable, str);
        Intrinsics.checkNotNullParameter(function1, str2);
        return iterable.iterator();
    }

    @Override // com.amazon.lastmile.auth.NativeAuthPackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCoreModules$lambda$0(reactApplicationContext);
    }

    @Override // androidx.fragment.app.FragmentResultListener
    public void onFragmentResult(String str, Bundle bundle) {
        PermissionsHelper.registerResultListener$lambda$0(str, bundle);
    }

    @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
    public Parameters parseParameters(Serialization serialization) {
        return HmacProtoSerialization.parseParameters((ProtoParametersSerialization) serialization);
    }
}
