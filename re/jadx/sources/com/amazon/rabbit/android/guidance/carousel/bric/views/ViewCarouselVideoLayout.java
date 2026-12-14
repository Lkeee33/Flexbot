package com.amazon.rabbit.android.guidance.carousel.bric.views;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.RelativeLayout;
import androidx.camera.core.processing.SurfaceEdge$SettableSurface$$ExternalSyntheticLambda1;
import com.amazon.rabbit.android.guidance.GuidanceUtil;
import com.amazon.rabbit.android.guidance.databinding.ViewGuidanceCarouselVideoBinding;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import com.amazon.rabbit.instruction.client.kotlin.VideoReference;
import com.amazonaws.services.s3.internal.Constants;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewCarouselVideoLayout.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 L2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002KLB\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nB\u001b\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\rB#\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\t\u0010\u0010J\u000e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0018J\u000e\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020\u0014J\u000e\u0010(\u001a\u00020$2\u0006\u0010)\u001a\u00020*J\u0006\u0010+\u001a\u00020$J \u0010,\u001a\u00020$2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u000fH\u0002J\u0010\u00101\u001a\u00020$2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0012\u00102\u001a\u00020$2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\"\u00103\u001a\u00020\u00182\b\u00104\u001a\u0004\u0018\u00010\u00122\u0006\u00105\u001a\u00020\u000f2\u0006\u00106\u001a\u00020\u000fH\u0016J\"\u00107\u001a\u00020\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u00105\u001a\u00020\u000f2\u0006\u00106\u001a\u00020\u000fH\u0016J\u0012\u00108\u001a\u00020$2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u00109\u001a\u00020$H\u0002J\b\u0010:\u001a\u00020$H\u0002J\b\u0010;\u001a\u00020$H\u0002J\b\u0010<\u001a\u00020$H\u0002J\u0006\u0010=\u001a\u00020$J\u0006\u0010>\u001a\u00020$J\u0006\u0010?\u001a\u00020$J\b\u0010@\u001a\u00020$H\u0014J \u0010A\u001a\u00020$2\u0006\u00104\u001a\u00020B2\u0006\u0010C\u001a\u00020\u000f2\u0006\u0010D\u001a\u00020\u000fH\u0016J\u0010\u0010E\u001a\u00020$2\u0006\u00104\u001a\u00020BH\u0016J\u0010\u0010F\u001a\u00020\u00182\u0006\u00104\u001a\u00020BH\u0016J \u0010G\u001a\u00020$2\u0006\u0010H\u001a\u00020B2\u0006\u0010I\u001a\u00020\u000f2\u0006\u0010J\u001a\u00020\u000fH\u0016R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/amazon/rabbit/android/guidance/carousel/bric/views/ViewCarouselVideoLayout;", "Landroid/widget/RelativeLayout;", "Landroid/view/TextureView$SurfaceTextureListener;", "Landroid/media/MediaPlayer$OnPreparedListener;", "Landroid/media/MediaPlayer$OnCompletionListener;", "Landroid/media/MediaPlayer$OnErrorListener;", "Landroid/media/MediaPlayer$OnInfoListener;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mediaPlayer", "Landroid/media/MediaPlayer;", "videoUrl", "", "surface", "Landroid/view/Surface;", "withAlternativeVideo", "", DeeplinkManagerKt.VALID_HOST, "Lcom/amazon/rabbit/android/guidance/carousel/bric/views/ViewCarouselVideoLayout$Callbacks;", "getCallbacks", "()Lcom/amazon/rabbit/android/guidance/carousel/bric/views/ViewCarouselVideoLayout$Callbacks;", "setCallbacks", "(Lcom/amazon/rabbit/android/guidance/carousel/bric/views/ViewCarouselVideoLayout$Callbacks;)V", "binding", "Lcom/amazon/rabbit/android/guidance/databinding/ViewGuidanceCarouselVideoBinding;", "viewOutlineProvider", "Landroid/view/ViewOutlineProvider;", "setVideoTopCorners", "", "isFullScreen", "setVideoUrl", "resourceId", "setVideoResource", "videoReference", "Lcom/amazon/rabbit/instruction/client/kotlin/VideoReference;", "initMediaPlayer", "adjustAspectRatio", "textureView", "Landroid/view/TextureView;", "videoWidth", "videoHeight", "openMediaPlayer", "onPrepared", "onInfo", "p0", "what", "exact", "onError", "onCompletion", "showErrorMessage", "showProgressBar", "showAlternativeVideo", "onVideoFailed", "onPreviousPageDismiss", "onNewPageShow", "releaseMediaPlayer", "onDetachedFromWindow", "onSurfaceTextureSizeChanged", "Landroid/graphics/SurfaceTexture;", "p1", "p2", "onSurfaceTextureUpdated", "onSurfaceTextureDestroyed", "onSurfaceTextureAvailable", "surfaceTexture", "width", "height", "Callbacks", "Companion", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ViewCarouselVideoLayout extends RelativeLayout implements TextureView.SurfaceTextureListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int INITIAL_POSITION = 0;
    private static Executor releaseExecutor;
    private final ViewGuidanceCarouselVideoBinding binding;
    private Callbacks callbacks;
    private MediaPlayer mediaPlayer;
    private Surface surface;
    private String videoUrl;
    private final ViewOutlineProvider viewOutlineProvider;
    private boolean withAlternativeVideo;

    /* JADX INFO: compiled from: ViewCarouselVideoLayout.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/guidance/carousel/bric/views/ViewCarouselVideoLayout$Callbacks;", "", "onVideoPlayerStart", "", Constants.URL_ENCODING, "", "onVideoPlayerPause", "onVideoPlayerError", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Callbacks {
        void onVideoPlayerError(String url);

        void onVideoPlayerPause(String url);

        void onVideoPlayerStart(String url);
    }

    /* JADX INFO: compiled from: ViewCarouselVideoLayout.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/guidance/carousel/bric/views/ViewCarouselVideoLayout$Companion;", "", "<init>", "()V", "INITIAL_POSITION", "", "releaseExecutor", "Ljava/util/concurrent/Executor;", "getReleaseExecutor$RabbitAndroidGuidance_release", "()Ljava/util/concurrent/Executor;", "setReleaseExecutor$RabbitAndroidGuidance_release", "(Ljava/util/concurrent/Executor;)V", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Executor getReleaseExecutor$RabbitAndroidGuidance_release() {
            return ViewCarouselVideoLayout.releaseExecutor;
        }

        public final void setReleaseExecutor$RabbitAndroidGuidance_release(Executor executor) {
            Intrinsics.checkNotNullParameter(executor, "<set-?>");
            ViewCarouselVideoLayout.releaseExecutor = executor;
        }
    }

    static {
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool(new ViewCarouselVideoLayout$$ExternalSyntheticLambda1());
        Intrinsics.checkNotNullExpressionValue(executorServiceNewCachedThreadPool, "newCachedThreadPool(...)");
        releaseExecutor = executorServiceNewCachedThreadPool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewCarouselVideoLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.videoUrl = "";
        ViewGuidanceCarouselVideoBinding viewGuidanceCarouselVideoBindingInflate = ViewGuidanceCarouselVideoBinding.inflate(LayoutInflater.from(getContext()), this);
        Intrinsics.checkNotNullExpressionValue(viewGuidanceCarouselVideoBindingInflate, "inflate(...)");
        this.binding = viewGuidanceCarouselVideoBindingInflate;
        this.viewOutlineProvider = new ViewOutlineProvider() { // from class: com.amazon.rabbit.android.guidance.carousel.bric.views.ViewCarouselVideoLayout$viewOutlineProvider$1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                float fApplyDimension = TypedValue.applyDimension(1, 4.0f, this.this$0.getResources().getDisplayMetrics());
                if (view != null) {
                    int width = view.getWidth();
                    if (outline != null) {
                        outline.setRoundRect(0, 0, width, (int) (view.getHeight() + fApplyDimension), fApplyDimension);
                    }
                }
            }
        };
        viewGuidanceCarouselVideoBindingInflate.modalVideo.setSurfaceTextureListener(this);
        showProgressBar();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewCarouselVideoLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.videoUrl = "";
        ViewGuidanceCarouselVideoBinding viewGuidanceCarouselVideoBindingInflate = ViewGuidanceCarouselVideoBinding.inflate(LayoutInflater.from(getContext()), this);
        Intrinsics.checkNotNullExpressionValue(viewGuidanceCarouselVideoBindingInflate, "inflate(...)");
        this.binding = viewGuidanceCarouselVideoBindingInflate;
        this.viewOutlineProvider = new ViewOutlineProvider() { // from class: com.amazon.rabbit.android.guidance.carousel.bric.views.ViewCarouselVideoLayout$viewOutlineProvider$1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                float fApplyDimension = TypedValue.applyDimension(1, 4.0f, this.this$0.getResources().getDisplayMetrics());
                if (view != null) {
                    int width = view.getWidth();
                    if (outline != null) {
                        outline.setRoundRect(0, 0, width, (int) (view.getHeight() + fApplyDimension), fApplyDimension);
                    }
                }
            }
        };
        viewGuidanceCarouselVideoBindingInflate.modalVideo.setSurfaceTextureListener(this);
        showProgressBar();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewCarouselVideoLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.videoUrl = "";
        ViewGuidanceCarouselVideoBinding viewGuidanceCarouselVideoBindingInflate = ViewGuidanceCarouselVideoBinding.inflate(LayoutInflater.from(getContext()), this);
        Intrinsics.checkNotNullExpressionValue(viewGuidanceCarouselVideoBindingInflate, "inflate(...)");
        this.binding = viewGuidanceCarouselVideoBindingInflate;
        this.viewOutlineProvider = new ViewOutlineProvider() { // from class: com.amazon.rabbit.android.guidance.carousel.bric.views.ViewCarouselVideoLayout$viewOutlineProvider$1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                float fApplyDimension = TypedValue.applyDimension(1, 4.0f, this.this$0.getResources().getDisplayMetrics());
                if (view != null) {
                    int width = view.getWidth();
                    if (outline != null) {
                        outline.setRoundRect(0, 0, width, (int) (view.getHeight() + fApplyDimension), fApplyDimension);
                    }
                }
            }
        };
        viewGuidanceCarouselVideoBindingInflate.modalVideo.setSurfaceTextureListener(this);
        showProgressBar();
    }

    private final void adjustAspectRatio(TextureView textureView, int videoWidth, int videoHeight) {
        int height;
        int height2;
        if (videoWidth == 0 || videoHeight == 0) {
            return;
        }
        double d2 = ((double) videoHeight) / ((double) videoWidth);
        if (textureView.getHeight() > ((int) (((double) textureView.getWidth()) * d2))) {
            height = textureView.getWidth();
            height2 = (int) (((double) textureView.getWidth()) * d2);
        } else {
            height = (int) (((double) textureView.getHeight()) / d2);
            height2 = textureView.getHeight();
        }
        int width = (textureView.getWidth() - height) / 2;
        int height3 = (textureView.getHeight() - height2) / 2;
        Matrix matrix = new Matrix();
        textureView.getTransform(matrix);
        matrix.setScale(height / textureView.getWidth(), height2 / textureView.getHeight());
        matrix.postTranslate(width, height3);
        textureView.setTransform(matrix);
    }

    private final void onVideoFailed() {
        if (this.withAlternativeVideo) {
            showAlternativeVideo();
        } else {
            showErrorMessage();
        }
    }

    private final void openMediaPlayer(Surface surface) throws IOException {
        if (this.mediaPlayer == null) {
            this.mediaPlayer = new MediaPlayer();
        }
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
        }
        MediaPlayer mediaPlayer2 = this.mediaPlayer;
        if (mediaPlayer2 != null) {
            mediaPlayer2.setOnPreparedListener(this);
        }
        MediaPlayer mediaPlayer3 = this.mediaPlayer;
        if (mediaPlayer3 != null) {
            mediaPlayer3.setOnInfoListener(this);
        }
        MediaPlayer mediaPlayer4 = this.mediaPlayer;
        if (mediaPlayer4 != null) {
            mediaPlayer4.setOnErrorListener(this);
        }
        MediaPlayer mediaPlayer5 = this.mediaPlayer;
        if (mediaPlayer5 != null) {
            mediaPlayer5.setOnCompletionListener(this);
        }
        this.surface = surface;
        MediaPlayer mediaPlayer6 = this.mediaPlayer;
        if (mediaPlayer6 != null) {
            mediaPlayer6.setDataSource(getContext(), Uri.parse(this.videoUrl));
        }
        MediaPlayer mediaPlayer7 = this.mediaPlayer;
        if (mediaPlayer7 != null) {
            mediaPlayer7.setLooping(true);
        }
        MediaPlayer mediaPlayer8 = this.mediaPlayer;
        if (mediaPlayer8 != null) {
            mediaPlayer8.setVideoScalingMode(2);
        }
        MediaPlayer mediaPlayer9 = this.mediaPlayer;
        if (mediaPlayer9 != null) {
            mediaPlayer9.setSurface(surface);
        }
        MediaPlayer mediaPlayer10 = this.mediaPlayer;
        if (mediaPlayer10 != null) {
            mediaPlayer10.prepareAsync();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread releaseExecutor$lambda$0(Runnable runnable) {
        Thread thread = new Thread(runnable, "carousel-media-release");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void releaseMediaPlayer$lambda$0(MediaPlayer mediaPlayer) {
        try {
            mediaPlayer.release();
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
        }
    }

    private final void showAlternativeVideo() {
        this.binding.alternativeVideo.setVisibility(0);
        this.binding.loadingVideo.setVisibility(8);
        this.binding.failureToLoadVideo.setVisibility(8);
        Callbacks callbacks = this.callbacks;
        if (callbacks != null) {
            callbacks.onVideoPlayerError(this.videoUrl);
        }
    }

    private final void showErrorMessage() {
        this.binding.alternativeVideo.setVisibility(8);
        this.binding.loadingVideo.setVisibility(8);
        this.binding.failureToLoadVideo.setVisibility(0);
        Callbacks callbacks = this.callbacks;
        if (callbacks != null) {
            callbacks.onVideoPlayerError(this.videoUrl);
        }
    }

    private final void showProgressBar() {
        this.binding.alternativeVideo.setVisibility(8);
        this.binding.loadingVideo.setVisibility(0);
        this.binding.failureToLoadVideo.setVisibility(8);
    }

    public final Callbacks getCallbacks() {
        return this.callbacks;
    }

    public final void initMediaPlayer() {
        this.mediaPlayer = new MediaPlayer();
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        Callbacks callbacks = this.callbacks;
        if (callbacks != null) {
            callbacks.onVideoPlayerPause(this.videoUrl);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        releaseMediaPlayer();
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int what, int exact) {
        if (what == 1 || what == 100 || exact == -1004 || exact == -1007 || exact == -1010 || exact == -110) {
            onVideoFailed();
        }
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer p0, int what, int exact) {
        if (what != 3) {
            return true;
        }
        this.binding.loadingVideo.setVisibility(8);
        this.binding.failureToLoadVideo.setVisibility(8);
        return true;
    }

    public final void onNewPageShow() {
        try {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.seekTo(0);
            }
            MediaPlayer mediaPlayer2 = this.mediaPlayer;
            if (mediaPlayer2 != null) {
                mediaPlayer2.start();
            }
            Callbacks callbacks = this.callbacks;
            if (callbacks != null) {
                callbacks.onVideoPlayerStart(this.videoUrl);
            }
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        Integer numValueOf = mediaPlayer != null ? Integer.valueOf(mediaPlayer.getVideoHeight()) : null;
        Integer numValueOf2 = mediaPlayer != null ? Integer.valueOf(mediaPlayer.getVideoWidth()) : null;
        if (numValueOf2 != null && numValueOf != null) {
            TextureView modalVideo = this.binding.modalVideo;
            Intrinsics.checkNotNullExpressionValue(modalVideo, "modalVideo");
            adjustAspectRatio(modalVideo, numValueOf2.intValue(), numValueOf.intValue());
        }
        if (mediaPlayer != null) {
            mediaPlayer.seekTo(0);
        }
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
        Callbacks callbacks = this.callbacks;
        if (callbacks != null) {
            callbacks.onVideoPlayerStart(this.videoUrl);
        }
    }

    public final void onPreviousPageDismiss() {
        try {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.pause();
            }
            MediaPlayer mediaPlayer2 = this.mediaPlayer;
            if (mediaPlayer2 != null) {
                mediaPlayer2.seekTo(0);
            }
            Callbacks callbacks = this.callbacks;
            if (callbacks != null) {
                callbacks.onVideoPlayerPause(this.videoUrl);
            }
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int width, int height) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        try {
            openMediaPlayer(new Surface(surfaceTexture));
        } catch (IOException e2) {
            onVideoFailed();
            e2.printStackTrace();
        } catch (IllegalArgumentException e3) {
            onVideoFailed();
            e3.printStackTrace();
        } catch (IllegalStateException e4) {
            onVideoFailed();
            e4.printStackTrace();
        } catch (SecurityException e5) {
            onVideoFailed();
            e5.printStackTrace();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        releaseMediaPlayer();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture p0, int p1, int p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
    }

    public final void releaseMediaPlayer() {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        this.mediaPlayer = null;
        Surface surface = this.surface;
        if (surface != null) {
            surface.release();
        }
        this.surface = null;
        if (mediaPlayer == null) {
            return;
        }
        mediaPlayer.setOnPreparedListener(null);
        mediaPlayer.setOnInfoListener(null);
        mediaPlayer.setOnErrorListener(null);
        mediaPlayer.setOnCompletionListener(null);
        releaseExecutor.execute(new SurfaceEdge$SettableSurface$$ExternalSyntheticLambda1(mediaPlayer, 1));
    }

    public final void setCallbacks(Callbacks callbacks) {
        this.callbacks = callbacks;
    }

    public final void setVideoResource(VideoReference videoReference) {
        Intrinsics.checkNotNullParameter(videoReference, "videoReference");
        String alternativeVideoResourceId = videoReference.getAlternativeVideoResourceId();
        if (alternativeVideoResourceId != null) {
            GuidanceUtil guidanceUtil = GuidanceUtil.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int resourceMapping = guidanceUtil.getResourceMapping(context, alternativeVideoResourceId);
            if (resourceMapping != 0) {
                this.binding.alternativeVideo.setImageResource(resourceMapping);
                this.withAlternativeVideo = true;
            }
        }
        String loadingMessage = videoReference.getLoadingMessage();
        if (loadingMessage != null) {
            this.binding.loadingMessage.setText(loadingMessage);
        }
        String errorIconResourceId = videoReference.getErrorIconResourceId();
        if (errorIconResourceId != null) {
            GuidanceUtil guidanceUtil2 = GuidanceUtil.INSTANCE;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            int resourceMapping2 = guidanceUtil2.getResourceMapping(context2, errorIconResourceId);
            if (resourceMapping2 != 0) {
                this.binding.errorIcon.setImageResource(resourceMapping2);
            }
        }
        String errorMessage = videoReference.getErrorMessage();
        if (errorMessage != null) {
            this.binding.errorMessage.setText(errorMessage);
        }
    }

    public final void setVideoTopCorners(boolean isFullScreen) {
        if (isFullScreen) {
            return;
        }
        this.binding.videoWrapperLayout.setOutlineProvider(this.viewOutlineProvider);
        this.binding.videoWrapperLayout.setClipToOutline(true);
    }

    public final void setVideoUrl(String resourceId) {
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        this.videoUrl = resourceId;
    }
}
