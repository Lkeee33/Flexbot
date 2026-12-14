package com.amazon.flex.rabbit.sentinel.statemachine.tools;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SentinelDataStore.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelBackendDefinedStrings;", "", "<init>", "()V", "takeSelfieScreenTitle", "", "getTakeSelfieScreenTitle", "()Ljava/lang/String;", "setTakeSelfieScreenTitle", "(Ljava/lang/String;)V", "takeSelfieDirections", "getTakeSelfieDirections", "setTakeSelfieDirections", "takeSelfiePhotoTips", "", "getTakeSelfiePhotoTips", "()Ljava/util/List;", "setTakeSelfiePhotoTips", "(Ljava/util/List;)V", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SentinelBackendDefinedStrings {
    public static final int $stable = 8;
    private String takeSelfieScreenTitle = "Verify Identity";
    private String takeSelfieDirections = "Please do not drive while taking a photo.";
    private List<String> takeSelfiePhotoTips = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"Face the camera and light source directly", "Remove hats and sunglasses"});

    public final String getTakeSelfieDirections() {
        return this.takeSelfieDirections;
    }

    public final List<String> getTakeSelfiePhotoTips() {
        return this.takeSelfiePhotoTips;
    }

    public final String getTakeSelfieScreenTitle() {
        return this.takeSelfieScreenTitle;
    }

    public final void setTakeSelfieDirections(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.takeSelfieDirections = str;
    }

    public final void setTakeSelfiePhotoTips(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.takeSelfiePhotoTips = list;
    }

    public final void setTakeSelfieScreenTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.takeSelfieScreenTitle = str;
    }
}
