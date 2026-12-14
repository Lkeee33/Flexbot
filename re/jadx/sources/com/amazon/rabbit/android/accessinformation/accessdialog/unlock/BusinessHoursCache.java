package com.amazon.rabbit.android.accessinformation.accessdialog.unlock;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lastmile.itinerary.models.Day;
import com.amazon.rabbit.android.accessinformation.api.repository.SecureAccessPreferences;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.data.preferences.Scope;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BusinessHoursCache.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00062\u001a\u0010\u000f\u001a\u0016\u0012\b\u0012\u00060\bj\u0002`\t\u0012\u0004\u0012\u00020\n0\u0007j\u0002`\u000bJ&\u0010\u0010\u001a\u001a\u0012\b\u0012\u00060\bj\u0002`\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007j\u0004\u0018\u0001`\u000b2\u0006\u0010\u000e\u001a\u00020\u0006J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\rH\u0016R.\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0018\u0012\u0016\u0012\b\u0012\u00060\bj\u0002`\t\u0012\u0004\u0012\u00020\n0\u0007j\u0002`\u000b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessHoursCache;", "Lcom/amazon/rabbit/android/accessinformation/api/repository/SecureAccessPreferences;", "<init>", "()V", "scheduleByPlaceId", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", "Lcom/amazon/lastmile/itinerary/models/Day;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/Day;", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessDaySchedule;", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessHoursSchedule;", "updateBusinessHours", "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "schedule", "getBusinessHours", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BusinessHoursCache implements SecureAccessPreferences {
    public static final int $stable = 8;
    private final ConcurrentHashMap<String, Map<Day, BusinessDaySchedule>> scheduleByPlaceId = new ConcurrentHashMap<>();

    @Inject
    public BusinessHoursCache() {
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        this.scheduleByPlaceId.clear();
    }

    public final Map<Day, BusinessDaySchedule> getBusinessHours(String placeId) {
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        return this.scheduleByPlaceId.get(placeId);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.LOGIN;
    }

    public final void updateBusinessHours(String placeId, Map<Day, ? extends BusinessDaySchedule> schedule) {
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(schedule, "schedule");
        this.scheduleByPlaceId.put(placeId, schedule);
    }
}
