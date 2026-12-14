package com.amazon.rabbit.android.presentation.genericstackedcontent;

import android.content.Context;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BottomConstrainedContent.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/genericstackedcontent/BottomConstrainedContent;", "Lcom/amazon/rabbit/android/presentation/genericstackedcontent/IBottomContstrainedContent;", "content", "Lcom/amazon/rabbit/android/presentation/genericstackedcontent/GenericContent;", "<init>", "(Lcom/amazon/rabbit/android/presentation/genericstackedcontent/GenericContent;)V", "getContent", "()Lcom/amazon/rabbit/android/presentation/genericstackedcontent/GenericContent;", "getView", "Landroid/view/View;", "context", "Landroid/content/Context;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class BottomConstrainedContent implements IBottomContstrainedContent {
    public static final int $stable = 8;
    private final GenericContent content;

    public BottomConstrainedContent(GenericContent content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.content = content;
    }

    public final GenericContent getContent() {
        return this.content;
    }

    @Override // com.amazon.rabbit.android.presentation.genericstackedcontent.GenericContent
    public View getView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.content.getView(context);
    }
}
