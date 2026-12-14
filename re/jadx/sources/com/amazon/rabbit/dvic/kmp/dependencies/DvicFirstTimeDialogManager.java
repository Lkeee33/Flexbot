package com.amazon.rabbit.dvic.kmp.dependencies;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: DvicFirstTimeDialogManager.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u000eJ!\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\b\u0010\tJ!\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/dependencies/DvicFirstTimeDialogManager;", "", "isFirstTimeFor", "", "screen", "Lcom/amazon/rabbit/dvic/kmp/dependencies/DvicFirstTimeDialogManager$Screen;", "transporterId", "Lcom/amazon/rabbit/dvic/kmp/models/TransporterId;", "isFirstTimeFor-4rH-Fd0", "(Lcom/amazon/rabbit/dvic/kmp/dependencies/DvicFirstTimeDialogManager$Screen;Ljava/lang/String;)Z", "setFirstTimeShown", "", "setFirstTimeShown-4rH-Fd0", "(Lcom/amazon/rabbit/dvic/kmp/dependencies/DvicFirstTimeDialogManager$Screen;Ljava/lang/String;)V", com.swmansion.rnscreens.Screen.TAG, "dvic-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DvicFirstTimeDialogManager {

    /* JADX INFO: compiled from: DvicFirstTimeDialogManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/dependencies/DvicFirstTimeDialogManager$Screen;", "", "<init>", "(Ljava/lang/String;I)V", "CertifyRepairs", "VehicleInspectionOverviewPreTrip", "VehicleInspectionOverviewPostTrip", "dvic-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Screen {
        CertifyRepairs,
        VehicleInspectionOverviewPreTrip,
        VehicleInspectionOverviewPostTrip;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Screen> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: isFirstTimeFor-4rH-Fd0 */
    boolean mo16650isFirstTimeFor4rHFd0(Screen screen, String transporterId);

    /* JADX INFO: renamed from: setFirstTimeShown-4rH-Fd0 */
    void mo16651setFirstTimeShown4rHFd0(Screen screen, String transporterId);
}
