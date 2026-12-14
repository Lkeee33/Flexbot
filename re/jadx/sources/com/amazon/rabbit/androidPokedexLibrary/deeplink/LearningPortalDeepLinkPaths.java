package com.amazon.rabbit.androidPokedexLibrary.deeplink;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX INFO: compiled from: LearningPortalStateMachineInputBuilder.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/deeplink/LearningPortalDeepLinkPaths;", "", "<init>", "()V", "HOME", "", "ARTICLE", "CATEGORY", "LEARNING_OBJECT", "ARTICLE_PATH", "CATEGORY_PATH", "LEARNING_OBJECT_PATH", "HOME_PATH", "NON_HOME_LINK_PATHS", "", "getNON_HOME_LINK_PATHS", "()Ljava/util/List;", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LearningPortalDeepLinkPaths {
    public static final String ARTICLE = "article";
    public static final String CATEGORY = "category";
    public static final String HOME = "home";
    public static final String HOME_PATH = "/learningportal/home";
    public static final String LEARNING_OBJECT = "learningObject";
    public static final LearningPortalDeepLinkPaths INSTANCE = new LearningPortalDeepLinkPaths();
    public static final String ARTICLE_PATH = "/learningportal/article";
    public static final String CATEGORY_PATH = "/learningportal/category";
    public static final String LEARNING_OBJECT_PATH = "/learningportal/learningObject";
    private static final List<String> NON_HOME_LINK_PATHS = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{ARTICLE_PATH, CATEGORY_PATH, LEARNING_OBJECT_PATH});

    private LearningPortalDeepLinkPaths() {
    }

    public final List<String> getNON_HOME_LINK_PATHS() {
        return NON_HOME_LINK_PATHS;
    }
}
