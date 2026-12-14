package org.bouncycastle.pqc.crypto.lms;

import android.os.Parcel;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.colorspace.DoubleFunction;
import aws.smithy.kotlin.runtime.http.HttpCall;
import aws.smithy.kotlin.runtime.operation.ExecutionContext;
import com.amazon.geostudiogam.model.InvalidInputException;
import com.amazon.geostudiogam.serde.InvalidInputExceptionDeserializer;
import com.amazon.lastmile.navigationmodule.NativeNavigationModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.ArrayList;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class LMSigParameters$1$$ExternalSyntheticOutline0 implements DoubleFunction, NativeNavigationModulePackage.ModuleFactory {
    public static int m(Class cls, Parcel parcel, ArrayList arrayList, int i2, int i3) {
        arrayList.add(parcel.readParcelable(cls.getClassLoader()));
        return i2 + i3;
    }

    public static InvalidInputException m(ExecutionContext executionContext, HttpCall httpCall, byte[] bArr) {
        return new InvalidInputExceptionDeserializer().deserialize(executionContext, httpCall, bArr);
    }

    public static String m(String str, String str2, String str3, boolean z2, boolean z3) {
        return str + z2 + str2 + z3 + str3;
    }

    public static void m(LMSigParameters lMSigParameters, LMSigParameters.AnonymousClass1 anonymousClass1, LMSigParameters lMSigParameters2) {
        anonymousClass1.put(Integer.valueOf(lMSigParameters.type), lMSigParameters2);
    }

    @Override // com.amazon.lastmile.navigationmodule.NativeNavigationModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCheckinPickupModules$lambda$11(reactApplicationContext);
    }

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public double invoke(double d2) {
        return ColorSpaces.ExtendedSrgb$lambda$0(d2);
    }
}
