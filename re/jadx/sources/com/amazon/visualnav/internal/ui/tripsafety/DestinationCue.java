package com.amazon.visualnav.internal.ui.tripsafety;

import com.amazon.geo.routing.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: DestinationCue.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/visualnav/internal/ui/tripsafety/DestinationCue;", "", "labelRes", "", "iconRes", "<init>", "(Ljava/lang/String;III)V", "getLabelRes", "()I", "getIconRes", "DOG_PRESENT", "PARKING_ON_DRIVEWAY", "NO_PARKING_ON_DRIVEWAY", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum DestinationCue {
    DOG_PRESENT(R.string.destination_card_dog_present, R.drawable.ic_trip_safety_dog_present),
    PARKING_ON_DRIVEWAY(R.string.destination_card_parking_on_driveway, R.drawable.ic_trip_safety_driveway_access),
    NO_PARKING_ON_DRIVEWAY(R.string.destination_card_no_parking_on_driveway, R.drawable.ic_trip_safety_no_driveway_access);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int iconRes;
    private final int labelRes;

    DestinationCue(int i2, int i3) {
        this.labelRes = i2;
        this.iconRes = i3;
    }

    public static EnumEntries<DestinationCue> getEntries() {
        return $ENTRIES;
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    public final int getLabelRes() {
        return this.labelRes;
    }
}
