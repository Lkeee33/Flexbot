package androidx.compose.foundation;

import android.content.Context;
import android.view.inputmethod.InsertGesture;
import aws.smithy.kotlin.runtime.serde.SdkFieldDescriptor;
import aws.smithy.kotlin.runtime.serde.SdkObjectDescriptor;
import com.amazon.lastmile.sentinelmodule.NativeSentinelModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.amazon.rabbit.platform.presentation.PlatformHelpClient;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.bouncycastle.jcajce.provider.asymmetric.EC;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MarqueeAnimationMode$$ExternalSyntheticOutline0 implements NativeSentinelModulePackage.ModuleFactory {
    public static /* bridge */ /* synthetic */ InsertGesture m(Object obj) {
        return (InsertGesture) obj;
    }

    public static SdkObjectDescriptor.Builder m(SdkFieldDescriptor sdkFieldDescriptor, SdkFieldDescriptor sdkFieldDescriptor2, SdkFieldDescriptor sdkFieldDescriptor3, SdkFieldDescriptor sdkFieldDescriptor4, SdkFieldDescriptor sdkFieldDescriptor5) {
        SdkObjectDescriptor.Builder builder = new SdkObjectDescriptor.Builder();
        builder.field(sdkFieldDescriptor);
        builder.field(sdkFieldDescriptor2);
        builder.field(sdkFieldDescriptor3);
        builder.field(sdkFieldDescriptor4);
        builder.field(sdkFieldDescriptor5);
        return builder;
    }

    public static String m(int i2, int i3, String str, String str2) {
        Intrinsics.checkNotNull(str);
        String strSubstring = str.substring(i2, i3);
        Intrinsics.checkNotNullExpressionValue(strSubstring, str2);
        return strSubstring;
    }

    public static String m(int i2, String str) {
        return (str + i2).toString();
    }

    public static String m(String str, char c2) {
        return str + c2;
    }

    public static String m(KClass kClass, String str) {
        Intrinsics.checkNotNullParameter(kClass, str);
        return String.valueOf(kClass.getSimpleName());
    }

    public static Map m(String str, String str2, String str3, String str4, ConfigurableProvider configurableProvider) {
        configurableProvider.addAlgorithm(str, str2, EC.generalEcAttributes);
        configurableProvider.addAlgorithm(str3, str4, EC.generalEcAttributes);
        return EC.generalEcAttributes;
    }

    public static void m(Context context, int i2, String str, PlatformHelpClient platformHelpClient) {
        String string = context.getString(i2);
        Intrinsics.checkNotNullExpressionValue(string, str);
        platformHelpClient.setTitle(string);
    }

    @Override // com.amazon.lastmile.sentinelmodule.NativeSentinelModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerSentinelModules$lambda$0(reactApplicationContext);
    }
}
