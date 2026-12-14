package com.amazon.rabbit.androidPokedexLibrary.model;

import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PersonalizedLearningContent.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0006HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/model/PersonalizedLearningContent;", "", "personalizedContentSections", "", "Lcom/amazon/rabbit/androidPokedexLibrary/model/PersonalizedContentSection;", "recommendationId", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getPersonalizedContentSections", "()Ljava/util/List;", "getRecommendationId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PersonalizedLearningContent {
    private final List<PersonalizedContentSection> personalizedContentSections;
    private final String recommendationId;

    public PersonalizedLearningContent(List<PersonalizedContentSection> list, String str) {
        this.personalizedContentSections = list;
        this.recommendationId = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PersonalizedLearningContent copy$default(PersonalizedLearningContent personalizedLearningContent, List list, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = personalizedLearningContent.personalizedContentSections;
        }
        if ((i2 & 2) != 0) {
            str = personalizedLearningContent.recommendationId;
        }
        return personalizedLearningContent.copy(list, str);
    }

    public final List<PersonalizedContentSection> component1() {
        return this.personalizedContentSections;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRecommendationId() {
        return this.recommendationId;
    }

    public final PersonalizedLearningContent copy(List<PersonalizedContentSection> personalizedContentSections, String recommendationId) {
        return new PersonalizedLearningContent(personalizedContentSections, recommendationId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalizedLearningContent)) {
            return false;
        }
        PersonalizedLearningContent personalizedLearningContent = (PersonalizedLearningContent) other;
        return Intrinsics.areEqual(this.personalizedContentSections, personalizedLearningContent.personalizedContentSections) && Intrinsics.areEqual(this.recommendationId, personalizedLearningContent.recommendationId);
    }

    public final List<PersonalizedContentSection> getPersonalizedContentSections() {
        return this.personalizedContentSections;
    }

    public final String getRecommendationId() {
        return this.recommendationId;
    }

    public int hashCode() {
        List<PersonalizedContentSection> list = this.personalizedContentSections;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.recommendationId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return Fragment$$ExternalSyntheticOutline0.m("PersonalizedLearningContent(personalizedContentSections=", ", recommendationId=", this.recommendationId, CrashDetailKeys.CLOSED_PARENTHESIS, this.personalizedContentSections);
    }
}
