package com.amazon.rabbit.communication.homescreen.util;

import kotlin.Metadata;

/* JADX INFO: compiled from: HomescreenMetricKeys.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/util/HomescreenMetricKeys;", "", "<init>", "()V", "NEWSFEED_LOADED_FROM_NAV_MENU", "", "EMPTY_NEWSFEED_LOADED", "READ_MORE_EXPANDED", "NEWSFEED_LINK_CLICKED", "NEWSFEED_LINK_DOMAIN_CHECK", "NEWSFEED_LINK_DISCLAIMER", "NEWSFEED_SPOTLIGHT", "NEWSFEED_SPOTLIGHT_CLICKED", "NEWS_FEED_ATTRIBUTE", "TIME_SPENT_ON_NEWS_FEED_SCREEN", "TIME_TAKEN_FOR_NEWS_FEED_TO_APPEAR", "USER_READ_NEWSFEED_ITEM", "USER_DWELLED_NEWSFEED_ITEM", "NEWS_FEED_REACTION_DISPLAYED", "NEWS_FEED_REACTION_SELECTION", "RabbitAndroidHomescreenCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HomescreenMetricKeys {
    public static final String EMPTY_NEWSFEED_LOADED = "Empty_Newsfeed_Loaded";
    public static final HomescreenMetricKeys INSTANCE = new HomescreenMetricKeys();
    public static final String NEWSFEED_LINK_CLICKED = "Newsfeed_Link_Clicked";
    public static final String NEWSFEED_LINK_DISCLAIMER = "Newsfeed_Link_Disclaimer";
    public static final String NEWSFEED_LINK_DOMAIN_CHECK = "Newsfeed_Link_Domain_Check";
    public static final String NEWSFEED_LOADED_FROM_NAV_MENU = "Newsfeed_Loaded_From_Nav_Menu";
    public static final String NEWSFEED_SPOTLIGHT = "Newsfeed_Spotlight";
    public static final String NEWSFEED_SPOTLIGHT_CLICKED = "Newsfeed_Spotlight_Clicked";
    public static final String NEWS_FEED_ATTRIBUTE = "Newsfeed";
    public static final String NEWS_FEED_REACTION_DISPLAYED = "news_feed_reaction_displayed";
    public static final String NEWS_FEED_REACTION_SELECTION = "news_feed_reaction_selection";
    public static final String READ_MORE_EXPANDED = "Read_More_Expanded";
    public static final String TIME_SPENT_ON_NEWS_FEED_SCREEN = "Time_Spent_On_Newsfeed_Screen";
    public static final String TIME_TAKEN_FOR_NEWS_FEED_TO_APPEAR = "Time_Taken_For_Newsfeed_To_Appear";
    public static final String USER_DWELLED_NEWSFEED_ITEM = "User_Dwelled_Newsfeed_Item";
    public static final String USER_READ_NEWSFEED_ITEM = "User_Read_Newsfeed_Item";

    private HomescreenMetricKeys() {
    }
}
