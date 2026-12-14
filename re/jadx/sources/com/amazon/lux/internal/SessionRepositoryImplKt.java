package com.amazon.lux.internal;

import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import com.amazon.lux.api.model.LuxSessionType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionRepositoryImpl.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"toKey", "Landroidx/datastore/preferences/core/Preferences$Key;", "", "Lcom/amazon/lux/api/model/LuxSessionType;", "LuxAndroidMobileAnalytics_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SessionRepositoryImplKt {
    public static final Preferences.Key<String> toKey(LuxSessionType luxSessionType) {
        Intrinsics.checkNotNullParameter(luxSessionType, "<this>");
        return PreferencesKeys.stringKey(luxSessionType.getValue());
    }
}
