package com.amazon.rabbit.android.onroad.core.wayfinding;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda3;
import com.amazon.rabbit.android.data.preferences.SharedPreferencesExtensionsKt;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.conscrypt.OpenSSLProvider$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: WayfindingStoreContext.kt */
/* JADX INFO: loaded from: classes8.dex */
@Singleton
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 92\u00020\u0001:\u00019B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\b\u00107\u001a\u000208H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR7\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00128V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R7\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00128V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u0011\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R7\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00128V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010\u0011\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R7\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00128V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010\u0011\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R7\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00128V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010\u0011\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010\u0017R7\u0010)\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00128V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010\u0011\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\u0017R7\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00128V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010\u0011\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017R$\u00103\u001a\u0002022\u0006\u00101\u001a\u0002028V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u0006:"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/wayfinding/WayfindingStoreContext;", "Lcom/amazon/rabbit/android/onroad/core/wayfinding/WayfindingStore;", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "<set-?>", "", "primaryStopKey", "getPrimaryStopKey", "()Ljava/lang/String;", "setPrimaryStopKey", "(Ljava/lang/String;)V", "primaryStopKey$delegate", "Lkotlin/properties/ReadWriteProperty;", "", "stopKeys", "getStopKeys", "()Ljava/util/Set;", "setStopKeys", "(Ljava/util/Set;)V", "stopKeys$delegate", "substopKeys", "getSubstopKeys", "setSubstopKeys", "substopKeys$delegate", "collectedSubstopKeys", "getCollectedSubstopKeys", "setCollectedSubstopKeys", "collectedSubstopKeys$delegate", "collectedTrIds", "getCollectedTrIds", "setCollectedTrIds", "collectedTrIds$delegate", "finishedSubstopKeys", "getFinishedSubstopKeys", "setFinishedSubstopKeys", "finishedSubstopKeys$delegate", "reattemptableSubstopKeys", "getReattemptableSubstopKeys", "setReattemptableSubstopKeys", "reattemptableSubstopKeys$delegate", "selectedReattemptableSubstopKeys", "getSelectedReattemptableSubstopKeys", "setSelectedReattemptableSubstopKeys", "selectedReattemptableSubstopKeys$delegate", "value", "", WayfindingStoreContext.KEY_IS_SCAN_V2_ENABLED, "()Z", "setScanV2Enabled", "(Z)V", "clear", "", "Companion", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WayfindingStoreContext implements WayfindingStore {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {new MutablePropertyReference1Impl(WayfindingStoreContext.class, "primaryStopKey", "getPrimaryStopKey()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(WayfindingStoreContext.class, "stopKeys", "getStopKeys()Ljava/util/Set;", 0), new MutablePropertyReference1Impl(WayfindingStoreContext.class, "substopKeys", "getSubstopKeys()Ljava/util/Set;", 0), new MutablePropertyReference1Impl(WayfindingStoreContext.class, "collectedSubstopKeys", "getCollectedSubstopKeys()Ljava/util/Set;", 0), new MutablePropertyReference1Impl(WayfindingStoreContext.class, "collectedTrIds", "getCollectedTrIds()Ljava/util/Set;", 0), new MutablePropertyReference1Impl(WayfindingStoreContext.class, "finishedSubstopKeys", "getFinishedSubstopKeys()Ljava/util/Set;", 0), new MutablePropertyReference1Impl(WayfindingStoreContext.class, "reattemptableSubstopKeys", "getReattemptableSubstopKeys()Ljava/util/Set;", 0), new MutablePropertyReference1Impl(WayfindingStoreContext.class, "selectedReattemptableSubstopKeys", "getSelectedReattemptableSubstopKeys()Ljava/util/Set;", 0)};
    private static final Companion Companion = new Companion(null);
    private static final String KEY_IS_SCAN_V2_ENABLED = "isScanV2Enabled";

    /* JADX INFO: renamed from: collectedSubstopKeys$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty collectedSubstopKeys;

    /* JADX INFO: renamed from: collectedTrIds$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty collectedTrIds;

    /* JADX INFO: renamed from: finishedSubstopKeys$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty finishedSubstopKeys;

    /* JADX INFO: renamed from: primaryStopKey$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty primaryStopKey;

    /* JADX INFO: renamed from: reattemptableSubstopKeys$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty reattemptableSubstopKeys;

    /* JADX INFO: renamed from: selectedReattemptableSubstopKeys$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty selectedReattemptableSubstopKeys;
    private final SharedPreferences sharedPreferences;

    /* JADX INFO: renamed from: stopKeys$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty stopKeys;

    /* JADX INFO: renamed from: substopKeys$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty substopKeys;

    /* JADX INFO: compiled from: WayfindingStoreContext.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/wayfinding/WayfindingStoreContext$Companion;", "", "<init>", "()V", "KEY_IS_SCAN_V2_ENABLED", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Inject
    public WayfindingStoreContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("WayfindingStoreContext", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this(sharedPreferences);
    }

    public WayfindingStoreContext(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.sharedPreferences = sharedPreferences;
        this.primaryStopKey = SharedPreferencesExtensionsKt.string$default(sharedPreferences, "primaryStopKey", null, 2, null);
        this.stopKeys = SharedPreferencesExtensionsKt.stringSet$default(sharedPreferences, "stopKeys", null, 2, null);
        this.substopKeys = SharedPreferencesExtensionsKt.stringSet$default(sharedPreferences, "substopKeys", null, 2, null);
        this.collectedSubstopKeys = SharedPreferencesExtensionsKt.stringSet$default(sharedPreferences, "collectedSubstopKeys", null, 2, null);
        this.collectedTrIds = SharedPreferencesExtensionsKt.stringSet$default(sharedPreferences, "collectedTrIds", null, 2, null);
        this.finishedSubstopKeys = SharedPreferencesExtensionsKt.stringSet$default(sharedPreferences, "finishedSubstopKeys", null, 2, null);
        this.reattemptableSubstopKeys = SharedPreferencesExtensionsKt.stringSet$default(sharedPreferences, "reattemptableSubstopKeys", null, 2, null);
        this.selectedReattemptableSubstopKeys = SharedPreferencesExtensionsKt.stringSet$default(sharedPreferences, "selectedReattemptableSubstopKeys", null, 2, null);
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingStore
    public void clear() {
        DefaultGainProvider$$ExternalSyntheticLambda3.m(this.sharedPreferences);
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingStore
    public Set<String> getCollectedSubstopKeys() {
        return (Set) this.collectedSubstopKeys.getValue(this, $$delegatedProperties[3]);
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingStore
    public Set<String> getCollectedTrIds() {
        return (Set) this.collectedTrIds.getValue(this, $$delegatedProperties[4]);
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingStore
    public Set<String> getFinishedSubstopKeys() {
        return (Set) this.finishedSubstopKeys.getValue(this, $$delegatedProperties[5]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingStore
    public String getPrimaryStopKey() {
        return (String) this.primaryStopKey.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingStore
    public Set<String> getReattemptableSubstopKeys() {
        return (Set) this.reattemptableSubstopKeys.getValue(this, $$delegatedProperties[6]);
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingStore
    public Set<String> getSelectedReattemptableSubstopKeys() {
        return (Set) this.selectedReattemptableSubstopKeys.getValue(this, $$delegatedProperties[7]);
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingStore
    public Set<String> getStopKeys() {
        return (Set) this.stopKeys.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingStore
    public Set<String> getSubstopKeys() {
        return (Set) this.substopKeys.getValue(this, $$delegatedProperties[2]);
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingStore
    public boolean isScanV2Enabled() {
        return this.sharedPreferences.getBoolean(KEY_IS_SCAN_V2_ENABLED, false);
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingStore
    public void setCollectedSubstopKeys(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.collectedSubstopKeys.setValue(this, $$delegatedProperties[3], set);
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingStore
    public void setCollectedTrIds(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.collectedTrIds.setValue(this, $$delegatedProperties[4], set);
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingStore
    public void setFinishedSubstopKeys(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.finishedSubstopKeys.setValue(this, $$delegatedProperties[5], set);
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingStore
    public void setPrimaryStopKey(String str) {
        this.primaryStopKey.setValue(this, $$delegatedProperties[0], str);
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingStore
    public void setReattemptableSubstopKeys(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.reattemptableSubstopKeys.setValue(this, $$delegatedProperties[6], set);
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingStore
    public void setScanV2Enabled(boolean z2) {
        OpenSSLProvider$$ExternalSyntheticOutline0.m(this.sharedPreferences, KEY_IS_SCAN_V2_ENABLED, z2);
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingStore
    public void setSelectedReattemptableSubstopKeys(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.selectedReattemptableSubstopKeys.setValue(this, $$delegatedProperties[7], set);
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingStore
    public void setStopKeys(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.stopKeys.setValue(this, $$delegatedProperties[1], set);
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingStore
    public void setSubstopKeys(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.substopKeys.setValue(this, $$delegatedProperties[2], set);
    }
}
