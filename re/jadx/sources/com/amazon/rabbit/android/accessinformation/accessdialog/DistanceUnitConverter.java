package com.amazon.rabbit.android.accessinformation.accessdialog;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessDistanceProviders.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/DistanceUnitConverter;", "", "<init>", "()V", "getDistanceUnit", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/DistanceUnit;", "convertToDisplayUnit", "", "distanceInMeters", "", "convertToYards", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DistanceUnitConverter {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: AccessDistanceProviders.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DistanceUnit.values().length];
            try {
                iArr[DistanceUnit.IMPERIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DistanceUnit.METRIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public DistanceUnitConverter() {
    }

    private final int convertToYards(float distanceInMeters) {
        return (int) (((double) distanceInMeters) * 1.0936133d);
    }

    public final int convertToDisplayUnit(float distanceInMeters) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[getDistanceUnit().ordinal()];
        if (i2 == 1) {
            return convertToYards(distanceInMeters);
        }
        if (i2 == 2) {
            return (int) distanceInMeters;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final DistanceUnit getDistanceUnit() {
        String country = Locale.getDefault().getCountry();
        Intrinsics.checkNotNull(country);
        return AccessDistanceProvidersKt.countryCodeToDistanceUnit(country);
    }
}
