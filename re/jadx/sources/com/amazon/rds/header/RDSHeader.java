package com.amazon.rds.header;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.amazon.rds.R;
import com.facebook.react.uimanager.ViewProps;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RDSHeader.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0014B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u000e\u0010\u0013\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/rds/header/RDSHeader;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "headerContent", ViewProps.MARGIN, "Lcom/amazon/rds/header/RDSHeader$Margin;", "addView", "", "child", "Landroid/view/View;", "index", "", "params", "Landroid/view/ViewGroup$LayoutParams;", "setMargin", "Margin", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RDSHeader extends LinearLayout {
    private final LinearLayout headerContent;
    private Margin margin;

    /* JADX INFO: compiled from: RDSHeader.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rds/header/RDSHeader$Margin;", "", "value", "", "dimen", "<init>", "(Ljava/lang/String;III)V", "getValue", "()I", "getDimen", "SPACING400", "NONE", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Margin {
        SPACING400(0, R.dimen.meridianSpacing400),
        NONE(1, 0);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int dimen;
        private final int value;

        Margin(int i2, int i3) {
            this.value = i2;
            this.dimen = i3;
        }

        public static EnumEntries<Margin> getEntries() {
            return $ENTRIES;
        }

        public final int getDimen() {
            return this.dimen;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RDSHeader(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RDSHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.rdsHeaderStyle);
        Intrinsics.checkNotNullParameter(context, "context");
        this.margin = Margin.SPACING400;
        LayoutInflater.from(context).inflate(R.layout.view_rds_header, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.header_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.headerContent = (LinearLayout) viewFindViewById;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RDSHeader);
        for (Margin margin : Margin.values()) {
            if (margin.getValue() == typedArrayObtainStyledAttributes.getInt(R.styleable.RDSHeader_rdsHeaderMargin, 0)) {
                this.margin = margin;
                this.headerContent.setOnTouchListener(new RDSHeader$$ExternalSyntheticLambda0());
                return;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public /* synthetic */ RDSHeader(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$1(View view, MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        if ((child != null && child.getId() == R.id.header_content) || (child != null && child.getId() == R.id.header_layout)) {
            super.addView(child, index, params);
        } else {
            this.headerContent.addView(child, index, params);
            setMargin(this.margin);
        }
    }

    public final void setMargin(Margin margin) {
        Intrinsics.checkNotNullParameter(margin, "margin");
        this.margin = margin;
        if (margin == Margin.NONE) {
            this.headerContent.setPadding(0, 0, 0, 0);
        } else {
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(margin.getDimen());
            this.headerContent.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        }
    }
}
