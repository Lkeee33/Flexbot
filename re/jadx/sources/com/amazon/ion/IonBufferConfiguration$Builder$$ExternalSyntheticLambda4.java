package com.amazon.ion;

import android.app.Activity;
import android.content.Intent;
import com.amazon.lastmile.surveyflowmodule.NativeSurveyFlowLauncher;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class IonBufferConfiguration$Builder$$ExternalSyntheticLambda4 implements IonBufferConfiguration.OversizedSymbolTableHandler, NativeSurveyFlowLauncher.SurveyIntentFactory {
    public static void m(StringBuilder sb, List list, String str, List list2, String str2) {
        sb.append(list);
        sb.append(str);
        sb.append(list2);
        sb.append(str2);
    }

    @Override // com.amazon.lastmile.surveyflowmodule.NativeSurveyFlowLauncher.SurveyIntentFactory
    public Intent createSurveyIntent(Activity activity, String str) {
        return NativeModuleInitializer.registerSurveyModules$lambda$1(activity, str);
    }

    @Override // com.amazon.ion.IonBufferConfiguration.OversizedSymbolTableHandler
    public void onOversizedSymbolTable() {
        IonBufferConfiguration.Builder.lambda$static$2();
    }
}
