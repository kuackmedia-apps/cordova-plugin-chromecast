package acidhax.cordova.chromecast;

import java.util.List;

import com.google.android.gms.cast.framework.CastOptions;
import com.google.android.gms.cast.framework.OptionsProvider;
import com.google.android.gms.cast.framework.SessionProvider;
import com.google.android.gms.cast.framework.media.CastMediaOptions;
import android.util.Log;

import android.content.Context;

public final class CastOptionsProvider implements OptionsProvider {

    /** The app id. */
    private static String appId;

    /**
     * Sets the app ID.
     * @param applicationId appId
     */
    public static void setAppId(String applicationId) {
        Log.i("Cast getCastOptions setAppId", applicationId);
        appId = applicationId;
    }

    @Override
    public CastOptions getCastOptions(Context context) {
        Log.i("Cast getCastOptions activity", "MainActivity");

        // Disable Cast SDK's internal MediaSession and notification.
        // The app manages its own MediaSession via cordova-music-controls-plugin,
        // which provides a ForegroundService-backed notification.
        CastMediaOptions mediaOptions = new CastMediaOptions.Builder()
                .setMediaSessionEnabled(false)
                .setNotificationOptions(null)
                .build();

        return new CastOptions.Builder()
                .setCastMediaOptions(mediaOptions)
                .setRemoteToLocalEnabled(true)
                .setReceiverApplicationId(appId)
                .build();
    }
    @Override
    public List<SessionProvider> getAdditionalSessionProviders(Context context) {
        return null;
    }
}
