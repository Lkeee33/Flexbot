package com.amazon.rabbit.android.presentation.genericstackedcontent;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rds.footer.RDSFooter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FooterContent.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u001b\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/genericstackedcontent/FooterContent;", "Lcom/amazon/rabbit/android/presentation/genericstackedcontent/IBottomContstrainedContent;", "contents", "", "Lcom/amazon/rabbit/android/presentation/genericstackedcontent/GenericContent;", "<init>", "([Lcom/amazon/rabbit/android/presentation/genericstackedcontent/GenericContent;)V", "getContents", "()[Lcom/amazon/rabbit/android/presentation/genericstackedcontent/GenericContent;", "[Lcom/amazon/rabbit/android/presentation/genericstackedcontent/GenericContent;", "viewId", "", "getViewId", "()I", "getView", "Lcom/amazon/rds/footer/RDSFooter;", "context", "Landroid/content/Context;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FooterContent implements IBottomContstrainedContent {
    public static final int $stable = 8;
    private final GenericContent[] contents;
    private final int viewId;

    public FooterContent(GenericContent... contents) {
        Intrinsics.checkNotNullParameter(contents, "contents");
        this.contents = contents;
        this.viewId = View.generateViewId();
    }

    public final GenericContent[] getContents() {
        return this.contents;
    }

    @Override // com.amazon.rabbit.android.presentation.genericstackedcontent.GenericContent
    public RDSFooter getView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RDSFooter rDSFooter = new RDSFooter(context, null, 2, null);
        rDSFooter.setId(this.viewId);
        rDSFooter.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        for (GenericContent genericContent : this.contents) {
            rDSFooter.addView(genericContent.getView(context));
        }
        return rDSFooter;
    }

    public final int getViewId() {
        return this.viewId;
    }
}
