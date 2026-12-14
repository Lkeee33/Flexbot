package com.amazon.maps.engagement.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.amazon.maps.engagement.sdk.R;
import com.amazon.meridian.icon.MeridianIcon;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.rds.icon.MeridianIconExtensionKt;
import com.amazon.rds.icon.RDSIcon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotesTextBox.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0012J\u0015\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0000¢\u0006\u0002\b\u0016J\u0015\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0018H\u0000¢\u0006\u0002\b\u0019R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/amazon/maps/engagement/views/NotesTextBox;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "notesText", "Lcom/amazon/meridian/text/MeridianText;", "notesIcon", "Lcom/amazon/meridian/icon/MeridianIcon;", "setNotesText", "", "text", "", "setNotesText$MapsEngagementAndroidSDK_release", "setIcon", ExtendedNewsfeedRow.ICON, "Lcom/amazon/meridian/icon/MeridianIcon$Icon;", "setIcon$MapsEngagementAndroidSDK_release", "setRDSIcon", "Lcom/amazon/rds/icon/RDSIcon;", "setRDSIcon$MapsEngagementAndroidSDK_release", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NotesTextBox extends ConstraintLayout {
    private final MeridianIcon notesIcon;
    private final MeridianText notesText;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NotesTextBox(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NotesTextBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotesTextBox(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, R.layout.notes_text_box_layout, this);
        View viewFindViewById = findViewById(R.id.notes_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.notesText = (MeridianText) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.notes_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.notesIcon = (MeridianIcon) viewFindViewById2;
    }

    public /* synthetic */ NotesTextBox(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    public final void setIcon$MapsEngagementAndroidSDK_release(MeridianIcon.Icon icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.notesIcon.setIcon(icon);
    }

    public final void setNotesText$MapsEngagementAndroidSDK_release(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.notesText.setText(text);
    }

    public final void setRDSIcon$MapsEngagementAndroidSDK_release(RDSIcon icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        MeridianIconExtensionKt.setRdsIcon(this.notesIcon, icon);
    }
}
