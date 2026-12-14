package com.amazon.rabbit.android.util;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Email.kt */
/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/util/Email;", "", "builder", "Lcom/amazon/rabbit/android/util/Email$Builder;", "<init>", "(Lcom/amazon/rabbit/android/util/Email$Builder;)V", TypedValues.TransitionType.S_TO, "", "", "subject", ExtendedNewsfeedRow.BODY, "Builder", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Email {
    public static final int $stable = 8;
    public final String body;
    public final String subject;
    public final List<String> to;

    /* JADX INFO: compiled from: Email.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0006J\u0014\u0010\u0013\u001a\u00020\u00002\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0006J\u0006\u0010\u0018\u001a\u00020\u0019R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0006X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0006X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/util/Email$Builder;", "", "<init>", "()V", TypedValues.TransitionType.S_TO, "", "", "getTo$app_StandaloneDefaultPermProdRelease", "()Ljava/util/List;", "setTo$app_StandaloneDefaultPermProdRelease", "(Ljava/util/List;)V", "subject", "getSubject$app_StandaloneDefaultPermProdRelease", "()Ljava/lang/String;", "setSubject$app_StandaloneDefaultPermProdRelease", "(Ljava/lang/String;)V", ExtendedNewsfeedRow.BODY, "getBody$app_StandaloneDefaultPermProdRelease", "setBody$app_StandaloneDefaultPermProdRelease", "withRecipients", "recipient", "recipients", "withSubject", "withBody", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/android/util/Email;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        public String body;
        public String subject;
        public List<String> to;

        public final Email build() {
            return new Email(this, null);
        }

        public final String getBody$app_StandaloneDefaultPermProdRelease() {
            String str = this.body;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException(ExtendedNewsfeedRow.BODY);
            return null;
        }

        public final String getSubject$app_StandaloneDefaultPermProdRelease() {
            String str = this.subject;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("subject");
            return null;
        }

        public final List<String> getTo$app_StandaloneDefaultPermProdRelease() {
            List<String> list = this.to;
            if (list != null) {
                return list;
            }
            Intrinsics.throwUninitializedPropertyAccessException(TypedValues.TransitionType.S_TO);
            return null;
        }

        public final void setBody$app_StandaloneDefaultPermProdRelease(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.body = str;
        }

        public final void setSubject$app_StandaloneDefaultPermProdRelease(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.subject = str;
        }

        public final void setTo$app_StandaloneDefaultPermProdRelease(List<String> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.to = list;
        }

        public final Builder withBody(String body) {
            Intrinsics.checkNotNullParameter(body, "body");
            setBody$app_StandaloneDefaultPermProdRelease(body);
            return this;
        }

        public final Builder withRecipients(String recipient) {
            Intrinsics.checkNotNullParameter(recipient, "recipient");
            setTo$app_StandaloneDefaultPermProdRelease(CollectionsKt__CollectionsJVMKt.listOf(recipient));
            return this;
        }

        public final Builder withRecipients(List<String> recipients) {
            Intrinsics.checkNotNullParameter(recipients, "recipients");
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) recipients);
            Intrinsics.checkNotNullExpressionValue(immutableListCopyOf, "copyOf(...)");
            setTo$app_StandaloneDefaultPermProdRelease(immutableListCopyOf);
            return this;
        }

        public final Builder withSubject(String subject) {
            Intrinsics.checkNotNullParameter(subject, "subject");
            setSubject$app_StandaloneDefaultPermProdRelease(subject);
            return this;
        }
    }

    private Email(Builder builder) {
        this.to = builder.getTo$app_StandaloneDefaultPermProdRelease();
        this.subject = builder.getSubject$app_StandaloneDefaultPermProdRelease();
        this.body = builder.getBody$app_StandaloneDefaultPermProdRelease();
    }

    public /* synthetic */ Email(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }
}
