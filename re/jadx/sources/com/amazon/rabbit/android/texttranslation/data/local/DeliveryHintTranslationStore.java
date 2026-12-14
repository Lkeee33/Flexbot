package com.amazon.rabbit.android.texttranslation.data.local;

import android.content.Context;
import android.content.SharedPreferences;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: DeliveryHintTranslationStore.kt */
/* JADX INFO: loaded from: classes12.dex */
@Singleton
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0006\u0010\u0014\u001a\u00020\u000bJ\u0006\u0010\u0015\u001a\u00020\u0013J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u000bH\u0002R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/data/local/DeliveryHintTranslationStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "_translationStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "translationStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getTranslationStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "", "shouldShowOriginalNotes", "toggleTranslationPreference", "storeDeliveryHintTranslationPref", "shouldShowOriginalTranslation", "Companion", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeliveryHintTranslationStore implements RabbitPreferences {
    public static final String SHARED_PREF_FILE = "delivery_hints_translation_shared_prefs";
    public static final String SHOW_ORIGINAL_PREF = "show_original_delivery_hints";
    private final MutableStateFlow<Boolean> _translationStateFlow;
    private final SharedPreferences sharedPreferences;
    private final StateFlow<Boolean> translationStateFlow;

    @Inject
    public DeliveryHintTranslationStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.sharedPreferences = context.getSharedPreferences("delivery_hints_translation_shared_prefs", 0);
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf(shouldShowOriginalNotes()));
        this._translationStateFlow = MutableStateFlow;
        this.translationStateFlow = MutableStateFlow;
    }

    private final void storeDeliveryHintTranslationPref(boolean shouldShowOriginalTranslation) {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "sharedPreferences");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("show_original_delivery_hints", shouldShowOriginalTranslation);
        editorEdit.apply();
        this._translationStateFlow.setValue(Boolean.valueOf(shouldShowOriginalTranslation));
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.sharedPreferences);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.STOP;
    }

    public final StateFlow<Boolean> getTranslationStateFlow() {
        return this.translationStateFlow;
    }

    public final boolean shouldShowOriginalNotes() {
        return this.sharedPreferences.getBoolean("show_original_delivery_hints", false);
    }

    public final void toggleTranslationPreference() {
        storeDeliveryHintTranslationPref(!shouldShowOriginalNotes());
    }
}
