package com.amazon.rabbit.asl.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: States.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B%\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\f\u0082\u0001\u0005\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/asl/model/TransitionState;", "Lcom/amazon/rabbit/asl/model/State;", "type", "", "next", "end", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getNext", "()Ljava/lang/String;", "getEnd", "()Z", "isTerminal", "Lcom/amazon/rabbit/asl/model/MapState;", "Lcom/amazon/rabbit/asl/model/ParallelState;", "Lcom/amazon/rabbit/asl/model/PassState;", "Lcom/amazon/rabbit/asl/model/TaskState;", "Lcom/amazon/rabbit/asl/model/WaitState;", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TransitionState extends State {

    @SerializedName("End")
    private final boolean end;

    @SerializedName("Next")
    private final String next;

    private TransitionState(String str, String str2, boolean z2) {
        super(str, null, 2, null);
        this.next = str2;
        this.end = z2;
    }

    public /* synthetic */ TransitionState(String str, String str2, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? false : z2, null);
    }

    public /* synthetic */ TransitionState(String str, String str2, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z2);
    }

    public final boolean getEnd() {
        return this.end;
    }

    public final String getNext() {
        return this.next;
    }

    @Override // com.amazon.rabbit.asl.model.State
    public boolean isTerminal() {
        return this.end;
    }
}
