package com.amazon.rabbit.android.routingFeedback.utils;

import android.content.Context;
import com.amazon.rabbit.android.routingFeedback.R;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Constants.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0011\u0010\u0014\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR\u0011\u0010\u0016\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\tR\u0011\u0010\u0018\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\tR\u0011\u0010\u001a\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/routingFeedback/utils/Constants;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "TOAST_TITLE", "", "getTOAST_TITLE", "()Ljava/lang/String;", "TOAST_MESSAGE", "getTOAST_MESSAGE", "INGRESS_TITLE", "getINGRESS_TITLE", "WIDGET_TITLE", "getWIDGET_TITLE", "SHEET_TITLE", "getSHEET_TITLE", "TOO_FAR_TO_WALK", "getTOO_FAR_TO_WALK", "TOO_FAR_TO_WALK_150FEET", "getTOO_FAR_TO_WALK_150FEET", "TOO_DANGEROUS_TO_CROSS", "getTOO_DANGEROUS_TO_CROSS", "BLOCKING_WAY", "getBLOCKING_WAY", "BLOCKING_WAY_WITH_BARRIER", "getBLOCKING_WAY_WITH_BARRIER", "RabbitRoutingFeedbackIngress-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Constants {
    private final String BLOCKING_WAY;
    private final String BLOCKING_WAY_WITH_BARRIER;
    private final String INGRESS_TITLE;
    private final String SHEET_TITLE;
    private final String TOAST_MESSAGE;
    private final String TOAST_TITLE;
    private final String TOO_DANGEROUS_TO_CROSS;
    private final String TOO_FAR_TO_WALK;
    private final String TOO_FAR_TO_WALK_150FEET;
    private final String WIDGET_TITLE;
    private final Context context;

    @Inject
    public Constants(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        String string = context.getString(R.string.toast_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.TOAST_TITLE = string;
        String string2 = context.getString(R.string.toast_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.TOAST_MESSAGE = string2;
        String string3 = context.getString(R.string.ingress_title);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.INGRESS_TITLE = string3;
        String string4 = context.getString(R.string.widget_title);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        this.WIDGET_TITLE = string4;
        String string5 = context.getString(R.string.sheet_title);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        this.SHEET_TITLE = string5;
        String string6 = context.getString(R.string.too_far_to_walk);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        this.TOO_FAR_TO_WALK = string6;
        String string7 = context.getString(R.string.too_far_to_walk_150Feet);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        this.TOO_FAR_TO_WALK_150FEET = string7;
        String string8 = context.getString(R.string.too_dangerous_to_cross);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        this.TOO_DANGEROUS_TO_CROSS = string8;
        String string9 = context.getString(R.string.blocking_way);
        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
        this.BLOCKING_WAY = string9;
        String string10 = context.getString(R.string.blocking_way_with_barrier);
        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
        this.BLOCKING_WAY_WITH_BARRIER = string10;
    }

    public final String getBLOCKING_WAY() {
        return this.BLOCKING_WAY;
    }

    public final String getBLOCKING_WAY_WITH_BARRIER() {
        return this.BLOCKING_WAY_WITH_BARRIER;
    }

    public final String getINGRESS_TITLE() {
        return this.INGRESS_TITLE;
    }

    public final String getSHEET_TITLE() {
        return this.SHEET_TITLE;
    }

    public final String getTOAST_MESSAGE() {
        return this.TOAST_MESSAGE;
    }

    public final String getTOAST_TITLE() {
        return this.TOAST_TITLE;
    }

    public final String getTOO_DANGEROUS_TO_CROSS() {
        return this.TOO_DANGEROUS_TO_CROSS;
    }

    public final String getTOO_FAR_TO_WALK() {
        return this.TOO_FAR_TO_WALK;
    }

    public final String getTOO_FAR_TO_WALK_150FEET() {
        return this.TOO_FAR_TO_WALK_150FEET;
    }

    public final String getWIDGET_TITLE() {
        return this.WIDGET_TITLE;
    }
}
