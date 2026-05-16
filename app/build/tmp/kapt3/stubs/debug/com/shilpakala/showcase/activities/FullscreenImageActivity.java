package com.shilpakala.showcase.activities;

/**
 * Edge-to-edge image viewer with PhotoView's pinch-to-zoom.
 * Intent extras:
 * - [EXTRA_IMAGE_URL] the URL to display
 * - [EXTRA_TITLE]     optional caption shown over the close button
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lcom/shilpakala/showcase/activities/FullscreenImageActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/shilpakala/showcase/databinding/ActivityFullscreenImageBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_debug"})
public final class FullscreenImageActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.shilpakala.showcase.databinding.ActivityFullscreenImageBinding binding;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_IMAGE_URL = "extra_image_url";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_TITLE = "extra_title";
    @org.jetbrains.annotations.NotNull()
    public static final com.shilpakala.showcase.activities.FullscreenImageActivity.Companion Companion = null;
    
    public FullscreenImageActivity() {
        super();
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/shilpakala/showcase/activities/FullscreenImageActivity$Companion;", "", "()V", "EXTRA_IMAGE_URL", "", "EXTRA_TITLE", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}