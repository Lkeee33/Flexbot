package com.amazon.rabbit.android.shared.util;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.util.TypedValue;
import android.widget.Toast;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.RawRes;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.shared.R;
import com.facebook.common.util.UriUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResourceUtils.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tH\u0007J.\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0007¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/shared/util/ResourceUtils;", "", "<init>", "()V", "getUriFromResID", "Landroid/net/Uri;", UriUtil.LOCAL_RESOURCE_SCHEME, "", "packageName", "", "launchVideoPlayer", "", "context", "Landroid/content/Context;", "videoResource", "getColorFromAttr", "attrColor", "typedValue", "Landroid/util/TypedValue;", "resolveRefs", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ResourceUtils {
    public static final int $stable = 0;
    public static final ResourceUtils INSTANCE = new ResourceUtils();

    private ResourceUtils() {
    }

    public static /* synthetic */ int getColorFromAttr$default(ResourceUtils resourceUtils, Context context, int i2, TypedValue typedValue, boolean z2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            typedValue = new TypedValue();
        }
        if ((i3 & 8) != 0) {
            z2 = true;
        }
        return resourceUtils.getColorFromAttr(context, i2, typedValue, z2);
    }

    @JvmStatic
    public static final void launchVideoPlayer(Context context, String videoResource) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoResource, "videoResource");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(videoResource));
        try {
            intent.setDataAndType(Uri.parse(videoResource), "video/*");
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
            RLog.i("ResourceUtils", "There are " + listQueryIntentActivities.size() + " activities for this event", (Throwable) null);
            if (listQueryIntentActivities.size() > 1) {
                context.startActivity(Intent.createChooser(intent, null));
            } else {
                context.startActivity(intent);
            }
        } catch (ActivityNotFoundException unused) {
            RLog.e("ResourceUtils", "Encountered ActivityNotFoundException", (Throwable) null);
            try {
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(videoResource)));
            } catch (ActivityNotFoundException unused2) {
                Toast.makeText(context, R.string.can_not_load_video, 0).show();
            }
        }
    }

    @ColorInt
    public final int getColorFromAttr(Context context, @AttrRes int attrColor, TypedValue typedValue, boolean resolveRefs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(typedValue, "typedValue");
        context.getTheme().resolveAttribute(attrColor, typedValue, resolveRefs);
        return typedValue.data;
    }

    public final Uri getUriFromResID(@RawRes int res, String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Uri uriBuild = new Uri.Builder().scheme(UriUtil.QUALIFIED_RESOURCE_SCHEME).authority(packageName).appendPath(String.valueOf(res)).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }
}
