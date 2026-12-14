package com.amazon.meridian.compose.sidemenu;

import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import androidx.camera.video.Recorder$RecordingRecord$$ExternalSyntheticOutline0;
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
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.amazon.meridian.compose.sidemenu.ComposableSingletons$PreviewsKt$lambda-1$1, reason: invalid class name */
/* JADX INFO: compiled from: Previews.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class ComposableSingletons$PreviewsKt$lambda1$1 implements Function2<Composer, Integer, Unit> {
    public static final ComposableSingletons$PreviewsKt$lambda1$1 INSTANCE = new ComposableSingletons$PreviewsKt$lambda1$1();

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
            ComposerKt.traceEventStart(1545314141, i2, -1, "com.amazon.meridian.compose.sidemenu.ComposableSingletons$PreviewsKt.lambda-1.<anonymous> (Previews.kt:15)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
        composer.startReplaceGroup(1284407456);
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new Boolean[]{Boolean.TRUE, Boolean.FALSE}).iterator();
        while (it.hasNext()) {
            boolean zBooleanValue = ((Boolean) it.next()).booleanValue();
            composer.startReplaceGroup(1284409240);
            Iterator it2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Boolean[]{Boolean.TRUE, Boolean.FALSE}).iterator();
            while (it2.hasNext()) {
                boolean zBooleanValue2 = ((Boolean) it2.next()).booleanValue();
                String strM = Recorder$RecordingRecord$$ExternalSyntheticOutline0.m("selected = ", ", pressed = ", zBooleanValue, zBooleanValue2);
                composer.startReplaceGroup(-326334080);
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new ComposableSingletons$PreviewsKt$lambda1$1$$ExternalSyntheticLambda0();
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                MeridianSideMenuItemKt.MeridianSideMenuItem(strM, (Function0) objRememberedValue, null, null, zBooleanValue, zBooleanValue2, false, composer, 1572912, 12);
            }
            composer.endReplaceGroup();
        }
        if (AnimatedContentKt$$ExternalSyntheticOutline0.m(composer)) {
            ComposerKt.traceEventEnd();
        }
    }
}
