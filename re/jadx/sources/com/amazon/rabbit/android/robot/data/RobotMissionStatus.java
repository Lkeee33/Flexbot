package com.amazon.rabbit.android.robot.data;

import androidx.annotation.StringRes;
import com.amazon.meridian.tag.MeridianTag;
import com.amazon.rabbit.android.robot.R;
import com.amazon.transportstops.model.TransportVectorObjectState;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'OFF_VAN' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: RobotMissionStatus.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/robot/data/RobotMissionStatus;", "", "label", "", "tagType", "Lcom/amazon/meridian/tag/MeridianTag$Type;", "<init>", "(Ljava/lang/String;IILcom/amazon/meridian/tag/MeridianTag$Type;)V", "getLabel", "()I", "getTagType", "()Lcom/amazon/meridian/tag/MeridianTag$Type;", "NOT_STARTED", "OFF_VAN", "ON_WAY_TO_CUSTOMER", TransportVectorObjectState.DELIVERED, "RETURNING", "MISSION_COMPLETE", "FAILURE_DETECTED", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RobotMissionStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RobotMissionStatus[] $VALUES;
    public static final RobotMissionStatus DELIVERED;
    public static final RobotMissionStatus FAILURE_DETECTED;
    public static final RobotMissionStatus MISSION_COMPLETE;
    public static final RobotMissionStatus NOT_STARTED = new RobotMissionStatus("NOT_STARTED", 0, R.string.track_robot_mission_status_waiting, MeridianTag.Type.NEUTRAL);
    public static final RobotMissionStatus OFF_VAN;
    public static final RobotMissionStatus ON_WAY_TO_CUSTOMER;
    public static final RobotMissionStatus RETURNING;
    private final int label;
    private final MeridianTag.Type tagType;

    private static final /* synthetic */ RobotMissionStatus[] $values() {
        return new RobotMissionStatus[]{NOT_STARTED, OFF_VAN, ON_WAY_TO_CUSTOMER, DELIVERED, RETURNING, MISSION_COMPLETE, FAILURE_DETECTED};
    }

    static {
        int i2 = R.string.track_robot_mission_status_exiting;
        MeridianTag.Type type = MeridianTag.Type.SUCCESS;
        OFF_VAN = new RobotMissionStatus("OFF_VAN", 1, i2, type);
        ON_WAY_TO_CUSTOMER = new RobotMissionStatus("ON_WAY_TO_CUSTOMER", 2, R.string.track_robot_mission_status_on_the_way, type);
        DELIVERED = new RobotMissionStatus(TransportVectorObjectState.DELIVERED, 3, R.string.track_robot_mission_status_delivered, type);
        RETURNING = new RobotMissionStatus("RETURNING", 4, R.string.track_robot_mission_status_returning, type);
        MISSION_COMPLETE = new RobotMissionStatus("MISSION_COMPLETE", 5, R.string.track_robot_mission_status_returned, type);
        FAILURE_DETECTED = new RobotMissionStatus("FAILURE_DETECTED", 6, R.string.track_robot_mission_status_failed, MeridianTag.Type.ERROR);
        RobotMissionStatus[] robotMissionStatusArr$values = $values();
        $VALUES = robotMissionStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(robotMissionStatusArr$values);
    }

    private RobotMissionStatus(@StringRes String str, int i2, int i3, MeridianTag.Type type) {
        super(str, i2);
        this.label = i3;
        this.tagType = type;
    }

    public static EnumEntries<RobotMissionStatus> getEntries() {
        return $ENTRIES;
    }

    public static RobotMissionStatus valueOf(String str) {
        return (RobotMissionStatus) Enum.valueOf(RobotMissionStatus.class, str);
    }

    public static RobotMissionStatus[] values() {
        return (RobotMissionStatus[]) $VALUES.clone();
    }

    public final int getLabel() {
        return this.label;
    }

    public final MeridianTag.Type getTagType() {
        return this.tagType;
    }
}
