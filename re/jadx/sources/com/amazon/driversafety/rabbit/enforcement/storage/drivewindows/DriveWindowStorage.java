package com.amazon.driversafety.rabbit.enforcement.storage.drivewindows;

import com.amazon.driversafety.rabbit.enforcement.models.DriveWindow;
import com.amazon.geo.mapsv2.internal.ActionJournalCrashListener;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: DriveWindowStorage.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0007H&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/driversafety/rabbit/enforcement/storage/drivewindows/DriveWindowStorage;", "", "currentDriveWindows", "", "Lcom/amazon/driversafety/rabbit/enforcement/models/DriveWindow;", "latestDriveWindow", "updateDriveWindows", "", "startingNewWindow", "", ActionJournalCrashListener.ACTION_JOURNAL_LOG_TIME, "", "clearDriveWindows", "RabbitSafetyEnforcementIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DriveWindowStorage {
    void clearDriveWindows();

    List<DriveWindow> currentDriveWindows();

    DriveWindow latestDriveWindow();

    void updateDriveWindows(boolean startingNewWindow, long time);
}
