package com.amazon.meridian.compose.sidemenu;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.amazon.meridian.compose.sidemenu.ComposableSingletons$PreviewsKt$lambda-2$1, reason: invalid class name */
/* JADX INFO: compiled from: Previews.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class ComposableSingletons$PreviewsKt$lambda2$1 implements Function2<Composer, Integer, Unit> {
    public static final ComposableSingletons$PreviewsKt$lambda2$1 INSTANCE = new ComposableSingletons$PreviewsKt$lambda2$1();

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void invoke(Composer composer, int i2) {
        if ((i2 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1415776323, i2, -1, "com.amazon.meridian.compose.sidemenu.ComposableSingletons$PreviewsKt.lambda-2.<anonymous> (Previews.kt:53)");
        }
        composer.startReplaceGroup(-1247235068);
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.INSTANCE;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = new ComposableSingletons$PreviewsKt$lambda2$1$$ExternalSyntheticLambda0();
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        MeridianSideMenuItemKt.MeridianSideMenuItem("item 0", (Function0) objRememberedValue, null, null, true, composer, 24630, 12);
        composer.startReplaceGroup(-1247229820);
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = new ComposableSingletons$PreviewsKt$lambda2$1$$ExternalSyntheticLambda1();
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        MeridianSideMenuItemKt.MeridianSideMenuItem("item 1", (Function0) objRememberedValue2, null, null, false, composer, 54, 28);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
