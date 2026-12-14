package com.amazon.meridian.progresstracker;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.amazon.meridian.R;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeridianProgressTracker.kt */
/* JADX INFO: loaded from: classes26.dex */
@BindingMethods({@BindingMethod(attribute = "meridianProgressTrackerDirection", method = "setDirection", type = MeridianProgressTracker.class)})
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tJ\b\u0010\u000e\u001a\u00020\fH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/meridian/progresstracker/MeridianProgressTracker;", "Landroidx/recyclerview/widget/RecyclerView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "mDefaultDirection", "Lcom/amazon/meridian/progresstracker/MeridianProgressTracker$Direction;", "mDirection", "setDirection", "", "direction", "updateDirection", "Direction", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MeridianProgressTracker extends RecyclerView {
    private final Direction mDefaultDirection;
    private Direction mDirection;

    /* JADX INFO: compiled from: MeridianProgressTracker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/meridian/progresstracker/MeridianProgressTracker$Direction;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "COLUMN", "ROW", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Direction {
        COLUMN(0),
        ROW(1);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int value;

        Direction(int i2) {
            this.value = i2;
        }

        public static EnumEntries<Direction> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MeridianProgressTracker.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Direction.values().length];
            try {
                iArr[Direction.COLUMN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Direction.ROW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MeridianProgressTracker(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MeridianProgressTracker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.meridianProgressTrackerStyle);
        Intrinsics.checkNotNullParameter(context, "context");
        Direction direction = Direction.COLUMN;
        this.mDefaultDirection = direction;
        this.mDirection = direction;
        setNestedScrollingEnabled(false);
        setHasFixedSize(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MeridianProgressTracker);
        for (Direction direction2 : Direction.values()) {
            if (direction2.getValue() == typedArrayObtainStyledAttributes.getInt(R.styleable.MeridianProgressTracker_meridianProgressTrackerDirection, this.mDefaultDirection.getValue())) {
                this.mDirection = direction2;
                typedArrayObtainStyledAttributes.recycle();
                updateDirection();
                return;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public /* synthetic */ MeridianProgressTracker(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    private final void updateDirection() {
        LinearLayoutManager linearLayoutManager;
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.mDirection.ordinal()];
        if (i2 == 1) {
            linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            linearLayoutManager = new LinearLayoutManager(getContext(), 0, false);
        }
        setLayoutManager(linearLayoutManager);
    }

    public final void setDirection(Direction direction) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        this.mDirection = direction;
        updateDirection();
        requestLayout();
        invalidate();
    }
}
