package com.amazon.rabbit.androidPokedexLibrary.model;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearningPortalCategoryDetail.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JK\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalCategoryDetail;", "Lcom/amazon/rabbit/androidPokedexLibrary/model/CategoryCommon;", "categoryId", "", "categoryName", "categoryTitle", "categoryDescription", "categoryIconImagePath", "categoryPageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCategoryId", "()Ljava/lang/String;", "getCategoryName", "getCategoryTitle", "getCategoryDescription", "getCategoryIconImagePath", "getCategoryPageUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LearningPortalCategoryDetail implements CategoryCommon {
    private final String categoryDescription;
    private final String categoryIconImagePath;
    private final String categoryId;
    private final String categoryName;
    private final String categoryPageUrl;
    private final String categoryTitle;

    public LearningPortalCategoryDetail(String categoryId, String categoryName, String categoryTitle, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(categoryTitle, "categoryTitle");
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.categoryTitle = categoryTitle;
        this.categoryDescription = str;
        this.categoryIconImagePath = str2;
        this.categoryPageUrl = str3;
    }

    public static /* synthetic */ LearningPortalCategoryDetail copy$default(LearningPortalCategoryDetail learningPortalCategoryDetail, String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = learningPortalCategoryDetail.categoryId;
        }
        if ((i2 & 2) != 0) {
            str2 = learningPortalCategoryDetail.categoryName;
        }
        if ((i2 & 4) != 0) {
            str3 = learningPortalCategoryDetail.categoryTitle;
        }
        if ((i2 & 8) != 0) {
            str4 = learningPortalCategoryDetail.categoryDescription;
        }
        if ((i2 & 16) != 0) {
            str5 = learningPortalCategoryDetail.categoryIconImagePath;
        }
        if ((i2 & 32) != 0) {
            str6 = learningPortalCategoryDetail.categoryPageUrl;
        }
        String str7 = str5;
        String str8 = str6;
        return learningPortalCategoryDetail.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCategoryId() {
        return this.categoryId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCategoryName() {
        return this.categoryName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCategoryTitle() {
        return this.categoryTitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCategoryDescription() {
        return this.categoryDescription;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCategoryIconImagePath() {
        return this.categoryIconImagePath;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCategoryPageUrl() {
        return this.categoryPageUrl;
    }

    public final LearningPortalCategoryDetail copy(String categoryId, String categoryName, String categoryTitle, String categoryDescription, String categoryIconImagePath, String categoryPageUrl) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(categoryTitle, "categoryTitle");
        return new LearningPortalCategoryDetail(categoryId, categoryName, categoryTitle, categoryDescription, categoryIconImagePath, categoryPageUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LearningPortalCategoryDetail)) {
            return false;
        }
        LearningPortalCategoryDetail learningPortalCategoryDetail = (LearningPortalCategoryDetail) other;
        return Intrinsics.areEqual(this.categoryId, learningPortalCategoryDetail.categoryId) && Intrinsics.areEqual(this.categoryName, learningPortalCategoryDetail.categoryName) && Intrinsics.areEqual(this.categoryTitle, learningPortalCategoryDetail.categoryTitle) && Intrinsics.areEqual(this.categoryDescription, learningPortalCategoryDetail.categoryDescription) && Intrinsics.areEqual(this.categoryIconImagePath, learningPortalCategoryDetail.categoryIconImagePath) && Intrinsics.areEqual(this.categoryPageUrl, learningPortalCategoryDetail.categoryPageUrl);
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.model.CategoryCommon
    public String getCategoryDescription() {
        return this.categoryDescription;
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.model.CategoryCommon
    public String getCategoryIconImagePath() {
        return this.categoryIconImagePath;
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.model.CategoryCommon
    public String getCategoryId() {
        return this.categoryId;
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.model.CategoryCommon
    public String getCategoryName() {
        return this.categoryName;
    }

    public final String getCategoryPageUrl() {
        return this.categoryPageUrl;
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.model.CategoryCommon
    public String getCategoryTitle() {
        return this.categoryTitle;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.categoryId.hashCode() * 31, 31, this.categoryName), 31, this.categoryTitle);
        String str = this.categoryDescription;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.categoryIconImagePath;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.categoryPageUrl;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.categoryId;
        String str2 = this.categoryName;
        String str3 = this.categoryTitle;
        String str4 = this.categoryDescription;
        String str5 = this.categoryIconImagePath;
        String str6 = this.categoryPageUrl;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("LearningPortalCategoryDetail(categoryId=", str, ", categoryName=", str2, ", categoryTitle=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", categoryDescription=", str4, ", categoryIconImagePath=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str5, ", categoryPageUrl=", str6, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
