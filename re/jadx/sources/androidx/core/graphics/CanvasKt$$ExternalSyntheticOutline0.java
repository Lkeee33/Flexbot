package androidx.core.graphics;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Canvas;
import androidx.activity.result.ActivityResultCallback;
import aws.sdk.kotlin.services.comprehend.model.InvalidRequestException;
import aws.sdk.kotlin.services.comprehend.serde.InvalidRequestExceptionDeserializer;
import aws.smithy.kotlin.runtime.http.HttpCall;
import aws.smithy.kotlin.runtime.operation.ExecutionContext;
import com.amazon.lastmile.sentinelmodule.NativeSentinelFlowLauncher;
import com.amazon.rabbit.android.react.PioneerSentinelFlowWiring;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.withpersona.sdk2.inquiry.launchers.CustomTabsLauncherModuleKt;
import kotlin.jvm.internal.InlineMarker;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class CanvasKt$$ExternalSyntheticOutline0 implements NativeSentinelFlowLauncher.SentinelResultHandler, ActivityResultCallback {
    public static double m(double d2, double d3, double d4, double d5) {
        return (d4 - (d2 * d3)) / d5;
    }

    public static InvalidRequestException m(ExecutionContext executionContext, HttpCall httpCall, byte[] bArr) {
        new InvalidRequestExceptionDeserializer();
        return InvalidRequestExceptionDeserializer.deserialize2(executionContext, httpCall, bArr);
    }

    public static void m(Canvas canvas, int i2, int i3, int i4) {
        InlineMarker.finallyStart(i2);
        canvas.restoreToCount(i3);
        InlineMarker.finallyEnd(i4);
    }

    public static void m(String str, String str2, String str3, StringBuilder sb, boolean z2) {
        sb.append(z2);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    @Override // com.amazon.lastmile.sentinelmodule.NativeSentinelFlowLauncher.SentinelResultHandler
    public void handleResult(ReactApplicationContext reactApplicationContext, Activity activity, String str, int i2, Intent intent, Promise promise) {
        PioneerSentinelFlowWiring.register$lambda$1(reactApplicationContext, activity, str, i2, intent, promise);
    }

    @Override // androidx.activity.result.ActivityResultCallback
    public void onActivityResult(Object obj) {
        CustomTabsLauncherModuleKt.createCustomTabsLauncher$lambda$0(((Integer) obj).intValue());
    }
}
