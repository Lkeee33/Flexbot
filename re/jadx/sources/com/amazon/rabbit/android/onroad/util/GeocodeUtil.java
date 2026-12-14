package com.amazon.rabbit.android.onroad.util;

import com.amazon.rabbit.android.onroad.core.config.OnRoadConfiguration;
import com.amazon.rabbit.lasthundredyards.models.Geocode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeocodeUtil.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/android/onroad/util/GeocodeUtil;", "", "<init>", "()V", "Companion", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GeocodeUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: GeocodeUtil.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/onroad/util/GeocodeUtil$Companion;", "", "<init>", "()V", "isInvalidGeocode", "", "onRoadConfiguration", "Lcom/amazon/rabbit/android/onroad/core/config/OnRoadConfiguration;", "geocode", "Lcom/amazon/rabbit/lasthundredyards/models/Geocode;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public boolean isInvalidGeocode(OnRoadConfiguration onRoadConfiguration, Geocode geocode) {
            Intrinsics.checkNotNullParameter(onRoadConfiguration, "onRoadConfiguration");
            Intrinsics.checkNotNullParameter(geocode, "geocode");
            return onRoadConfiguration.shouldFilterGeocodeByScope() && geocode.getScope() > onRoadConfiguration.getGeocodeScopeFilterCriterion();
        }
    }
}
