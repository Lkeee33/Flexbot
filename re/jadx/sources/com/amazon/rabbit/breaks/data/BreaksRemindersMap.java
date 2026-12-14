package com.amazon.rabbit.breaks.data;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BreaksRemindersMap.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J/\u0010\r\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R:\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/breaks/data/BreaksRemindersMap;", "", "remindersMap", "Ljava/util/HashMap;", "Lcom/amazon/rabbit/breaks/data/BreakReminderRecord;", "", "Lkotlin/collections/HashMap;", "<init>", "(Ljava/util/HashMap;)V", "getRemindersMap", "()Ljava/util/HashMap;", "setRemindersMap", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BreaksRemindersMap {

    @SerializedName("remindersMap")
    private HashMap<BreakReminderRecord, Boolean> remindersMap;

    public BreaksRemindersMap(HashMap<BreakReminderRecord, Boolean> remindersMap) {
        Intrinsics.checkNotNullParameter(remindersMap, "remindersMap");
        this.remindersMap = remindersMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BreaksRemindersMap copy$default(BreaksRemindersMap breaksRemindersMap, HashMap map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = breaksRemindersMap.remindersMap;
        }
        return breaksRemindersMap.copy(map);
    }

    public final HashMap<BreakReminderRecord, Boolean> component1() {
        return this.remindersMap;
    }

    public final BreaksRemindersMap copy(HashMap<BreakReminderRecord, Boolean> remindersMap) {
        Intrinsics.checkNotNullParameter(remindersMap, "remindersMap");
        return new BreaksRemindersMap(remindersMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BreaksRemindersMap) && Intrinsics.areEqual(this.remindersMap, ((BreaksRemindersMap) other).remindersMap);
    }

    public final HashMap<BreakReminderRecord, Boolean> getRemindersMap() {
        return this.remindersMap;
    }

    public int hashCode() {
        return this.remindersMap.hashCode();
    }

    public final void setRemindersMap(HashMap<BreakReminderRecord, Boolean> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.remindersMap = map;
    }

    public String toString() {
        return "BreaksRemindersMap(remindersMap=" + this.remindersMap + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
