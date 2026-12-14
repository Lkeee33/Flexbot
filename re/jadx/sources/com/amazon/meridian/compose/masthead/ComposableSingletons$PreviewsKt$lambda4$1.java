package com.amazon.meridian.compose.masthead;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.amazon.meridian.compose.icon.MeridianIconDetails;
import com.amazon.meridian.compose.icon.MeridianIconKt;
import com.amazon.meridian.compose.tokens.fundamental.MeridianIcon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.amazon.meridian.compose.masthead.ComposableSingletons$PreviewsKt$lambda-4$1, reason: invalid class name */
/* JADX INFO: compiled from: Previews.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class ComposableSingletons$PreviewsKt$lambda4$1 implements Function3<MeridianMasthead.Size, Composer, Integer, Unit> {
    public static final ComposableSingletons$PreviewsKt$lambda4$1 INSTANCE = new ComposableSingletons$PreviewsKt$lambda4$1();

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(MeridianMasthead.Size size, Composer composer, Integer num) {
        invoke(size, composer, num.intValue());
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void invoke(MeridianMasthead.Size it, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(it, "it");
        if ((i2 & 6) == 0) {
            i2 |= composer.changed(it) ? 4 : 2;
        }
        if ((i2 & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(704388664, i2, -1, "com.amazon.meridian.compose.masthead.ComposableSingletons$PreviewsKt.lambda-4.<anonymous> (Previews.kt:114)");
        }
        MeridianIconDetails meridianIconDetails = MeridianIconKt.toMeridianIconDetails(MeridianIcon.Bell, composer, 6);
        composer.startReplaceGroup(142634471);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new ComposableSingletons$PreviewsKt$lambda4$1$$ExternalSyntheticLambda0();
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        MeridianMastheadKt.MeridianMasthead(null, CollectionsKt__CollectionsJVMKt.listOf(new MeridianMasthead.MeridianMastheadIcon(null, meridianIconDetails, (Function0) objRememberedValue)), null, it, TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Title ", it.name()), null, composer, (i2 << 9) & 7168, 37);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
