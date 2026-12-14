package com.amazon.driversafety.rabbit.enforcement.storage.drivewindows;

import com.amazon.driversafety.rabbit.enforcement.models.DriveWindow;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DriveWindowEntity.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0003*\u00020\u0004\u001a\n\u0010\u0005\u001a\u00020\u0004*\u00020\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"LONG_NULL_VALUE", "", "asEntity", "Lcom/amazon/driversafety/rabbit/enforcement/storage/drivewindows/DriveWindowEntity;", "Lcom/amazon/driversafety/rabbit/enforcement/models/DriveWindow;", "asDriveWindow", "RabbitSafetyEnforcementIntegration-Android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DriveWindowEntityKt {
    public static final long LONG_NULL_VALUE = -999;

    public static final DriveWindow asDriveWindow(DriveWindowEntity driveWindowEntity) {
        Intrinsics.checkNotNullParameter(driveWindowEntity, "<this>");
        return new DriveWindow(driveWindowEntity.getStart(), driveWindowEntity.getEnd() == -999 ? null : Long.valueOf(driveWindowEntity.getEnd()));
    }

    public static final DriveWindowEntity asEntity(DriveWindow driveWindow) {
        Intrinsics.checkNotNullParameter(driveWindow, "<this>");
        long start = driveWindow.getStart();
        Long end = driveWindow.getEnd();
        return new DriveWindowEntity(start, end != null ? end.longValue() : -999L);
    }
}
