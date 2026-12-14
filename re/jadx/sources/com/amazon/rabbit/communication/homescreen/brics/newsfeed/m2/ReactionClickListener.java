package com.amazon.rabbit.communication.homescreen.brics.newsfeed.m2;

import com.amazon.rabbit.communication.homescreen.common.data.NewsFeedRow;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: NewsFeedAdapter.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\n\u001a\u00020\bH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/brics/newsfeed/m2/ReactionClickListener;", "", "onReactionClicked", "", "row", "Lcom/amazon/rabbit/communication/homescreen/common/data/NewsFeedRow;", ExtendedNewsfeedRow.REACTIONS, "", "", "", "reactionKey", "RabbitAndroidHomescreen_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ReactionClickListener {
    void onReactionClicked(NewsFeedRow row, Map<String, Boolean> reactions, String reactionKey);
}
