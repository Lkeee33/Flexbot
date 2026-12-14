package com.amazon.meridian.compose.checkbox;

import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda2;
import com.amazon.meridian.compose.tokens.fundamental.MeridianSpacing;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.crypto.lms.LMSigParameters$1$$ExternalSyntheticOutline0;

/* JADX INFO: renamed from: com.amazon.meridian.compose.checkbox.ComposableSingletons$PreviewsKt$lambda-1$1, reason: invalid class name */
/* JADX INFO: compiled from: Previews.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class ComposableSingletons$PreviewsKt$lambda1$1 implements Function2<Composer, Integer, Unit> {
    public static final ComposableSingletons$PreviewsKt$lambda1$1 INSTANCE = new ComposableSingletons$PreviewsKt$lambda1$1();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5$lambda$4$lambda$1$lambda$0(boolean z2) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(boolean z2) {
        return Unit.INSTANCE;
    }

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
            ComposerKt.traceEventStart(1710678326, i2, -1, "com.amazon.meridian.compose.checkbox.ComposableSingletons$PreviewsKt.lambda-1.<anonymous> (Previews.kt:15)");
        }
        Arrangement.HorizontalOrVertical horizontalOrVerticalM1000spacedBy0680j_4 = Arrangement.INSTANCE.m1000spacedBy0680j_4(MeridianSpacing.Spacing300.getDp());
        Modifier.Companion companion = Modifier.INSTANCE;
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1000spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 0);
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
        Function0<ComposeUiNode> constructor = companion2.getConstructor();
        if (composer.getApplier() == null) {
            ComposablesKt.invalidApplier();
        }
        composer.startReusableNode();
        if (composer.getInserting()) {
            composer.createNode(constructor);
        } else {
            composer.useNode();
        }
        Composer composerM5704constructorimpl = Updater.m5704constructorimpl(composer);
        Function2 function2M = IonBufferConfiguration$Builder$$ExternalSyntheticLambda2.m(companion2, composerM5704constructorimpl, measurePolicyColumnMeasurePolicy, composerM5704constructorimpl, currentCompositionLocalMap);
        if (composerM5704constructorimpl.getInserting() || !Intrinsics.areEqual(composerM5704constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            BackEventCompat$$ExternalSyntheticOutline3.m(function2M, currentCompositeKeyHash, composerM5704constructorimpl, currentCompositeKeyHash);
        }
        Updater.m5712setimpl(composerM5704constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
        composer.startReplaceGroup(257187535);
        Iterator it = SetsKt__SetsKt.setOf((Object[]) new Boolean[]{Boolean.TRUE, Boolean.FALSE}).iterator();
        while (it.hasNext()) {
            boolean zBooleanValue = ((Boolean) it.next()).booleanValue();
            composer.startReplaceGroup(257189257);
            Iterator it2 = SetsKt__SetsKt.setOf((Object[]) new Boolean[]{Boolean.FALSE, Boolean.TRUE}).iterator();
            while (it2.hasNext()) {
                boolean zBooleanValue2 = ((Boolean) it2.next()).booleanValue();
                String strM = LMSigParameters$1$$ExternalSyntheticOutline0.m("enabled: ", " checked: ", ", no label below", zBooleanValue, zBooleanValue2);
                composer.startReplaceGroup(-876654829);
                Object objRememberedValue = composer.rememberedValue();
                Composer.Companion companion3 = Composer.INSTANCE;
                if (objRememberedValue == companion3.getEmpty()) {
                    objRememberedValue = new ComposableSingletons$PreviewsKt$lambda1$1$$ExternalSyntheticLambda0();
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                Composer composer2 = composer;
                MeridianCheckboxKt.MeridianCheckbox(zBooleanValue2, (Function1) objRememberedValue, "", null, zBooleanValue, strM, composer2, 432, 8);
                composer2.startReplaceGroup(-876644461);
                Object objRememberedValue2 = composer2.rememberedValue();
                if (objRememberedValue2 == companion3.getEmpty()) {
                    objRememberedValue2 = new ComposableSingletons$PreviewsKt$lambda1$1$$ExternalSyntheticLambda1();
                    composer2.updateRememberedValue(objRememberedValue2);
                }
                composer2.endReplaceGroup();
                MeridianCheckboxKt.MeridianCheckbox(zBooleanValue2, (Function1) objRememberedValue2, "", null, zBooleanValue, null, composer2, 432, 40);
                composer = composer2;
            }
            composer.endReplaceGroup();
        }
        if (AnimatedContentKt$$ExternalSyntheticOutline0.m(composer)) {
            ComposerKt.traceEventEnd();
        }
    }
}
