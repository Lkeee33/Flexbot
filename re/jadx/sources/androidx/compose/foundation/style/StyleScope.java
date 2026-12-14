package androidx.compose.foundation.style;

import androidx.annotation.FloatRange;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.material.OutlinedTextFieldKt;
import androidx.compose.runtime.CompositionLocalAccessorScope;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.shadow.Shadow;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.unit.Density;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: StyleScope.kt */
/* JADX INFO: loaded from: classes.dex */
@ExperimentalFoundationStyleApi
@Metadata(d1 = {"\u0000ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u000b\u0010\u0007J\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\r\u0010\u0007J\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u000f\u0010\u0007J\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0011\u0010\u0007J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0013\u0010\u0007J/\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0003H&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u001f\u0010\u0007J\u0017\u0010\"\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b!\u0010\u0007J\u0017\u0010$\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b#\u0010\u0007J\u0017\u0010&\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b%\u0010\u0007J\u0017\u0010(\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b'\u0010\u0007J\u0017\u0010*\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b)\u0010\u0007J\u0017\u0010,\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b+\u0010\u0007J/\u0010,\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003H&¢\u0006\u0004\b-\u0010\u001aJ\u001f\u0010,\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0003H&¢\u0006\u0004\b.\u0010\u001eJ\u0017\u00100\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b/\u0010\u0007J\u0017\u00104\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u000201H&¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u000205H&¢\u0006\u0004\b6\u00107J\u001f\u0010<\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u00032\u0006\u00109\u001a\u000201H&¢\u0006\u0004\b:\u0010;J\u001f\u0010<\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u00032\u0006\u0010=\u001a\u000205H&¢\u0006\u0004\b>\u0010?J\u0017\u00108\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b@\u0010\u0007J\u0017\u0010B\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\bA\u0010\u0007J\u001f\u0010D\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u00032\u0006\u0010B\u001a\u00020\u0003H&¢\u0006\u0004\bC\u0010\u001eJ\u0017\u0010D\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\bE\u0010\u0007J\u0017\u0010D\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020FH&¢\u0006\u0004\bG\u00103J\u0019\u00108\u001a\u00020\u00052\b\b\u0001\u0010I\u001a\u00020HH&¢\u0006\u0004\b8\u0010\u0007J\u0019\u0010B\u001a\u00020\u00052\b\b\u0001\u0010I\u001a\u00020HH&¢\u0006\u0004\bB\u0010\u0007J\u0017\u0010K\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\bJ\u0010\u0007J\u0017\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\bL\u0010\u0007J\u0017\u0010N\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\bM\u0010\u0007J\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\bO\u0010\u0007J\u0017\u0010Q\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\bP\u0010\u0007J\u0017\u0010S\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\bR\u0010\u0007J\u0017\u0010U\u001a\u00020\u00052\u0006\u0010D\u001a\u00020FH&¢\u0006\u0004\bT\u00103J\u001f\u0010U\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u00032\u0006\u0010B\u001a\u00020\u0003H&¢\u0006\u0004\bV\u0010\u001eJ\u0017\u0010X\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\bW\u0010\u0007J\u0017\u0010Z\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\bY\u0010\u0007J\u0017\u0010\\\u001a\u00020\u00052\u0006\u0010D\u001a\u00020FH&¢\u0006\u0004\b[\u00103J\u001f\u0010\\\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u00032\u0006\u0010B\u001a\u00020\u0003H&¢\u0006\u0004\b]\u0010\u001eJ\u0019\u0010^\u001a\u00020\u00052\b\b\u0001\u0010\u0004\u001a\u00020HH&¢\u0006\u0004\b^\u0010\u0007J\u0019\u0010_\u001a\u00020\u00052\b\b\u0001\u0010\u0004\u001a\u00020HH&¢\u0006\u0004\b_\u0010\u0007J\u0019\u0010`\u001a\u00020\u00052\b\b\u0001\u0010\u0004\u001a\u00020HH&¢\u0006\u0004\b`\u0010\u0007J\u0019\u0010a\u001a\u00020\u00052\b\b\u0001\u0010\u0004\u001a\u00020HH&¢\u0006\u0004\ba\u0010\u0007J\u0019\u0010b\u001a\u00020\u00052\b\b\u0001\u0010\u0004\u001a\u00020HH&¢\u0006\u0004\bb\u0010\u0007J\u0019\u0010c\u001a\u00020\u00052\b\b\u0001\u0010\u0004\u001a\u00020HH&¢\u0006\u0004\bc\u0010\u0007J#\u0010f\u001a\u00020\u00052\b\b\u0001\u0010d\u001a\u00020H2\b\b\u0001\u0010e\u001a\u00020HH&¢\u0006\u0004\bf\u0010\u001eJ\u0017\u0010f\u001a\u00020\u00052\u0006\u0010h\u001a\u00020gH&¢\u0006\u0004\bi\u00103J\u0017\u0010j\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020HH&¢\u0006\u0004\bj\u0010\u0007J\u0017\u0010k\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020HH&¢\u0006\u0004\bk\u0010\u0007J\u0017\u0010l\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020HH&¢\u0006\u0004\bl\u0010\u0007J\u0017\u0010o\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020mH&¢\u0006\u0004\bn\u00103J\u0019\u0010q\u001a\u00020\u00052\b\b\u0002\u0010\u0004\u001a\u00020pH&¢\u0006\u0004\bq\u0010rJ\u0019\u0010s\u001a\u00020\u00052\b\b\u0001\u0010\u0004\u001a\u00020HH&¢\u0006\u0004\bs\u0010\u0007J\u0017\u0010u\u001a\u00020\u00052\u0006\u00109\u001a\u000201H&¢\u0006\u0004\bt\u00103J\u0017\u0010u\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u000205H&¢\u0006\u0004\bu\u00107J\u0017\u0010w\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u000201H&¢\u0006\u0004\bv\u00103J\u0017\u0010w\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u000205H&¢\u0006\u0004\bw\u00107J\u0017\u0010y\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020xH&¢\u0006\u0004\by\u0010zJ\u0017\u0010|\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020{H&¢\u0006\u0004\b|\u0010}J#\u0010|\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020{0~\"\u00020{H&¢\u0006\u0004\b|\u0010\u007fJ\u0019\u0010\u0080\u0001\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020{H&¢\u0006\u0005\b\u0080\u0001\u0010}J%\u0010\u0080\u0001\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020{0~\"\u00020{H&¢\u0006\u0005\b\u0080\u0001\u0010\u007fJ\u001b\u0010\u0082\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030\u0081\u0001H&¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J+\u0010\u0082\u0001\u001a\u00020\u00052\u000e\u0010\u0085\u0001\u001a\t\u0012\u0004\u0012\u00020H0\u0084\u00012\u0007\u0010\u0004\u001a\u00030\u0081\u0001H&¢\u0006\u0006\b\u0082\u0001\u0010\u0086\u0001J;\u0010\u0082\u0001\u001a\u00020\u00052\u000e\u0010\u0087\u0001\u001a\t\u0012\u0004\u0012\u00020H0\u0084\u00012\u000e\u0010\u0088\u0001\u001a\t\u0012\u0004\u0012\u00020H0\u0084\u00012\u0007\u0010\u0004\u001a\u00030\u0081\u0001H&¢\u0006\u0006\b\u0082\u0001\u0010\u0089\u0001J\u001b\u0010\u008b\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030\u008a\u0001H&¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u0019\u0010\u008e\u0001\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u000201H&¢\u0006\u0005\b\u008d\u0001\u00103J\u0019\u0010\u008f\u0001\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u000205H&¢\u0006\u0005\b\u008f\u0001\u00107J\u001b\u0010\u0091\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030\u0090\u0001H&¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u001b\u0010\u0094\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030\u0093\u0001H&¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u001b\u0010\u0097\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030\u0096\u0001H&¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u001a\u0010\u009b\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030\u0099\u0001H&¢\u0006\u0005\b\u009a\u0001\u00103J\u001a\u0010\u009d\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030\u0099\u0001H&¢\u0006\u0005\b\u009c\u0001\u00103J\u001a\u0010\u009f\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030\u0099\u0001H&¢\u0006\u0005\b\u009e\u0001\u00103J\u001a\u0010¢\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030 \u0001H&¢\u0006\u0005\b¡\u0001\u0010\u0007J\u001b\u0010¤\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030£\u0001H&¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\u001b\u0010©\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030¦\u0001H&¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u001b\u0010¬\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030ª\u0001H&¢\u0006\u0006\b«\u0001\u0010¨\u0001J\u001b\u0010¯\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030\u00ad\u0001H&¢\u0006\u0006\b®\u0001\u0010¨\u0001J\u001b\u0010²\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030°\u0001H&¢\u0006\u0006\b±\u0001\u0010¨\u0001J\u001b\u0010µ\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030³\u0001H&¢\u0006\u0006\b´\u0001\u0010¨\u0001J\u001b\u0010¸\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030¶\u0001H&¢\u0006\u0006\b·\u0001\u0010¨\u0001JV\u0010¿\u0001\u001a\u00020\u0005\"\u0005\b\u0000\u0010¹\u00012\u000e\u0010»\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000º\u00012\u0007\u0010\u0004\u001a\u00030\u0081\u00012\"\u0010¾\u0001\u001a\u001d\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00000º\u0001\u0012\u0005\u0012\u00030½\u0001\u0012\u0004\u0012\u00020p0¼\u0001H&¢\u0006\u0006\b¿\u0001\u0010À\u0001R\u0018\u0010¿\u0001\u001a\u00030½\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bÁ\u0001\u0010Â\u0001\u0082\u0001\u0002Ã\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006Ä\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/style/StyleScope;", "Landroidx/compose/runtime/CompositionLocalAccessorScope;", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/unit/Dp;", "value", "", "contentPaddingStart-0680j_4", "(F)V", "contentPaddingStart", "contentPaddingEnd-0680j_4", "contentPaddingEnd", "contentPaddingTop-0680j_4", "contentPaddingTop", "contentPaddingBottom-0680j_4", "contentPaddingBottom", "contentPaddingHorizontal-0680j_4", "contentPaddingHorizontal", "contentPaddingVertical-0680j_4", "contentPaddingVertical", "contentPadding-0680j_4", "contentPadding", "start", ViewProps.TOP, "end", ViewProps.BOTTOM, "contentPadding-a9UjIt4", "(FFFF)V", "horizontal", "vertical", "contentPadding-YgX7TsA", "(FF)V", "externalPaddingStart-0680j_4", "externalPaddingStart", "externalPaddingEnd-0680j_4", "externalPaddingEnd", "externalPaddingTop-0680j_4", "externalPaddingTop", "externalPaddingBottom-0680j_4", "externalPaddingBottom", "externalPaddingHorizontal-0680j_4", "externalPaddingHorizontal", "externalPaddingVertical-0680j_4", "externalPaddingVertical", "externalPadding-0680j_4", "externalPadding", "externalPadding-a9UjIt4", "externalPadding-YgX7TsA", "borderWidth-0680j_4", ViewProps.BORDER_WIDTH, "Landroidx/compose/ui/graphics/Color;", "borderColor-8_81llA", "(J)V", ViewProps.BORDER_COLOR, "Landroidx/compose/ui/graphics/Brush;", "borderBrush", "(Landroidx/compose/ui/graphics/Brush;)V", "width", "color", "border-cXLIe8U", "(FJ)V", OutlinedTextFieldKt.BorderId, "brush", "border-D5KLDUw", "(FLandroidx/compose/ui/graphics/Brush;)V", "width-0680j_4", "height-0680j_4", "height", "size-YgX7TsA", MetricsConfigurationConstants.SIZE_KEY, "size-0680j_4", "Landroidx/compose/ui/unit/DpSize;", "size-EaSLcWc", "", "fraction", "left-0680j_4", ViewProps.LEFT, "top-0680j_4", "right-0680j_4", ViewProps.RIGHT, "bottom-0680j_4", "minWidth-0680j_4", ViewProps.MIN_WIDTH, "minHeight-0680j_4", ViewProps.MIN_HEIGHT, "minSize-EaSLcWc", "minSize", "minSize-YgX7TsA", "maxWidth-0680j_4", ViewProps.MAX_WIDTH, "maxHeight-0680j_4", ViewProps.MAX_HEIGHT, "maxSize-EaSLcWc", "maxSize", "maxSize-YgX7TsA", "alpha", "scaleX", "scaleY", "scale", "translationX", "translationY", "x", "y", "translation", "Landroidx/compose/ui/geometry/Offset;", TypedValues.CycleType.S_WAVE_OFFSET, "translation-k-4lQ0M", "rotationX", "rotationY", "rotationZ", "Landroidx/compose/ui/graphics/TransformOrigin;", "transformOrigin-__ExYCQ", ViewProps.TRANSFORM_ORIGIN, "", "clip", "(Z)V", ViewProps.Z_INDEX, "background-8_81llA", "background", "foreground-8_81llA", "foreground", "Landroidx/compose/ui/graphics/Shape;", "shape", "(Landroidx/compose/ui/graphics/Shape;)V", "Landroidx/compose/ui/graphics/shadow/Shadow;", "dropShadow", "(Landroidx/compose/ui/graphics/shadow/Shadow;)V", "", "([Landroidx/compose/ui/graphics/shadow/Shadow;)V", "innerShadow", "Landroidx/compose/foundation/style/Style;", "animate", "(Landroidx/compose/foundation/style/Style;)V", "Landroidx/compose/animation/core/AnimationSpec;", "spec", "(Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/foundation/style/Style;)V", "toSpec", "fromSpec", "(Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/foundation/style/Style;)V", "Landroidx/compose/ui/text/TextStyle;", "textStyle", "(Landroidx/compose/ui/text/TextStyle;)V", "contentColor-8_81llA", "contentColor", "contentBrush", "Landroidx/compose/ui/text/style/TextDecoration;", "textDecoration", "(Landroidx/compose/ui/text/style/TextDecoration;)V", "Landroidx/compose/ui/text/font/FontFamily;", ViewProps.FONT_FAMILY, "(Landroidx/compose/ui/text/font/FontFamily;)V", "Landroidx/compose/ui/text/style/TextIndent;", "textIndent", "(Landroidx/compose/ui/text/style/TextIndent;)V", "Landroidx/compose/ui/unit/TextUnit;", "fontSize--R2X_6o", ViewProps.FONT_SIZE, "lineHeight--R2X_6o", ViewProps.LINE_HEIGHT, "letterSpacing--R2X_6o", ViewProps.LETTER_SPACING, "Landroidx/compose/ui/text/style/BaselineShift;", "baselineShift-4Dl_Bck", "baselineShift", "Landroidx/compose/ui/text/font/FontWeight;", ViewProps.FONT_WEIGHT, "(Landroidx/compose/ui/text/font/FontWeight;)V", "Landroidx/compose/ui/text/font/FontStyle;", "fontStyle-nzbMABs", "(I)V", ViewProps.FONT_STYLE, "Landroidx/compose/ui/text/style/TextAlign;", "textAlign-aXe7zB0", ViewProps.TEXT_ALIGN, "Landroidx/compose/ui/text/style/TextDirection;", "textDirection-Hejc4pk", "textDirection", "Landroidx/compose/ui/text/style/LineBreak;", "lineBreak-CZqVlQI", "lineBreak", "Landroidx/compose/ui/text/style/Hyphens;", "hyphens--3fSNIE", "hyphens", "Landroidx/compose/ui/text/font/FontSynthesis;", "fontSynthesis-6p3vJLY", "fontSynthesis", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/compose/foundation/style/StyleStateKey;", "key", "Lkotlin/Function2;", "Landroidx/compose/foundation/style/StyleState;", AppStateModule.APP_STATE_ACTIVE, "state", "(Landroidx/compose/foundation/style/StyleStateKey;Landroidx/compose/foundation/style/Style;Lkotlin/jvm/functions/Function2;)V", "getState", "()Landroidx/compose/foundation/style/StyleState;", "Landroidx/compose/foundation/style/ResolvedStyle;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface StyleScope extends CompositionLocalAccessorScope, Density {
    static /* synthetic */ void clip$default(StyleScope styleScope, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clip");
        }
        if ((i2 & 1) != 0) {
            z2 = true;
        }
        styleScope.clip(z2);
    }

    void alpha(@FloatRange(from = 0.0d, to = 1.0d) float value);

    void animate(AnimationSpec<Float> toSpec, AnimationSpec<Float> fromSpec, Style value);

    void animate(AnimationSpec<Float> spec, Style value);

    void animate(Style value);

    void background(Brush value);

    /* JADX INFO: renamed from: background-8_81llA */
    void mo1711background8_81llA(long color);

    /* JADX INFO: renamed from: baselineShift-4Dl_Bck */
    void mo1712baselineShift4Dl_Bck(float value);

    /* JADX INFO: renamed from: border-D5KLDUw */
    void mo1713borderD5KLDUw(float width, Brush brush);

    /* JADX INFO: renamed from: border-cXLIe8U */
    void mo1714bordercXLIe8U(float width, long color);

    void borderBrush(Brush value);

    /* JADX INFO: renamed from: borderColor-8_81llA */
    void mo1715borderColor8_81llA(long value);

    /* JADX INFO: renamed from: borderWidth-0680j_4 */
    void mo1716borderWidth0680j_4(float value);

    /* JADX INFO: renamed from: bottom-0680j_4 */
    void mo1717bottom0680j_4(float value);

    void clip(boolean value);

    void contentBrush(Brush value);

    /* JADX INFO: renamed from: contentColor-8_81llA */
    void mo1718contentColor8_81llA(long value);

    /* JADX INFO: renamed from: contentPadding-0680j_4 */
    void mo1719contentPadding0680j_4(float value);

    /* JADX INFO: renamed from: contentPadding-YgX7TsA */
    void mo1720contentPaddingYgX7TsA(float horizontal, float vertical);

    /* JADX INFO: renamed from: contentPadding-a9UjIt4 */
    void mo1721contentPaddinga9UjIt4(float start, float top, float end, float bottom);

    /* JADX INFO: renamed from: contentPaddingBottom-0680j_4 */
    void mo1722contentPaddingBottom0680j_4(float value);

    /* JADX INFO: renamed from: contentPaddingEnd-0680j_4 */
    void mo1723contentPaddingEnd0680j_4(float value);

    /* JADX INFO: renamed from: contentPaddingHorizontal-0680j_4 */
    void mo1724contentPaddingHorizontal0680j_4(float value);

    /* JADX INFO: renamed from: contentPaddingStart-0680j_4 */
    void mo1725contentPaddingStart0680j_4(float value);

    /* JADX INFO: renamed from: contentPaddingTop-0680j_4 */
    void mo1726contentPaddingTop0680j_4(float value);

    /* JADX INFO: renamed from: contentPaddingVertical-0680j_4 */
    void mo1727contentPaddingVertical0680j_4(float value);

    void dropShadow(Shadow value);

    void dropShadow(Shadow... value);

    /* JADX INFO: renamed from: externalPadding-0680j_4 */
    void mo1728externalPadding0680j_4(float value);

    /* JADX INFO: renamed from: externalPadding-YgX7TsA */
    void mo1729externalPaddingYgX7TsA(float horizontal, float vertical);

    /* JADX INFO: renamed from: externalPadding-a9UjIt4 */
    void mo1730externalPaddinga9UjIt4(float start, float top, float end, float bottom);

    /* JADX INFO: renamed from: externalPaddingBottom-0680j_4 */
    void mo1731externalPaddingBottom0680j_4(float value);

    /* JADX INFO: renamed from: externalPaddingEnd-0680j_4 */
    void mo1732externalPaddingEnd0680j_4(float value);

    /* JADX INFO: renamed from: externalPaddingHorizontal-0680j_4 */
    void mo1733externalPaddingHorizontal0680j_4(float value);

    /* JADX INFO: renamed from: externalPaddingStart-0680j_4 */
    void mo1734externalPaddingStart0680j_4(float value);

    /* JADX INFO: renamed from: externalPaddingTop-0680j_4 */
    void mo1735externalPaddingTop0680j_4(float value);

    /* JADX INFO: renamed from: externalPaddingVertical-0680j_4 */
    void mo1736externalPaddingVertical0680j_4(float value);

    void fontFamily(FontFamily value);

    /* JADX INFO: renamed from: fontSize--R2X_6o */
    void mo1737fontSizeR2X_6o(long value);

    /* JADX INFO: renamed from: fontStyle-nzbMABs */
    void mo1738fontStylenzbMABs(int value);

    /* JADX INFO: renamed from: fontSynthesis-6p3vJLY */
    void mo1739fontSynthesis6p3vJLY(int value);

    void fontWeight(FontWeight value);

    void foreground(Brush value);

    /* JADX INFO: renamed from: foreground-8_81llA */
    void mo1740foreground8_81llA(long value);

    StyleState getState();

    void height(@FloatRange(from = 0.0d, to = 1.0d) float fraction);

    /* JADX INFO: renamed from: height-0680j_4 */
    void mo1756height0680j_4(float value);

    /* JADX INFO: renamed from: hyphens--3fSNIE */
    void mo1757hyphens3fSNIE(int value);

    void innerShadow(Shadow value);

    void innerShadow(Shadow... value);

    /* JADX INFO: renamed from: left-0680j_4 */
    void mo1758left0680j_4(float value);

    /* JADX INFO: renamed from: letterSpacing--R2X_6o */
    void mo1759letterSpacingR2X_6o(long value);

    /* JADX INFO: renamed from: lineBreak-CZqVlQI */
    void mo1760lineBreakCZqVlQI(int value);

    /* JADX INFO: renamed from: lineHeight--R2X_6o */
    void mo1761lineHeightR2X_6o(long value);

    /* JADX INFO: renamed from: maxHeight-0680j_4 */
    void mo1762maxHeight0680j_4(float value);

    /* JADX INFO: renamed from: maxSize-EaSLcWc */
    void mo1763maxSizeEaSLcWc(long size);

    /* JADX INFO: renamed from: maxSize-YgX7TsA */
    void mo1764maxSizeYgX7TsA(float width, float height);

    /* JADX INFO: renamed from: maxWidth-0680j_4 */
    void mo1765maxWidth0680j_4(float value);

    /* JADX INFO: renamed from: minHeight-0680j_4 */
    void mo1766minHeight0680j_4(float value);

    /* JADX INFO: renamed from: minSize-EaSLcWc */
    void mo1767minSizeEaSLcWc(long size);

    /* JADX INFO: renamed from: minSize-YgX7TsA */
    void mo1768minSizeYgX7TsA(float width, float height);

    /* JADX INFO: renamed from: minWidth-0680j_4 */
    void mo1769minWidth0680j_4(float value);

    /* JADX INFO: renamed from: right-0680j_4 */
    void mo1770right0680j_4(float value);

    void rotationX(float value);

    void rotationY(float value);

    void rotationZ(float value);

    void scale(@FloatRange(from = 0.0d) float value);

    void scaleX(@FloatRange(from = 0.0d) float value);

    void scaleY(@FloatRange(from = 0.0d) float value);

    void shape(Shape value);

    /* JADX INFO: renamed from: size-0680j_4 */
    void mo1781size0680j_4(float value);

    /* JADX INFO: renamed from: size-EaSLcWc */
    void mo1782sizeEaSLcWc(long value);

    /* JADX INFO: renamed from: size-YgX7TsA */
    void mo1783sizeYgX7TsA(float width, float height);

    <T> void state(StyleStateKey<T> key, Style value, Function2<? super StyleStateKey<T>, ? super StyleState, Boolean> active);

    /* JADX INFO: renamed from: textAlign-aXe7zB0 */
    void mo1784textAlignaXe7zB0(int value);

    void textDecoration(TextDecoration value);

    /* JADX INFO: renamed from: textDirection-Hejc4pk */
    void mo1785textDirectionHejc4pk(int value);

    void textIndent(TextIndent value);

    void textStyle(TextStyle value);

    /* JADX INFO: renamed from: top-0680j_4 */
    void mo1786top0680j_4(float value);

    /* JADX INFO: renamed from: transformOrigin-__ExYCQ */
    void mo1787transformOrigin__ExYCQ(long value);

    void translation(@FloatRange(from = 0.0d) float x2, @FloatRange(from = 0.0d) float y2);

    /* JADX INFO: renamed from: translation-k-4lQ0M */
    void mo1788translationk4lQ0M(long offset);

    void translationX(@FloatRange(from = 0.0d) float value);

    void translationY(@FloatRange(from = 0.0d) float value);

    void width(@FloatRange(from = 0.0d, to = 1.0d) float fraction);

    /* JADX INFO: renamed from: width-0680j_4 */
    void mo1789width0680j_4(float value);

    void zIndex(@FloatRange(from = 0.0d) float value);
}
