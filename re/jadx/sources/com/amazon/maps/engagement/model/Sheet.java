package com.amazon.maps.engagement.model;

import a.B$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.driversafety.enforcement.models.EnforcementSummary$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.gateway.EesSyncManager$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackInput.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0017\u001a\u00020\u0014J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001eR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0015\u0010\u0016¨\u0006*"}, d2 = {"Lcom/amazon/maps/engagement/model/Sheet;", "Landroid/os/Parcelable;", "identifier", "", "questions", "", "Lcom/amazon/maps/engagement/model/Question;", "type", "Lcom/amazon/maps/engagement/model/SheetPresentationType;", "title", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/amazon/maps/engagement/model/SheetPresentationType;Ljava/lang/String;)V", "getIdentifier", "()Ljava/lang/String;", "getQuestions", "()Ljava/util/List;", "getType", "()Lcom/amazon/maps/engagement/model/SheetPresentationType;", "getTitle", "_navigationStrategy", "Lcom/amazon/maps/engagement/model/NavigationStrategy;", "get_navigationStrategy$annotations", "()V", "getNavigationStrategy", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "MapsEngagementAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Sheet implements Parcelable {
    public static final Parcelable.Creator<Sheet> CREATOR = new Creator();
    private NavigationStrategy _navigationStrategy;

    @SerializedName("identifier")
    private final String identifier;
    private final List<Question> questions;
    private final String title;
    private final SheetPresentationType type;

    /* JADX INFO: compiled from: FeedbackInput.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Sheet> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Sheet createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int iM = 0;
            while (iM != i2) {
                iM = EesSyncManager$$ExternalSyntheticLambda0.m(Question.CREATOR, parcel, arrayList, iM, 1);
            }
            return new Sheet(string, arrayList, SheetPresentationType.valueOf(parcel.readString()), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Sheet[] newArray(int i2) {
            return new Sheet[i2];
        }
    }

    public Sheet(String identifier, List<Question> questions, SheetPresentationType type, String str) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(questions, "questions");
        Intrinsics.checkNotNullParameter(type, "type");
        this.identifier = identifier;
        this.questions = questions;
        this.type = type;
        this.title = str;
    }

    public /* synthetic */ Sheet(String str, List list, SheetPresentationType sheetPresentationType, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i2 & 4) != 0 ? SheetPresentationType.FULLSCREEN : sheetPresentationType, (i2 & 8) != 0 ? null : str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Sheet copy$default(Sheet sheet, String str, List list, SheetPresentationType sheetPresentationType, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = sheet.identifier;
        }
        if ((i2 & 2) != 0) {
            list = sheet.questions;
        }
        if ((i2 & 4) != 0) {
            sheetPresentationType = sheet.type;
        }
        if ((i2 & 8) != 0) {
            str2 = sheet.title;
        }
        return sheet.copy(str, list, sheetPresentationType, str2);
    }

    private static /* synthetic */ void get_navigationStrategy$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    public final List<Question> component2() {
        return this.questions;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SheetPresentationType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final Sheet copy(String identifier, List<Question> questions, SheetPresentationType type, String title) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(questions, "questions");
        Intrinsics.checkNotNullParameter(type, "type");
        return new Sheet(identifier, questions, type, title);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Sheet)) {
            return false;
        }
        Sheet sheet = (Sheet) other;
        return Intrinsics.areEqual(this.identifier, sheet.identifier) && Intrinsics.areEqual(this.questions, sheet.questions) && this.type == sheet.type && Intrinsics.areEqual(this.title, sheet.title);
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final NavigationStrategy getNavigationStrategy() {
        NavigationStrategy navigationStrategy = this._navigationStrategy;
        if (navigationStrategy != null) {
            return navigationStrategy;
        }
        NavigationStrategy navigationStrategyCreateStrategy = NavigationStrategyFactory.INSTANCE.createStrategy(this);
        this._navigationStrategy = navigationStrategyCreateStrategy;
        return navigationStrategyCreateStrategy;
    }

    public final List<Question> getQuestions() {
        return this.questions;
    }

    public final String getTitle() {
        return this.title;
    }

    public final SheetPresentationType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = (this.type.hashCode() + B$$ExternalSyntheticOutline0.m(this.identifier.hashCode() * 31, 31, this.questions)) * 31;
        String str = this.title;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.identifier;
        List<Question> list = this.questions;
        SheetPresentationType sheetPresentationType = this.type;
        String str2 = this.title;
        StringBuilder sbM = V$$ExternalSyntheticOutline0.m("Sheet(identifier=", str, ", questions=", ", type=", list);
        sbM.append(sheetPresentationType);
        sbM.append(", title=");
        sbM.append(str2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.identifier);
        Iterator itM = EnforcementSummary$$ExternalSyntheticOutline0.m(this.questions, dest);
        while (itM.hasNext()) {
            ((Question) itM.next()).writeToParcel(dest, flags);
        }
        dest.writeString(this.type.name());
        dest.writeString(this.title);
    }
}
