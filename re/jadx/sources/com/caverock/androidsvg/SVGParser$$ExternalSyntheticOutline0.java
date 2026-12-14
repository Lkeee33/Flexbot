package com.caverock.androidsvg;

import com.amazon.lastmile.feedbackmodule.NativeDeviceFeedbackModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.Map;
import org.xml.sax.Attributes;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes27.dex */
public final /* synthetic */ class SVGParser$$ExternalSyntheticOutline0 implements NativeDeviceFeedbackModulePackage.ModuleFactory {
    public static int m(Attributes attributes, int i2) {
        return SVGParser.SVGAttr.fromString(attributes.getLocalName(i2)).ordinal();
    }

    public static String m(StringBuilder sb, String str, StringBuilder sb2, String str2) {
        sb.append(str);
        sb2.append(sb.toString());
        sb2.append(str2);
        return sb2.toString();
    }

    public static void m(StringBuilder sb, String str, String str2, Map map, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(map);
        sb.append(str3);
    }

    @Override // com.amazon.lastmile.feedbackmodule.NativeDeviceFeedbackModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCheckinPickupModules$lambda$7(reactApplicationContext);
    }
}
