package com.amazon.rabbit.asl.model;

import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: States.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\n¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/asl/model/Executable;", "", "states", "", "", "Lcom/amazon/rabbit/asl/model/State;", "getStates", "()Ljava/util/Map;", "startAt", "getStartAt", "()Ljava/lang/String;", "comment", "getComment", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Executable {
    String getComment();

    String getStartAt();

    Map<String, State> getStates();
}
