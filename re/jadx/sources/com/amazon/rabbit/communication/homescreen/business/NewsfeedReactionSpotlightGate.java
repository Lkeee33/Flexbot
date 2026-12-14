package com.amazon.rabbit.communication.homescreen.business;

import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: NewsfeedReactionSpotlightGate.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/business/NewsfeedReactionSpotlightGate;", "", "isEnabled", "", "addTransporterToExcludedList", "", "transporterId", "", "getExcludedTransporters", "", "RabbitAndroidHomescreen_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NewsfeedReactionSpotlightGate {
    void addTransporterToExcludedList(String transporterId);

    Set<String> getExcludedTransporters();

    boolean isEnabled();
}
