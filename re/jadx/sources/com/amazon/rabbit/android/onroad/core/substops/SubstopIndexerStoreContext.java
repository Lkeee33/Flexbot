package com.amazon.rabbit.android.onroad.core.substops;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda3;
import com.amazon.rabbit.android.data.preferences.SharedPreferencesExtensionsKt;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: SubstopIndexerStoreContext.kt */
/* JADX INFO: loaded from: classes8.dex */
@Singleton
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\b\u0010\u001d\u001a\u00020\u001eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR7\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00128V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R7\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00128V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u0011\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/substops/SubstopIndexerStoreContext;", "Lcom/amazon/rabbit/android/onroad/core/substops/SubstopIndexerStore;", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "<set-?>", "", "primaryStopKey", "getPrimaryStopKey", "()Ljava/lang/String;", "setPrimaryStopKey", "(Ljava/lang/String;)V", "primaryStopKey$delegate", "Lkotlin/properties/ReadWriteProperty;", "", "primaryStopSubstopKeys", "getPrimaryStopSubstopKeys", "()Ljava/util/Set;", "setPrimaryStopSubstopKeys", "(Ljava/util/Set;)V", "primaryStopSubstopKeys$delegate", "manuallyGroupedSubstopKeys", "getManuallyGroupedSubstopKeys", "setManuallyGroupedSubstopKeys", "manuallyGroupedSubstopKeys$delegate", "clear", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SubstopIndexerStoreContext implements SubstopIndexerStore {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {new MutablePropertyReference1Impl(SubstopIndexerStoreContext.class, "primaryStopKey", "getPrimaryStopKey()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(SubstopIndexerStoreContext.class, "primaryStopSubstopKeys", "getPrimaryStopSubstopKeys()Ljava/util/Set;", 0), new MutablePropertyReference1Impl(SubstopIndexerStoreContext.class, "manuallyGroupedSubstopKeys", "getManuallyGroupedSubstopKeys()Ljava/util/Set;", 0)};

    /* JADX INFO: renamed from: manuallyGroupedSubstopKeys$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty manuallyGroupedSubstopKeys;

    /* JADX INFO: renamed from: primaryStopKey$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty primaryStopKey;

    /* JADX INFO: renamed from: primaryStopSubstopKeys$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty primaryStopSubstopKeys;
    private final SharedPreferences sharedPreferences;

    /* JADX WARN: Illegal instructions before constructor call */
    @Inject
    public SubstopIndexerStoreContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("SubstopIndexerStoreContext", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this(sharedPreferences);
    }

    public SubstopIndexerStoreContext(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.sharedPreferences = sharedPreferences;
        this.primaryStopKey = SharedPreferencesExtensionsKt.string$default(sharedPreferences, "primaryStopKey", null, 2, null);
        this.primaryStopSubstopKeys = SharedPreferencesExtensionsKt.stringSet$default(sharedPreferences, "primaryStopSubstopKeys", null, 2, null);
        this.manuallyGroupedSubstopKeys = SharedPreferencesExtensionsKt.stringSet$default(sharedPreferences, "manuallyGroupedSubstopKeys", null, 2, null);
    }

    @Override // com.amazon.rabbit.android.onroad.core.substops.SubstopIndexerStore
    public void clear() {
        DefaultGainProvider$$ExternalSyntheticLambda3.m(this.sharedPreferences);
    }

    @Override // com.amazon.rabbit.android.onroad.core.substops.SubstopIndexerStore
    public Set<String> getManuallyGroupedSubstopKeys() {
        return (Set) this.manuallyGroupedSubstopKeys.getValue(this, $$delegatedProperties[2]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amazon.rabbit.android.onroad.core.substops.SubstopIndexerStore
    public String getPrimaryStopKey() {
        return (String) this.primaryStopKey.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.amazon.rabbit.android.onroad.core.substops.SubstopIndexerStore
    public Set<String> getPrimaryStopSubstopKeys() {
        return (Set) this.primaryStopSubstopKeys.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.amazon.rabbit.android.onroad.core.substops.SubstopIndexerStore
    public void setManuallyGroupedSubstopKeys(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.manuallyGroupedSubstopKeys.setValue(this, $$delegatedProperties[2], set);
    }

    @Override // com.amazon.rabbit.android.onroad.core.substops.SubstopIndexerStore
    public void setPrimaryStopKey(String str) {
        this.primaryStopKey.setValue(this, $$delegatedProperties[0], str);
    }

    @Override // com.amazon.rabbit.android.onroad.core.substops.SubstopIndexerStore
    public void setPrimaryStopSubstopKeys(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.primaryStopSubstopKeys.setValue(this, $$delegatedProperties[1], set);
    }
}
