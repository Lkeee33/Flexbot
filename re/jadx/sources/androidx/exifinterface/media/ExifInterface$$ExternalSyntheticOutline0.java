package androidx.exifinterface.media;

import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.colorspace.DoubleFunction;
import com.amazon.lastmile.routeassignmentmodule.NativeRouteAssignmentModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.amazon.rabbit.lasthundredyards.models.Stop;
import com.bugsnag.android.performance.Span;
import com.bugsnag.android.performance.internal.SpanProcessor;
import com.bugsnag.android.performance.internal.processing.ForwardingSpanProcessor;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class ExifInterface$$ExternalSyntheticOutline0 implements DoubleFunction, NativeRouteAssignmentModulePackage.ModuleFactory, SpanProcessor {
    public static int m(int i2, int i3, int i4, int i5) {
        return ((i2 * i3) + i4) * i5;
    }

    public static String m(String str, int i2, StringBuilder sb) {
        sb.append(i2);
        sb.append(str);
        return sb.toString();
    }

    public static String m(String str, IOException iOException) {
        return str + iOException;
    }

    public static StringBuilder m(String str, Stop stop, String str2, List list, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(stop);
        sb.append(str2);
        sb.append(list);
        sb.append(str3);
        return sb;
    }

    @Override // com.amazon.lastmile.routeassignmentmodule.NativeRouteAssignmentModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCheckinPickupModules$lambda$15(reactApplicationContext);
    }

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public double invoke(double d2) {
        return ColorSpaces.Bt2020Pq$lambda$1(d2);
    }

    @Override // com.bugsnag.android.performance.internal.SpanProcessor
    public void onEnd(Span span) {
        ForwardingSpanProcessor.discard$lambda$0(span);
    }
}
