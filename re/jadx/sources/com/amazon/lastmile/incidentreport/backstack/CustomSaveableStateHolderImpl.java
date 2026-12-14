package com.amazon.lastmile.incidentreport.backstack;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.runtime.saveable.SaveableStateRegistryKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverScope;
import com.google.crypto.tink.mac.AesCmacKeyManager$$ExternalSyntheticLambda0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import software.amazon.app.platform.presenter.BaseModel;
import software.amazon.app.platform.presenter.molecule.ReturningCompositionLocalProviderKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: ReturningSaveableStateHolder.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000 \"2\u00020\u0001:\u0001\"B1\u0012(\b\u0002\u0010\u0002\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u00050\u0003¢\u0006\u0004\b\b\u0010\tJ2\u0010\u0014\u001a\u0002H\u0015\"\b\b\u0000\u0010\u0015*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00042\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u0002H\u00150\u0019¢\u0006\u0002\b\u001aH\u0017¢\u0006\u0002\u0010\u001bJ*\u0010\u001c\u001a$\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0005\u0018\u00010\u0003H\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u0004H\u0016J<\u0010\u001f\u001a\u00020\u001e*\u00020\u000b2&\u0010 \u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u00050\u00032\u0006\u0010\u0017\u001a\u00020\u0004H\u0002J5\u0010!\u001a\u0002H\u0015\"\b\b\u0000\u0010\u0015*\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u0002H\u00150\u0019¢\u0006\u0002\b\u001aH\u0083\b¢\u0006\u0002\u0010\u001bR.\u0010\u0002\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/amazon/lastmile/incidentreport/backstack/CustomSaveableStateHolderImpl;", "Lcom/amazon/lastmile/incidentreport/backstack/ReturningSaveableStateHolder;", "savedStates", "", "", "", "", "", "<init>", "(Ljava/util/Map;)V", "registries", "Landroidx/compose/runtime/saveable/SaveableStateRegistry;", "parentSaveableStateRegistry", "getParentSaveableStateRegistry", "()Landroidx/compose/runtime/saveable/SaveableStateRegistry;", "setParentSaveableStateRegistry", "(Landroidx/compose/runtime/saveable/SaveableStateRegistry;)V", "canBeSaved", "Lkotlin/Function1;", "", "SaveableStateProvider", "ModelT", "Lsoftware/amazon/app/platform/presenter/BaseModel;", "key", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)Lsoftware/amazon/app/platform/presenter/BaseModel;", "saveAll", "removeState", "", "saveTo", "map", "returningReusableContent", "Companion", "common-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CustomSaveableStateHolderImpl implements ReturningSaveableStateHolder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Saver<CustomSaveableStateHolderImpl, ?> Saver = SaverKt.Saver(new CustomSaveableStateHolderImpl$$ExternalSyntheticLambda2(), new CustomSaveableStateHolderImpl$$ExternalSyntheticLambda3());
    private final Function1<Object, Boolean> canBeSaved;
    private SaveableStateRegistry parentSaveableStateRegistry;
    private final Map<Object, SaveableStateRegistry> registries;
    private final Map<Object, Map<String, List<Object>>> savedStates;

    /* JADX INFO: compiled from: ReturningSaveableStateHolder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u0006\u0012\u0002\b\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amazon/lastmile/incidentreport/backstack/CustomSaveableStateHolderImpl$Companion;", "", "<init>", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Lcom/amazon/lastmile/incidentreport/backstack/CustomSaveableStateHolderImpl;", "getSaver", "()Landroidx/compose/runtime/saveable/Saver;", "common-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Saver<CustomSaveableStateHolderImpl, ?> getSaver() {
            return CustomSaveableStateHolderImpl.Saver;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CustomSaveableStateHolderImpl() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public CustomSaveableStateHolderImpl(Map<Object, Map<String, List<Object>>> savedStates) {
        Intrinsics.checkNotNullParameter(savedStates, "savedStates");
        this.savedStates = savedStates;
        this.registries = new LinkedHashMap();
        this.canBeSaved = new Function1() { // from class: com.amazon.lastmile.incidentreport.backstack.CustomSaveableStateHolderImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CustomSaveableStateHolderImpl.canBeSaved$lambda$0(this.f$0, obj));
            }
        };
    }

    public /* synthetic */ CustomSaveableStateHolderImpl(Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new LinkedHashMap() : map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult SaveableStateProvider$lambda$0$1$0(final CustomSaveableStateHolderImpl customSaveableStateHolderImpl, final Object obj, final SaveableStateRegistry saveableStateRegistry, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        if (customSaveableStateHolderImpl.registries.containsKey(obj)) {
            throw new IllegalArgumentException(AesCmacKeyManager$$ExternalSyntheticLambda0.m(obj, "Key ", " was used multiple times ").toString());
        }
        customSaveableStateHolderImpl.savedStates.remove(obj);
        customSaveableStateHolderImpl.registries.put(obj, saveableStateRegistry);
        return new DisposableEffectResult() { // from class: com.amazon.lastmile.incidentreport.backstack.CustomSaveableStateHolderImpl$SaveableStateProvider$lambda$0$1$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                Object objRemove = this.this$0.registries.remove(obj);
                SaveableStateRegistry saveableStateRegistry2 = saveableStateRegistry;
                if (objRemove == saveableStateRegistry2) {
                    CustomSaveableStateHolderImpl customSaveableStateHolderImpl2 = this.this$0;
                    customSaveableStateHolderImpl2.saveTo(saveableStateRegistry2, customSaveableStateHolderImpl2.savedStates, obj);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map Saver$lambda$0(SaverScope Saver2, CustomSaveableStateHolderImpl it) {
        Intrinsics.checkNotNullParameter(Saver2, "$this$Saver");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.saveAll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CustomSaveableStateHolderImpl Saver$lambda$1(Map it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new CustomSaveableStateHolderImpl(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean canBeSaved$lambda$0(CustomSaveableStateHolderImpl customSaveableStateHolderImpl, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SaveableStateRegistry saveableStateRegistry = customSaveableStateHolderImpl.parentSaveableStateRegistry;
        if (saveableStateRegistry != null) {
            return saveableStateRegistry.canBeSaved(it);
        }
        return true;
    }

    @Composable
    private final <ModelT extends BaseModel> ModelT returningReusableContent(Object obj, Function2<? super Composer, ? super Integer, ? extends ModelT> function2, Composer composer, int i2) {
        composer.startReusableGroup(207, obj);
        ModelT modeltInvoke = function2.invoke(composer, Integer.valueOf((i2 >> 3) & 14));
        composer.endReusableGroup();
        if (modeltInvoke != null) {
            return modeltInvoke;
        }
        Intrinsics.throwUninitializedPropertyAccessException("result");
        return null;
    }

    private final Map<Object, Map<String, List<Object>>> saveAll() {
        Map<Object, Map<String, List<Object>>> map = this.savedStates;
        for (Map.Entry<Object, SaveableStateRegistry> entry : this.registries.entrySet()) {
            saveTo(entry.getValue(), map, entry.getKey());
        }
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveTo(SaveableStateRegistry saveableStateRegistry, Map<Object, Map<String, List<Object>>> map, Object obj) {
        Map<String, List<Object>> mapPerformSave = saveableStateRegistry.performSave();
        if (mapPerformSave.isEmpty()) {
            map.remove(obj);
        } else {
            map.put(obj, mapPerformSave);
        }
    }

    @Override // com.amazon.lastmile.incidentreport.backstack.ReturningSaveableStateHolder
    @Composable
    public <ModelT extends BaseModel> ModelT SaveableStateProvider(final Object key, Function2<? super Composer, ? super Integer, ? extends ModelT> content, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(content, "content");
        composer.startReplaceGroup(-26389513);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-26389513, i2, -1, "com.amazon.lastmile.incidentreport.backstack.CustomSaveableStateHolderImpl.SaveableStateProvider (ReturningSaveableStateHolder.kt:82)");
        }
        composer.startReusableGroup(207, key);
        composer.startReplaceGroup(-1377966874);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1377966874, 0, -1, "com.amazon.lastmile.incidentreport.backstack.CustomSaveableStateHolderImpl.SaveableStateProvider.<anonymous> (ReturningSaveableStateHolder.kt:84)");
        }
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.INSTANCE;
        if (objRememberedValue == companion.getEmpty()) {
            if (!this.canBeSaved.invoke(key).booleanValue()) {
                throw new IllegalArgumentException(AesCmacKeyManager$$ExternalSyntheticLambda0.m(key, "Type of the key ", " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
            }
            objRememberedValue = SaveableStateRegistryKt.SaveableStateRegistry(this.savedStates.get(key), this.canBeSaved);
            composer.updateRememberedValue(objRememberedValue);
        }
        final SaveableStateRegistry saveableStateRegistry = (SaveableStateRegistry) objRememberedValue;
        ModelT modelt = (ModelT) ReturningCompositionLocalProviderKt.returningCompositionLocalProvider(new ProvidedValue[]{SaveableStateRegistryKt.getLocalSaveableStateRegistry().provides(saveableStateRegistry)}, content, composer, (i2 & 112) | ProvidedValue.$stable);
        Unit unit = Unit.INSTANCE;
        boolean zChangedInstance = composer.changedInstance(this) | composer.changedInstance(key) | composer.changedInstance(saveableStateRegistry);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = new Function1() { // from class: com.amazon.lastmile.incidentreport.backstack.CustomSaveableStateHolderImpl$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CustomSaveableStateHolderImpl.SaveableStateProvider$lambda$0$1$0(this.f$0, key, saveableStateRegistry, (DisposableEffectScope) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        EffectsKt.DisposableEffect(unit, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue2, composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        composer.endReusableGroup();
        if (modelt == null) {
            Intrinsics.throwUninitializedPropertyAccessException("result");
            modelt = null;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return modelt;
    }

    public final SaveableStateRegistry getParentSaveableStateRegistry() {
        return this.parentSaveableStateRegistry;
    }

    @Override // com.amazon.lastmile.incidentreport.backstack.ReturningSaveableStateHolder
    public void removeState(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.registries.remove(key) == null) {
            this.savedStates.remove(key);
        }
    }

    public final void setParentSaveableStateRegistry(SaveableStateRegistry saveableStateRegistry) {
        this.parentSaveableStateRegistry = saveableStateRegistry;
    }
}
