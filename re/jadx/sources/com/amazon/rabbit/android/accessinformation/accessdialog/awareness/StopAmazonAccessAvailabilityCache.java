package com.amazon.rabbit.android.accessinformation.accessdialog.awareness;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.accessinformation.api.repository.SecureAccessPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.util.IterableExtensionsKt;
import com.amazon.rabbitjj.locationProvider.LocationFusionMetricConstants;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopAmazonAccessAvailabilityCache.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\fJ\u0014\u0010\r\u001a\u00020\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\fJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\nH\u0016R2\u0010\u0004\u001a&\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0012\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/awareness/StopAmazonAccessAvailabilityCache;", "Lcom/amazon/rabbit/android/accessinformation/api/repository/SecureAccessPreferences;", "<init>", "()V", "hasAmazonAccess", "", "", "kotlin.jvm.PlatformType", "", "updateHasAmazonAccess", "", LocationFusionMetricConstants.KEY_SUBSTOP_IDS, "", "getHasAmazonAccess", "", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StopAmazonAccessAvailabilityCache implements SecureAccessPreferences {
    public static final int $stable = 8;
    private final Set<String> hasAmazonAccess = Collections.synchronizedSet(new LinkedHashSet());

    @Inject
    public StopAmazonAccessAvailabilityCache() {
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        Set<String> hasAmazonAccess = this.hasAmazonAccess;
        Intrinsics.checkNotNullExpressionValue(hasAmazonAccess, "hasAmazonAccess");
        synchronized (hasAmazonAccess) {
            this.hasAmazonAccess.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final boolean getHasAmazonAccess(List<String> substopIds) {
        boolean zContainsAny;
        Intrinsics.checkNotNullParameter(substopIds, "substopIds");
        Set<String> hasAmazonAccess = this.hasAmazonAccess;
        Intrinsics.checkNotNullExpressionValue(hasAmazonAccess, "hasAmazonAccess");
        synchronized (hasAmazonAccess) {
            Set<String> hasAmazonAccess2 = this.hasAmazonAccess;
            Intrinsics.checkNotNullExpressionValue(hasAmazonAccess2, "hasAmazonAccess");
            zContainsAny = IterableExtensionsKt.containsAny(hasAmazonAccess2, substopIds);
        }
        return zContainsAny;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.CURRENT_STOP;
    }

    public final void updateHasAmazonAccess(List<String> substopIds) {
        Intrinsics.checkNotNullParameter(substopIds, "substopIds");
        Set<String> hasAmazonAccess = this.hasAmazonAccess;
        Intrinsics.checkNotNullExpressionValue(hasAmazonAccess, "hasAmazonAccess");
        synchronized (hasAmazonAccess) {
            this.hasAmazonAccess.addAll(substopIds);
        }
    }
}
