package com.amazon.maps.engagement.model;

import a.G$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.graphics.CanvasKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackInput.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J?\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0014\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006%"}, d2 = {"Lcom/amazon/maps/engagement/model/Question;", "Landroid/os/Parcelable;", "identifier", "", "type", "Lcom/amazon/maps/engagement/model/QuestionType;", "isResponseRequired", "", "text", "subtext", "<init>", "(Ljava/lang/String;Lcom/amazon/maps/engagement/model/QuestionType;ZLjava/lang/String;Ljava/lang/String;)V", "getIdentifier", "()Ljava/lang/String;", "getType", "()Lcom/amazon/maps/engagement/model/QuestionType;", "()Z", "getText", "getSubtext", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "MapsEngagementAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Question implements Parcelable {
    public static final Parcelable.Creator<Question> CREATOR = new Creator();
    private final String identifier;
    private final boolean isResponseRequired;
    private final String subtext;
    private final String text;
    private final QuestionType type;

    /* JADX INFO: compiled from: FeedbackInput.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Question> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Question createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Question(parcel.readString(), QuestionType.valueOf(parcel.readString()), parcel.readInt() != 0, parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Question[] newArray(int i2) {
            return new Question[i2];
        }
    }

    public Question(String identifier, QuestionType type, boolean z2, String str, String str2) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(type, "type");
        this.identifier = identifier;
        this.type = type;
        this.isResponseRequired = z2;
        this.text = str;
        this.subtext = str2;
    }

    public /* synthetic */ Question(String str, QuestionType questionType, boolean z2, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, questionType, z2, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : str3);
    }

    public static /* synthetic */ Question copy$default(Question question, String str, QuestionType questionType, boolean z2, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = question.identifier;
        }
        if ((i2 & 2) != 0) {
            questionType = question.type;
        }
        if ((i2 & 4) != 0) {
            z2 = question.isResponseRequired;
        }
        if ((i2 & 8) != 0) {
            str2 = question.text;
        }
        if ((i2 & 16) != 0) {
            str3 = question.subtext;
        }
        String str4 = str3;
        boolean z3 = z2;
        return question.copy(str, questionType, z3, str2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final QuestionType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsResponseRequired() {
        return this.isResponseRequired;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubtext() {
        return this.subtext;
    }

    public final Question copy(String identifier, QuestionType type, boolean isResponseRequired, String text, String subtext) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(type, "type");
        return new Question(identifier, type, isResponseRequired, text, subtext);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Question)) {
            return false;
        }
        Question question = (Question) other;
        return Intrinsics.areEqual(this.identifier, question.identifier) && this.type == question.type && this.isResponseRequired == question.isResponseRequired && Intrinsics.areEqual(this.text, question.text) && Intrinsics.areEqual(this.subtext, question.subtext);
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final String getSubtext() {
        return this.subtext;
    }

    public final String getText() {
        return this.text;
    }

    public final QuestionType getType() {
        return this.type;
    }

    public int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m((this.type.hashCode() + (this.identifier.hashCode() * 31)) * 31, 31, this.isResponseRequired);
        String str = this.text;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subtext;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isResponseRequired() {
        return this.isResponseRequired;
    }

    public String toString() {
        String str = this.identifier;
        QuestionType questionType = this.type;
        boolean z2 = this.isResponseRequired;
        String str2 = this.text;
        String str3 = this.subtext;
        StringBuilder sb = new StringBuilder("Question(identifier=");
        sb.append(str);
        sb.append(", type=");
        sb.append(questionType);
        sb.append(", isResponseRequired=");
        CanvasKt$$ExternalSyntheticOutline0.m(", text=", str2, ", subtext=", sb, z2);
        return G$$ExternalSyntheticOutline0.m(sb, str3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.identifier);
        dest.writeString(this.type.name());
        dest.writeInt(this.isResponseRequired ? 1 : 0);
        dest.writeString(this.text);
        dest.writeString(this.subtext);
    }
}
