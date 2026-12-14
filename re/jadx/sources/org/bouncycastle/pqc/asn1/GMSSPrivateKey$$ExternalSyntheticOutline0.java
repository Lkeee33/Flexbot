package org.bouncycastle.pqc.asn1;

import android.content.Context;
import android.os.Parcel;
import androidx.browser.trusted.TrustedWebActivityIntentBuilder;
import aws.smithy.kotlin.runtime.http.HttpCall;
import aws.smithy.kotlin.runtime.operation.ExecutionContext;
import com.amazon.geostudiogam.model.InternalServerError;
import com.amazon.geostudiogam.serde.InternalServerErrorDeserializer;
import com.amazon.lastmile.itinerarymodule.NativeItineraryModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.amazon.rabbit.platform.logging.Logger;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.google.androidbrowserhelper.trusted.LauncherActivity$$ExternalSyntheticLambda0;
import com.google.androidbrowserhelper.trusted.TwaLauncher;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.DERSequence;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class GMSSPrivateKey$$ExternalSyntheticOutline0 implements NativeItineraryModulePackage.ModuleFactory, TwaLauncher.FallbackStrategy {
    public static InternalServerError m(ExecutionContext executionContext, HttpCall httpCall, byte[] bArr) {
        return new InternalServerErrorDeserializer().deserialize(executionContext, httpCall, bArr);
    }

    public static String m(StringBuilder sb, List list, char c2) {
        sb.append(list);
        sb.append(c2);
        return sb.toString();
    }

    public static Iterator m(Parcel parcel, List list, int i2) {
        parcel.writeInt(i2);
        parcel.writeInt(list.size());
        return list.iterator();
    }

    public static ASN1EncodableVector m(ASN1EncodableVector aSN1EncodableVector, ASN1EncodableVector aSN1EncodableVector2) {
        aSN1EncodableVector2.add(new DERSequence(aSN1EncodableVector));
        return new ASN1EncodableVector();
    }

    public static void m(String str, String str2, Logger logger, String str3, Throwable th) {
        logger.e(str3, str + ((Object) str2), th);
    }

    @Override // com.amazon.lastmile.itinerarymodule.NativeItineraryModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCheckinPickupModules$lambda$10(reactApplicationContext);
    }

    @Override // com.google.androidbrowserhelper.trusted.TwaLauncher.FallbackStrategy
    public void launch(Context context, TrustedWebActivityIntentBuilder trustedWebActivityIntentBuilder, String str, LauncherActivity$$ExternalSyntheticLambda0 launcherActivity$$ExternalSyntheticLambda0) {
        TwaLauncher.lambda$static$1(context, trustedWebActivityIntentBuilder, str, launcherActivity$$ExternalSyntheticLambda0);
    }
}
