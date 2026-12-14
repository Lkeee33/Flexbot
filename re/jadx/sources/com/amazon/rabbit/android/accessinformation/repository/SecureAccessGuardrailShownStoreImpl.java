package com.amazon.rabbit.android.accessinformation.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.preferences.Scope;
import java.util.HashSet;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureAccessGuardrailShownStoreImpl.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0006H\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\fH\u0016R\u001e\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/repository/SecureAccessGuardrailShownStoreImpl;", "Lcom/amazon/rabbit/android/accessinformation/repository/SecureAccessGuardrailShownStore;", "<init>", "()V", "guardrailShownStopIds", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "getDialogWasShown", "", "stopId", "setDialogWasShown", "", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SecureAccessGuardrailShownStoreImpl implements SecureAccessGuardrailShownStore {
    public static final int $stable = 8;
    private final HashSet<String> guardrailShownStopIds = new HashSet<>();

    @Inject
    public SecureAccessGuardrailShownStoreImpl() {
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        this.guardrailShownStopIds.clear();
    }

    @Override // com.amazon.rabbit.android.accessinformation.repository.SecureAccessGuardrailShownStore
    public boolean getDialogWasShown(String stopId) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        return this.guardrailShownStopIds.contains(stopId);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.DEVICE;
    }

    @Override // com.amazon.rabbit.android.accessinformation.repository.SecureAccessGuardrailShownStore
    public void setDialogWasShown(String stopId) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        this.guardrailShownStopIds.add(stopId);
    }
}
