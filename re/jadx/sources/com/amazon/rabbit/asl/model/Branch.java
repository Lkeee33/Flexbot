package com.amazon.rabbit.asl.model;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: States.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0004HÖ\u0081\u0004R\"\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/asl/model/Branch;", "Lcom/amazon/rabbit/asl/model/Executable;", "states", "", "", "Lcom/amazon/rabbit/asl/model/State;", "startAt", "comment", "<init>", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "getStates", "()Ljava/util/Map;", "getStartAt", "()Ljava/lang/String;", "getComment", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Branch implements Executable {

    @SerializedName("Comment")
    private final String comment;

    @SerializedName("StartAt")
    private final String startAt;

    @SerializedName("States")
    private final Map<String, State> states;

    /* JADX WARN: Multi-variable type inference failed */
    public Branch(Map<String, ? extends State> states, String startAt, String str) {
        Intrinsics.checkNotNullParameter(states, "states");
        Intrinsics.checkNotNullParameter(startAt, "startAt");
        this.states = states;
        this.startAt = startAt;
        this.comment = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Branch copy$default(Branch branch, Map map, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = branch.states;
        }
        if ((i2 & 2) != 0) {
            str = branch.startAt;
        }
        if ((i2 & 4) != 0) {
            str2 = branch.comment;
        }
        return branch.copy(map, str, str2);
    }

    public final Map<String, State> component1() {
        return this.states;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStartAt() {
        return this.startAt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getComment() {
        return this.comment;
    }

    public final Branch copy(Map<String, ? extends State> states, String startAt, String comment) {
        Intrinsics.checkNotNullParameter(states, "states");
        Intrinsics.checkNotNullParameter(startAt, "startAt");
        return new Branch(states, startAt, comment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Branch)) {
            return false;
        }
        Branch branch = (Branch) other;
        return Intrinsics.areEqual(this.states, branch.states) && Intrinsics.areEqual(this.startAt, branch.startAt) && Intrinsics.areEqual(this.comment, branch.comment);
    }

    @Override // com.amazon.rabbit.asl.model.Executable
    public String getComment() {
        return this.comment;
    }

    @Override // com.amazon.rabbit.asl.model.Executable
    public String getStartAt() {
        return this.startAt;
    }

    @Override // com.amazon.rabbit.asl.model.Executable
    public Map<String, State> getStates() {
        return this.states;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.states.hashCode() * 31, 31, this.startAt);
        String str = this.comment;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        Map<String, State> map = this.states;
        String str = this.startAt;
        String str2 = this.comment;
        StringBuilder sb = new StringBuilder("Branch(states=");
        sb.append(map);
        sb.append(", startAt=");
        sb.append(str);
        sb.append(", comment=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
