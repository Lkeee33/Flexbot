package com.amazon.rabbit.communication.homescreen.dao;

import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.rabbit.communication.homescreen.models.NewsfeedEventContent;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: NewsfeedItemsDAO.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0016\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\nH&J\b\u0010\u000e\u001a\u00020\u000fH&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/dao/NewsfeedItemsDAO;", "", "isFirstLaunch", "", "storeNewsfeed", "collection", "", "Lcom/amazon/rabbit/communication/homescreen/data/ExtendedNewsfeedRow;", "readNewsfeed", "updateMetadata", "", "event", "Lcom/amazon/rabbit/communication/homescreen/models/NewsfeedEventContent;", "clearAllData", "numberOfUnreadItems", "", "RabbitAndroidHomescreen_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NewsfeedItemsDAO {
    void clearAllData();

    boolean isFirstLaunch();

    int numberOfUnreadItems();

    List<ExtendedNewsfeedRow> readNewsfeed();

    boolean storeNewsfeed(List<ExtendedNewsfeedRow> collection);

    void updateMetadata(NewsfeedEventContent event);
}
