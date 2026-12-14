package com.amazon.lastmile.mobile.notification;

import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.transportstops.model.StopRiskStatus;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'URGENT' uses external variables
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
/* JADX INFO: compiled from: Severity.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/lastmile/mobile/notification/Severity;", "", ExtendedNewsfeedRow.PRIORITY, "", "duration", "Lkotlin/time/Duration;", "<init>", "(Ljava/lang/String;IIJ)V", "getPriority", "()I", "getDuration-UwyO8pc", "()J", "J", StopRiskStatus.CRITICAL, "URGENT", "STANDARD", "INFO", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Severity {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Severity[] $VALUES;
    public static final Severity CRITICAL;
    public static final Severity INFO;
    public static final Severity STANDARD;
    public static final Severity URGENT;
    private final long duration;
    private final int priority;

    private static final /* synthetic */ Severity[] $values() {
        return new Severity[]{CRITICAL, URGENT, STANDARD, INFO};
    }

    static {
        Duration.Companion.getClass();
        CRITICAL = new Severity(StopRiskStatus.CRITICAL, 0, 1, Duration.INFINITE);
        DurationUnit durationUnit = DurationUnit.SECONDS;
        URGENT = new Severity("URGENT", 1, 2, DurationKt.toDuration(8, durationUnit));
        STANDARD = new Severity("STANDARD", 2, 3, DurationKt.toDuration(8, durationUnit));
        INFO = new Severity("INFO", 3, 4, DurationKt.toDuration(5, durationUnit));
        Severity[] severityArr$values = $values();
        $VALUES = severityArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(severityArr$values);
    }

    private Severity(String str, int i2, int i3, long j2) {
        super(str, i2);
        this.priority = i3;
        this.duration = j2;
    }

    public static EnumEntries<Severity> getEntries() {
        return $ENTRIES;
    }

    public static Severity valueOf(String str) {
        return (Severity) Enum.valueOf(Severity.class, str);
    }

    public static Severity[] values() {
        return (Severity[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: getDuration-UwyO8pc, reason: not valid java name and from getter */
    public final long getDuration() {
        return this.duration;
    }

    public final int getPriority() {
        return this.priority;
    }
}
