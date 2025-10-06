package com.braze.manualsessionintegration;

import android.app.Application;
import android.util.Log;

import com.braze.Braze;
import com.braze.configuration.BrazeConfig;
import com.braze.support.BrazeLogger;
import com.braze.ui.inappmessage.BrazeInAppMessageManager;

public class ManualSessionApplication extends Application {

  @Override
  public void onCreate() {
    super.onCreate();
    BrazeLogger.setLogLevel(Log.VERBOSE);

    BrazeConfig.Builder brazeConfig = new BrazeConfig.Builder()
        .setDefaultNotificationChannelName("Braze Push")
        .setDefaultNotificationChannelDescription("Braze related push");
    Braze.configure(this, brazeConfig.build());

    BrazeInAppMessageManager.getInstance().ensureSubscribedToInAppMessageEvents(this);
  }
}
