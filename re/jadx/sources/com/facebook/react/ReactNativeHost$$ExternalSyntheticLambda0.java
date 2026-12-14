package com.facebook.react;

import androidx.compose.ui.graphics.vector.PathBuilder;
import com.amazon.lastmile.app.platform.scope.ondutysession.InjectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent;
import com.amazon.rabbit.android.flavor.AppFlavor;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerProvider;
import com.google.android.gms.internal.clearcut.zzbn;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ReactNativeHost$$ExternalSyntheticLambda0 implements UIManagerProvider {
    public static int m(int i2, int i3, int i4, int i5) {
        return zzbn.zzt(i2) + i3 + i4 + i5;
    }

    public static AppFlavor m(InjectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent injectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent) {
        return injectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent.getParentComponent().getParentComponent().getFlavor();
    }

    public static String m(int i2, String str, String str2, String str3, String str4) {
        return str + i2 + str2 + str3 + str4;
    }

    public static List m(PathBuilder pathBuilder, float f2, float f3, float f4, float f5) {
        pathBuilder.lineTo(f2, f3);
        pathBuilder.lineTo(f4, f5);
        pathBuilder.close();
        return pathBuilder.getNodes();
    }

    @Override // com.facebook.react.bridge.UIManagerProvider
    public UIManager createUIManager(ReactApplicationContext reactApplicationContext) {
        return ReactNativeHost.lambda$getUIManagerProvider$0(reactApplicationContext);
    }
}
