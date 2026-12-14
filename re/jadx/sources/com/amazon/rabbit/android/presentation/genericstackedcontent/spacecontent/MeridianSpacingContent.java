package com.amazon.rabbit.android.presentation.genericstackedcontent.spacecontent;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.presentation.genericstackedcontent.GenericContent;
import com.amazon.rabbit.android.shared.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeridianSpacingContent.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/presentation/genericstackedcontent/spacecontent/MeridianSpacingContent;", "Lcom/amazon/rabbit/android/presentation/genericstackedcontent/GenericContent;", "spacing", "Lcom/amazon/rabbit/android/presentation/genericstackedcontent/spacecontent/MeridianSpacingContent$Spacing;", "<init>", "(Lcom/amazon/rabbit/android/presentation/genericstackedcontent/spacecontent/MeridianSpacingContent$Spacing;)V", "getSpacing", "()Lcom/amazon/rabbit/android/presentation/genericstackedcontent/spacecontent/MeridianSpacingContent$Spacing;", "getView", "Landroid/view/View;", "context", "Landroid/content/Context;", "Spacing", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MeridianSpacingContent implements GenericContent {
    public static final int $stable = 0;
    private final Spacing spacing;

    /* JADX INFO: compiled from: MeridianSpacingContent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/presentation/genericstackedcontent/spacecontent/MeridianSpacingContent$Spacing;", "", "resource", "", "<init>", "(Ljava/lang/String;II)V", "getResource", "()I", "Spacing0", "Spacing100", "Spacing200", "Spacing300", "Spacing400", "Spacing450", "Spacing500", "Spacing600", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Spacing {
        Spacing0(R.dimen.meridianSpacingNone),
        Spacing100(R.dimen.meridianSpacing100),
        Spacing200(R.dimen.meridianSpacing200),
        Spacing300(R.dimen.meridianSpacing300),
        Spacing400(R.dimen.meridianSpacing400),
        Spacing450(R.dimen.meridianSpacing450),
        Spacing500(R.dimen.meridianSpacing500),
        Spacing600(R.dimen.meridianSpacing600);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int resource;

        Spacing(int i2) {
            this.resource = i2;
        }

        public static EnumEntries<Spacing> getEntries() {
            return $ENTRIES;
        }

        public final int getResource() {
            return this.resource;
        }
    }

    public MeridianSpacingContent(Spacing spacing) {
        Intrinsics.checkNotNullParameter(spacing, "spacing");
        this.spacing = spacing;
    }

    public final Spacing getSpacing() {
        return this.spacing;
    }

    @Override // com.amazon.rabbit.android.presentation.genericstackedcontent.GenericContent
    public View getView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = new View(context);
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) view.getResources().getDimension(this.spacing.getResource())));
        return view;
    }
}
