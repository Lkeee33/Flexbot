package com.amazon.rabbit.android.itinerary.brics;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.annotation.VisibleForTesting;
import com.amazon.rabbit.android.map.GeoPinBitmapDescriptor;
import com.amazon.rabbit.design.system.geopinindex.RDSGeoPinIndex;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: BitmapFactoryWrapper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\r\u001a\u00020\u0007JJ\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00102\b\b\u0002\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0016\u001a\u00020\u0010J \u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H\u0005¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/brics/BitmapFactoryWrapper;", "", "<init>", "()V", "decodeResource", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", "id", "", "getMapOfGeoPinBitmapDescriptor", "", "Lcom/amazon/rabbit/android/map/GeoPinBitmapDescriptor;", "activityContext", "createRDSGeoPinBitmap", "isCurrent", "", "isSelected", "isScheduled", "isScheduledHighlighted", "isReattemptable", "isRevampEnabled", "isMlsStop", "getRevampStatus", "Lcom/amazon/rabbit/design/system/geopinindex/RDSGeoPinIndex$Status;", "baseStatus", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class BitmapFactoryWrapper {

    /* JADX INFO: compiled from: BitmapFactoryWrapper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RDSGeoPinIndex.Status.values().length];
            try {
                iArr[RDSGeoPinIndex.Status.CURRENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RDSGeoPinIndex.Status.UPCOMING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RDSGeoPinIndex.Status.PAST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RDSGeoPinIndex.Status.SCHEDULED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public BitmapFactoryWrapper() {
    }

    public static /* synthetic */ Bitmap createRDSGeoPinBitmap$default(BitmapFactoryWrapper bitmapFactoryWrapper, Context context, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createRDSGeoPinBitmap");
        }
        if ((i2 & 64) != 0) {
            z7 = false;
        }
        if ((i2 & 128) != 0) {
            z8 = false;
        }
        return bitmapFactoryWrapper.createRDSGeoPinBitmap(context, z2, z3, z4, z5, z6, z7, z8);
    }

    public final Bitmap createRDSGeoPinBitmap(Context context, boolean isCurrent, boolean isSelected, boolean isScheduled, boolean isScheduledHighlighted, boolean isReattemptable, boolean isRevampEnabled, boolean isMlsStop) {
        Intrinsics.checkNotNullParameter(context, "context");
        RDSGeoPinIndex rDSGeoPinIndex = new RDSGeoPinIndex(context, null);
        rDSGeoPinIndex.setType(RDSGeoPinIndex.Type.ON_MAP);
        if (isReattemptable) {
            if (isCurrent) {
                rDSGeoPinIndex.setStatus(getRevampStatus(RDSGeoPinIndex.Status.CURRENT, isRevampEnabled, isMlsStop));
            } else {
                rDSGeoPinIndex.setStatus(getRevampStatus(RDSGeoPinIndex.Status.PAST, isRevampEnabled, isMlsStop));
            }
            rDSGeoPinIndex.setBadge(RDSGeoPinIndex.Badge.RETRY);
        } else if (isCurrent && isScheduled) {
            rDSGeoPinIndex.setStatus(getRevampStatus(RDSGeoPinIndex.Status.CURRENT, isRevampEnabled, isMlsStop));
            rDSGeoPinIndex.setBadge(isScheduledHighlighted ? RDSGeoPinIndex.Badge.SCHEDULED_HIGHLIGHTED : RDSGeoPinIndex.Badge.SCHEDULED);
        } else if (isCurrent && !isScheduled) {
            rDSGeoPinIndex.setStatus(getRevampStatus(RDSGeoPinIndex.Status.CURRENT, isRevampEnabled, isMlsStop));
        } else if (isCurrent || !isScheduled) {
            rDSGeoPinIndex.setStatus(getRevampStatus(RDSGeoPinIndex.Status.UPCOMING, isRevampEnabled, isMlsStop));
        } else {
            rDSGeoPinIndex.setStatus(getRevampStatus(RDSGeoPinIndex.Status.SCHEDULED, isRevampEnabled, isMlsStop));
            rDSGeoPinIndex.setBadge(isScheduledHighlighted ? RDSGeoPinIndex.Badge.SCHEDULED_HIGHLIGHTED : RDSGeoPinIndex.Badge.SCHEDULED);
        }
        if (isSelected) {
            rDSGeoPinIndex.setState(RDSGeoPinIndex.State.FOCUS);
        } else {
            rDSGeoPinIndex.setState(RDSGeoPinIndex.State.IDLE);
        }
        return rDSGeoPinIndex.getBitmap();
    }

    public Bitmap decodeResource(Context context, int id) {
        Intrinsics.checkNotNullParameter(context, "context");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), id);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
        return bitmapDecodeResource;
    }

    public final Map<GeoPinBitmapDescriptor, Bitmap> getMapOfGeoPinBitmapDescriptor(Context activityContext) {
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        GeoPinBitmapDescriptor[] geoPinBitmapDescriptorArrValues = GeoPinBitmapDescriptor.values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(geoPinBitmapDescriptorArrValues.length), 16));
        int length = geoPinBitmapDescriptorArrValues.length;
        int i2 = 0;
        while (i2 < length) {
            GeoPinBitmapDescriptor geoPinBitmapDescriptor = geoPinBitmapDescriptorArrValues[i2];
            BitmapFactoryWrapper bitmapFactoryWrapper = this;
            Context context = activityContext;
            Pair pair = TuplesKt.to(geoPinBitmapDescriptor, bitmapFactoryWrapper.createRDSGeoPinBitmap(context, geoPinBitmapDescriptor.getIsCurrent(), geoPinBitmapDescriptor.getIsSelected(), geoPinBitmapDescriptor.getIsScheduled(), geoPinBitmapDescriptor.getIsScheduledHighlighted(), geoPinBitmapDescriptor.getIsReattemptable(), geoPinBitmapDescriptor.getIsRevampEnabled(), geoPinBitmapDescriptor.getIsMlsStop()));
            linkedHashMap.put(pair.first, pair.second);
            i2++;
            this = bitmapFactoryWrapper;
            activityContext = context;
        }
        return linkedHashMap;
    }

    @VisibleForTesting
    public final RDSGeoPinIndex.Status getRevampStatus(RDSGeoPinIndex.Status baseStatus, boolean isRevampEnabled, boolean isMlsStop) {
        Intrinsics.checkNotNullParameter(baseStatus, "baseStatus");
        if (!isRevampEnabled) {
            return baseStatus;
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[baseStatus.ordinal()];
        if (i2 == 1) {
            return isMlsStop ? RDSGeoPinIndex.Status.CURRENT_REVAMP_MLS : RDSGeoPinIndex.Status.CURRENT_REVAMP;
        }
        if (i2 == 2) {
            return isMlsStop ? RDSGeoPinIndex.Status.UPCOMING_REVAMP_MLS : RDSGeoPinIndex.Status.UPCOMING_REVAMP;
        }
        if (i2 == 3) {
            return isMlsStop ? RDSGeoPinIndex.Status.PAST_REVAMP_MLS : RDSGeoPinIndex.Status.PAST_REVAMP;
        }
        if (i2 != 4) {
            return baseStatus;
        }
        return isMlsStop ? RDSGeoPinIndex.Status.SCHEDULED_REVAMP_MLS : RDSGeoPinIndex.Status.SCHEDULED_REVAMP;
    }
}
