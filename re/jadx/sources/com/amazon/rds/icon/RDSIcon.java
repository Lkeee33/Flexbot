package com.amazon.rds.icon;

import com.amazon.meridian.icon.IconInterface;
import com.amazon.transportstops.model.TransportVectorObjectState;
import com.amazon.visualnav.internal.ui.tripsafety.TripSafetyMetricConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: MeridianIconExtension.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b8\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;¨\u0006<"}, d2 = {"Lcom/amazon/rds/icon/RDSIcon;", "Lcom/amazon/meridian/icon/IconInterface;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "ALERT_CRITICAL", "CHECK", "CLOSE_MEDIUM", TransportVectorObjectState.DELIVERED, "DOG_SMALL", "DO_NOT_DELIVER", "KEY_LARGE", "KEY_SMALL", "MISSING", "NOTES_LARGE", "NOTES_SMALL", "PHONE", "PICTURE_SMALL", "QUESTION", "REATTEMPT", "SAFETY_DOG", "SCAN", "SCANNED", "STAR_SMALL", "STOP_IDENTIFIER", "CLOCK", "SHIELD", "SUPPORT", "SUPPORT_SMALL", "VIDEO_RECORD", "UPDATES", "CHEVRON_RIGHT", "CHEVRON_LEFT", TripSafetyMetricConstants.DISMISS_SOURCE_CLOSE, "BULLET", "REPORT", "BOOKMARK_FILLED", "BOOKMARK", "HEART_FILLED", "RECENTER", "THUMBS_DOWN_FILLED", "THUMBS_UP_FILLED", "LOCK", "ENVELOPE", "REDIRECT", "BUILDING", "SPLIT_ARROWS", "ACCESSIBILITY", "LOCKER_1P", "LOCKER_3P", "LEASING_OFFICE", "LOADING_DOCK", "MAILROOM", "RECEPTION", "PICKUP_ITEM", "BOLT", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum RDSIcon implements IconInterface {
    ALERT_CRITICAL(0),
    CHECK(1),
    CLOSE_MEDIUM(2),
    DELIVERED(3),
    DOG_SMALL(4),
    DO_NOT_DELIVER(5),
    KEY_LARGE(6),
    KEY_SMALL(7),
    MISSING(8),
    NOTES_LARGE(9),
    NOTES_SMALL(10),
    PHONE(11),
    PICTURE_SMALL(12),
    QUESTION(13),
    REATTEMPT(14),
    SAFETY_DOG(15),
    SCAN(16),
    SCANNED(17),
    STAR_SMALL(18),
    STOP_IDENTIFIER(19),
    CLOCK(20),
    SHIELD(21),
    SUPPORT(22),
    SUPPORT_SMALL(23),
    VIDEO_RECORD(24),
    UPDATES(25),
    CHEVRON_RIGHT(26),
    CHEVRON_LEFT(27),
    CLOSE(28),
    BULLET(29),
    REPORT(30),
    BOOKMARK_FILLED(31),
    BOOKMARK(32),
    HEART_FILLED(33),
    RECENTER(34),
    THUMBS_DOWN_FILLED(35),
    THUMBS_UP_FILLED(36),
    LOCK(37),
    ENVELOPE(38),
    REDIRECT(39),
    BUILDING(40),
    SPLIT_ARROWS(41),
    ACCESSIBILITY(42),
    LOCKER_1P(43),
    LOCKER_3P(44),
    LEASING_OFFICE(45),
    LOADING_DOCK(46),
    MAILROOM(47),
    RECEPTION(48),
    PICKUP_ITEM(49),
    BOLT(50);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int value;

    RDSIcon(int i2) {
        this.value = i2;
    }

    public static EnumEntries<RDSIcon> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
