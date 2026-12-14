package com.amazon.rabbit.communication.homescreen.dao;

import com.amazon.lux.instrumentation.event.GlanceViewTracker;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.communication.homescreen.brics.newsfeed.data.NewsFeedUrgentMessage;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: DisplayedNewsItemDAO.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\fH&J\b\u0010\r\u001a\u00020\u0007H&J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0007H&J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0010H&¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/dao/DisplayedNewsItemDAO;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "putDisplayedItem", "", "item", "Lcom/amazon/rabbit/communication/homescreen/dao/DisplayedNewsitem;", "deleteDisplayedItem", "", GlanceViewTracker.JSON_KEY_ITEM_ID, "", "getDisplayedItem", "getAllDisplayedItems", "", "deleteAllDisplayedItems", "markNewUrgentMessage", "message", "Lcom/amazon/rabbit/communication/homescreen/brics/newsfeed/data/NewsFeedUrgentMessage;", "clearUrgentMessageMark", "isUrgentMarked", "getUrgentMessage", "RabbitAndroidHomescreen_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DisplayedNewsItemDAO extends RabbitPreferences {
    void clearUrgentMessageMark();

    boolean deleteAllDisplayedItems();

    boolean deleteDisplayedItem(String itemId);

    List<DisplayedNewsitem> getAllDisplayedItems();

    DisplayedNewsitem getDisplayedItem(String itemId);

    NewsFeedUrgentMessage getUrgentMessage();

    boolean isUrgentMarked();

    boolean markNewUrgentMessage(NewsFeedUrgentMessage message);

    void putDisplayedItem(DisplayedNewsitem item);
}
