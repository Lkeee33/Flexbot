package com.amazon.meridian.compose.masthead;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.amazon.meridian.compose.icon.MeridianIconDetails;
import com.amazon.meridian.compose.icon.MeridianIconKt;
import com.amazon.meridian.compose.tokens.fundamental.MeridianIcon;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.amazon.meridian.compose.masthead.ComposableSingletons$PreviewsKt$lambda-1$1, reason: invalid class name */
/* JADX INFO: compiled from: Previews.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class ComposableSingletons$PreviewsKt$lambda1$1 implements Function3<MeridianMasthead.Size, Composer, Integer, Unit> {
    public static final ComposableSingletons$PreviewsKt$lambda1$1 INSTANCE = new ComposableSingletons$PreviewsKt$lambda1$1();

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(MeridianMasthead.Size size, Composer composer, Integer num) {
        invoke(size, composer, num.intValue());
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void invoke(MeridianMasthead.Size it, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((i2 & 6) == 0) {
            i3 = (composer.changed(it) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(478485664, i3, -1, "com.amazon.meridian.compose.masthead.ComposableSingletons$PreviewsKt.lambda-1.<anonymous> (Previews.kt:38)");
        }
        MeridianIconDetails meridianIconDetails = MeridianIconKt.toMeridianIconDetails(MeridianIcon.Bell, composer, 6);
        composer.startReplaceGroup(-85128796);
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.INSTANCE;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = new ComposableSingletons$PreviewsKt$lambda1$1$$ExternalSyntheticLambda0();
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        MeridianMasthead.MeridianMastheadIcon meridianMastheadIcon = new MeridianMasthead.MeridianMastheadIcon(null, meridianIconDetails, (Function0) objRememberedValue);
        MeridianIconDetails meridianIconDetails2 = MeridianIconKt.toMeridianIconDetails(MeridianIcon.Search, composer, 6);
        composer.startReplaceGroup(-85121564);
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = new ComposableSingletons$PreviewsKt$lambda1$1$$ExternalSyntheticLambda1();
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new MeridianMasthead.MeridianMastheadIcon[]{meridianMastheadIcon, new MeridianMasthead.MeridianMastheadIcon(null, meridianIconDetails2, (Function0) objRememberedValue2)});
        MeridianIconDetails meridianIconDetails3 = MeridianIconKt.toMeridianIconDetails(MeridianIcon.Menu, composer, 6);
        composer.startReplaceGroup(-85112732);
        Object objRememberedValue3 = composer.rememberedValue();
        if (objRememberedValue3 == companion.getEmpty()) {
            objRememberedValue3 = new ComposableSingletons$PreviewsKt$lambda1$1$$ExternalSyntheticLambda2();
            composer.updateRememberedValue(objRememberedValue3);
        }
        composer.endReplaceGroup();
        MeridianMasthead.MeridianMastheadIcon meridianMastheadIcon2 = new MeridianMasthead.MeridianMastheadIcon(null, meridianIconDetails3, (Function0) objRememberedValue3);
        MeridianIconDetails meridianIconDetails4 = MeridianIconKt.toMeridianIconDetails(MeridianIcon.ChevronLeftLarge, composer, 6);
        composer.startReplaceGroup(-85105180);
        Object objRememberedValue4 = composer.rememberedValue();
        if (objRememberedValue4 == companion.getEmpty()) {
            objRememberedValue4 = new ComposableSingletons$PreviewsKt$lambda1$1$$ExternalSyntheticLambda3();
            composer.updateRememberedValue(objRememberedValue4);
        }
        composer.endReplaceGroup();
        MeridianMastheadKt.MeridianMasthead(null, listListOf, CollectionsKt__CollectionsKt.listOf((Object[]) new MeridianMasthead.MeridianMastheadIcon[]{meridianMastheadIcon2, new MeridianMasthead.MeridianMastheadIcon(null, meridianIconDetails4, (Function0) objRememberedValue4)}), it, TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Title ", it.name()), null, composer, (i3 << 9) & 7168, 33);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
