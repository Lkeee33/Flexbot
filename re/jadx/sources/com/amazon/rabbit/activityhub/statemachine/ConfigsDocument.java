package com.amazon.rabbit.activityhub.statemachine;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.achievements.model.BadgeFromJson;
import com.amazon.rabbit.activityhub.faq.gateway.FAQItem;
import com.amazon.rabbit.activityhub.rewards.model.RewardsBanners;
import com.amazon.rabbit.activityhub.rewards.model.RewardsDetails;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.onetimepassword.OTPStateMachineConstants;
import com.amazon.rabbit.lapin.stringservice.StringsV2;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SetupConfigsDocumentTask.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0017\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011HÆ\u0003J\u0081\u0001\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011HÆ\u0001J\u0014\u0010,\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010.\u001a\u00020/HÖ\u0081\u0004J\n\u00100\u001a\u00020\u000eHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u001f\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00061"}, d2 = {"Lcom/amazon/rabbit/activityhub/statemachine/ConfigsDocument;", "", OTPStateMachineConstants.STRINGS, "Lcom/amazon/rabbit/lapin/stringservice/StringsV2;", "badges", "", "Lcom/amazon/rabbit/activityhub/achievements/model/BadgeFromJson;", "faqs", "Lcom/amazon/rabbit/activityhub/faq/gateway/FAQItem;", "rewards", "Lcom/amazon/rabbit/activityhub/rewards/model/RewardsDetails;", "rewardsBanners", "Lcom/amazon/rabbit/activityhub/rewards/model/RewardsBanners;", "selectedLocale", "", "baseURL", "treatments", "", "", "<init>", "(Lcom/amazon/rabbit/lapin/stringservice/StringsV2;Ljava/util/List;Ljava/util/List;Lcom/amazon/rabbit/activityhub/rewards/model/RewardsDetails;Lcom/amazon/rabbit/activityhub/rewards/model/RewardsBanners;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getStrings", "()Lcom/amazon/rabbit/lapin/stringservice/StringsV2;", "getBadges", "()Ljava/util/List;", "getFaqs", "getRewards", "()Lcom/amazon/rabbit/activityhub/rewards/model/RewardsDetails;", "getRewardsBanners", "()Lcom/amazon/rabbit/activityhub/rewards/model/RewardsBanners;", "getSelectedLocale", "()Ljava/lang/String;", "getBaseURL", "getTreatments", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ConfigsDocument {
    public static final int $stable = 8;
    private final List<BadgeFromJson> badges;
    private final String baseURL;
    private final List<FAQItem> faqs;
    private final RewardsDetails rewards;
    private final RewardsBanners rewardsBanners;
    private final String selectedLocale;
    private final StringsV2 strings;
    private final Map<String, Boolean> treatments;

    public ConfigsDocument(StringsV2 stringsV2, List<BadgeFromJson> list, List<FAQItem> list2, RewardsDetails rewardsDetails, RewardsBanners rewardsBanners, String str, String str2, Map<String, Boolean> map) {
        this.strings = stringsV2;
        this.badges = list;
        this.faqs = list2;
        this.rewards = rewardsDetails;
        this.rewardsBanners = rewardsBanners;
        this.selectedLocale = str;
        this.baseURL = str2;
        this.treatments = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ConfigsDocument copy$default(ConfigsDocument configsDocument, StringsV2 stringsV2, List list, List list2, RewardsDetails rewardsDetails, RewardsBanners rewardsBanners, String str, String str2, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            stringsV2 = configsDocument.strings;
        }
        if ((i2 & 2) != 0) {
            list = configsDocument.badges;
        }
        if ((i2 & 4) != 0) {
            list2 = configsDocument.faqs;
        }
        if ((i2 & 8) != 0) {
            rewardsDetails = configsDocument.rewards;
        }
        if ((i2 & 16) != 0) {
            rewardsBanners = configsDocument.rewardsBanners;
        }
        if ((i2 & 32) != 0) {
            str = configsDocument.selectedLocale;
        }
        if ((i2 & 64) != 0) {
            str2 = configsDocument.baseURL;
        }
        if ((i2 & 128) != 0) {
            map = configsDocument.treatments;
        }
        String str3 = str2;
        Map map2 = map;
        RewardsBanners rewardsBanners2 = rewardsBanners;
        String str4 = str;
        return configsDocument.copy(stringsV2, list, list2, rewardsDetails, rewardsBanners2, str4, str3, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StringsV2 getStrings() {
        return this.strings;
    }

    public final List<BadgeFromJson> component2() {
        return this.badges;
    }

    public final List<FAQItem> component3() {
        return this.faqs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RewardsDetails getRewards() {
        return this.rewards;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RewardsBanners getRewardsBanners() {
        return this.rewardsBanners;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSelectedLocale() {
        return this.selectedLocale;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBaseURL() {
        return this.baseURL;
    }

    public final Map<String, Boolean> component8() {
        return this.treatments;
    }

    public final ConfigsDocument copy(StringsV2 strings, List<BadgeFromJson> badges, List<FAQItem> faqs, RewardsDetails rewards, RewardsBanners rewardsBanners, String selectedLocale, String baseURL, Map<String, Boolean> treatments) {
        return new ConfigsDocument(strings, badges, faqs, rewards, rewardsBanners, selectedLocale, baseURL, treatments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigsDocument)) {
            return false;
        }
        ConfigsDocument configsDocument = (ConfigsDocument) other;
        return Intrinsics.areEqual(this.strings, configsDocument.strings) && Intrinsics.areEqual(this.badges, configsDocument.badges) && Intrinsics.areEqual(this.faqs, configsDocument.faqs) && Intrinsics.areEqual(this.rewards, configsDocument.rewards) && Intrinsics.areEqual(this.rewardsBanners, configsDocument.rewardsBanners) && Intrinsics.areEqual(this.selectedLocale, configsDocument.selectedLocale) && Intrinsics.areEqual(this.baseURL, configsDocument.baseURL) && Intrinsics.areEqual(this.treatments, configsDocument.treatments);
    }

    public final List<BadgeFromJson> getBadges() {
        return this.badges;
    }

    public final String getBaseURL() {
        return this.baseURL;
    }

    public final List<FAQItem> getFaqs() {
        return this.faqs;
    }

    public final RewardsDetails getRewards() {
        return this.rewards;
    }

    public final RewardsBanners getRewardsBanners() {
        return this.rewardsBanners;
    }

    public final String getSelectedLocale() {
        return this.selectedLocale;
    }

    public final StringsV2 getStrings() {
        return this.strings;
    }

    public final Map<String, Boolean> getTreatments() {
        return this.treatments;
    }

    public int hashCode() {
        StringsV2 stringsV2 = this.strings;
        int iHashCode = (stringsV2 == null ? 0 : stringsV2.hashCode()) * 31;
        List<BadgeFromJson> list = this.badges;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<FAQItem> list2 = this.faqs;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        RewardsDetails rewardsDetails = this.rewards;
        int iHashCode4 = (iHashCode3 + (rewardsDetails == null ? 0 : rewardsDetails.hashCode())) * 31;
        RewardsBanners rewardsBanners = this.rewardsBanners;
        int iHashCode5 = (iHashCode4 + (rewardsBanners == null ? 0 : rewardsBanners.hashCode())) * 31;
        String str = this.selectedLocale;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.baseURL;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, Boolean> map = this.treatments;
        return iHashCode7 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "ConfigsDocument(strings=" + this.strings + ", badges=" + this.badges + ", faqs=" + this.faqs + ", rewards=" + this.rewards + ", rewardsBanners=" + this.rewardsBanners + ", selectedLocale=" + this.selectedLocale + ", baseURL=" + this.baseURL + ", treatments=" + this.treatments + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
