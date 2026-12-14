package com.amazon.rabbit.lasthundredyards.models;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.SetsKt__SetsKt;

/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/PickupJob;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelJob;", "method", "Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod;", "getMethod", "()Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod;", "instructions", "", "", "getInstructions", "()Ljava/util/List;", "actionableParcels", "", "Lcom/amazon/rabbit/lasthundredyards/models/Parcel;", "getActionableParcels", "()Ljava/util/Set;", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PickupJob extends ParcelJob {

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Set<Parcel> getActionableParcels(PickupJob pickupJob) {
            return PickupJob.super.getActionableParcels();
        }

        @Deprecated
        public static JobState getState(PickupJob pickupJob) {
            return PickupJob.super.getState();
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[JobState.values().length];
            try {
                iArr[JobState.PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JobState.REATTEMPTABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JobState.SUCCESSFUL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[JobState.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.amazon.rabbit.lasthundredyards.models.ParcelJob
    default Set<Parcel> getActionableParcels() {
        int i2 = WhenMappings.$EnumSwitchMapping$0[getState().ordinal()];
        if (i2 == 1) {
            Set<Parcel> parcels = getParcels();
            HashSet hashSet = new HashSet();
            for (Object obj : parcels) {
                Parcel parcel = (Parcel) obj;
                if ((parcel.getState() instanceof ParcelState.Pending) || (parcel.getState() instanceof ParcelState.Reattemptable)) {
                    hashSet.add(obj);
                }
            }
            return hashSet;
        }
        if (i2 != 2) {
            if (i2 == 3 || i2 == 4) {
                return SetsKt__SetsKt.emptySet();
            }
            throw new NoWhenBranchMatchedException();
        }
        Set<Parcel> parcels2 = getParcels();
        HashSet hashSet2 = new HashSet();
        for (Object obj2 : parcels2) {
            if (((Parcel) obj2).getState() instanceof ParcelState.Reattemptable) {
                hashSet2.add(obj2);
            }
        }
        return hashSet2;
    }

    List<String> getInstructions();

    PickupJobMethod getMethod();
}
