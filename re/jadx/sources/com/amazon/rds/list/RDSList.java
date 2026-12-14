package com.amazon.rds.list;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.amazon.eva.core.internal.config.ConfigurationConstants;
import com.amazon.rds.R;
import com.amazon.rds.RDSExtensionsKt;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: RDSList.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rds/list/RDSList;", "Landroidx/recyclerview/widget/RecyclerView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "tag", "", "kotlin.jvm.PlatformType", "horizontalDivider", "Landroid/graphics/drawable/Drawable;", "Companion", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RDSList extends RecyclerView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static boolean isDarkModeEnabled;
    private final String tag;

    /* JADX INFO: compiled from: RDSList.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rJ\u001c\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rds/list/RDSList$Companion;", "", "<init>", "()V", "isDarkModeEnabled", "", "createList", "Lcom/amazon/rds/list/RDSList;", ConfigurationConstants.AttrKeys.mode, "Lcom/amazon/rds/list/RDSListMode;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "setContextTheme", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: RDSList.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[RDSListMode.values().length];
                try {
                    iArr[RDSListMode.DARK.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RDSListMode.AUTO.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ RDSList createList$default(Companion companion, RDSListMode rDSListMode, Context context, AttributeSet attributeSet, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                attributeSet = null;
            }
            return companion.createList(rDSListMode, context, attributeSet);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v0, types: [T, com.amazon.rds.list.RDSListMode] */
        private final boolean isDarkModeEnabled(Context context, AttributeSet attrs) {
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.RDSList);
            for (?? r3 : RDSListMode.values()) {
                if (r3.getValue() == typedArrayObtainStyledAttributes.getInt(R.styleable.RDSList_rdsMode, RDSListMode.AUTO.getValue())) {
                    ref$ObjectRef.element = r3;
                    typedArrayObtainStyledAttributes.recycle();
                    RDSList.isDarkModeEnabled = ref$ObjectRef.element == RDSListMode.DARK;
                    return RDSList.isDarkModeEnabled;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Context setContextTheme(Context context, AttributeSet attrs) {
            return isDarkModeEnabled(context, attrs) ? new ContextThemeWrapper(context, R.style.MeridianTheme_Dark_Rabbit) : context;
        }

        public static /* synthetic */ Context setContextTheme$default(Companion companion, Context context, AttributeSet attributeSet, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                attributeSet = null;
            }
            return companion.setContextTheme(context, attributeSet);
        }

        public final RDSList createList(RDSListMode mode, Context context, AttributeSet attrs) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(context, "context");
            int i2 = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    return new RDSList(context, attrs);
                }
                throw new NoWhenBranchMatchedException();
            }
            RDSList rDSList = new RDSList(new ContextThemeWrapper(context, R.style.MeridianTheme_Dark_Rabbit), attrs);
            RDSExtensionsKt.setBackgroundColorByResourceId(rDSList, Integer.valueOf(R.color.meridianGray800), new PropertyReference1Impl() { // from class: com.amazon.rds.list.RDSList$Companion$createList$1$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return obj.getClass();
                }
            }.toString());
            return rDSList;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RDSList(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RDSList(Context context, AttributeSet attributeSet) {
        super(INSTANCE.setContextTheme(context, attributeSet), attributeSet, R.attr.rdsListStyle);
        Intrinsics.checkNotNullParameter(context, "context");
        this.tag = "RDSList";
        if (isDarkModeEnabled) {
            Integer numValueOf = Integer.valueOf(R.color.meridianGray800);
            Intrinsics.checkNotNullExpressionValue("RDSList", "tag");
            RDSExtensionsKt.setBackgroundColorByResourceId(this, numValueOf, "RDSList");
        }
        setLayoutManager(new LinearLayoutManager(context));
        setNestedScrollingEnabled(false);
        setClipToPadding(false);
        setHasFixedSize(true);
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(context, 1);
        dividerItemDecoration.setDrawable(horizontalDivider(context));
        addItemDecoration(dividerItemDecoration);
    }

    public /* synthetic */ RDSList(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    private final Drawable horizontalDivider(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(RDSExtensionsKt.themeColor(context, R.attr.meridianDivider));
        gradientDrawable.setSize(0, context.getResources().getDimensionPixelSize(R.dimen.meridianDividerSizeSmall));
        return gradientDrawable;
    }
}
