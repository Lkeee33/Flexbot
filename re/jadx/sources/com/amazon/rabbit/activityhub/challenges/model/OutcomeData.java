package com.amazon.rabbit.activityhub.challenges.model;

import com.amazon.rabbit.lapin.stringservice.StringKeyV2;
import com.amazon.rabbit.lapin.stringservice.StringService;
import kotlin.Metadata;

/* JADX INFO: compiled from: Outcome.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/activityhub/challenges/model/OutcomeData;", "", "outcomeImageIDEnabled", "", "getOutcomeImageIDEnabled", "()I", "outcomeImageIDDisabled", "getOutcomeImageIDDisabled", "widgetTitleKey", "Lcom/amazon/rabbit/lapin/stringservice/StringKeyV2;", "getWidgetTitleKey", "()Lcom/amazon/rabbit/lapin/stringservice/StringKeyV2;", "widgetTitleCompletedKey", "getWidgetTitleCompletedKey", "rewardString", "", "stringService", "Lcom/amazon/rabbit/lapin/stringservice/StringService;", "outcomeString", "historyString", "detailsDescriptionOutcomeString", "detailsDescriptionString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OutcomeData {
    String detailsDescriptionOutcomeString(StringService stringService);

    String detailsDescriptionString(StringService stringService);

    int getOutcomeImageIDDisabled();

    int getOutcomeImageIDEnabled();

    StringKeyV2 getWidgetTitleCompletedKey();

    StringKeyV2 getWidgetTitleKey();

    String historyString(StringService stringService);

    String outcomeString(StringService stringService);

    String rewardString(StringService stringService);
}
