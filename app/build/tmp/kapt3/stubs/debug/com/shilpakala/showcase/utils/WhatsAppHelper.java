package com.shilpakala.showcase.utils;

/**
 * Builds and launches the WhatsApp "Enquire" intent for a sculpture.
 *
 * Flow:
 * 1. Try the WhatsApp deep link `whatsapp://send?phone=..&text=..` so the message
 *    opens directly inside WhatsApp.
 * 2. If WhatsApp is not installed, fall back to the universal `https://wa.me/<phone>`
 *    URL which works in browsers / WhatsApp Web.
 * 3. If even that resolution fails, surface a friendly toast — never crash.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2 = {"Lcom/shilpakala/showcase/utils/WhatsAppHelper;", "", "()V", "DEFAULT_STUDIO_PHONE", "", "enquire", "", "context", "Landroid/content/Context;", "sculpture", "Lcom/shilpakala/showcase/models/Sculpture;", "phone", "app_debug"})
public final class WhatsAppHelper {
    
    /**
     * Configure this with the artisan / studio's WhatsApp number in international
     * format **without** the `+` sign or spaces. Example: `"919876543210"`.
     */
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String DEFAULT_STUDIO_PHONE = "919999999999";
    @org.jetbrains.annotations.NotNull()
    public static final com.shilpakala.showcase.utils.WhatsAppHelper INSTANCE = null;
    
    private WhatsAppHelper() {
        super();
    }
    
    public final void enquire(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.shilpakala.showcase.models.Sculpture sculpture, @org.jetbrains.annotations.NotNull()
    java.lang.String phone) {
    }
}