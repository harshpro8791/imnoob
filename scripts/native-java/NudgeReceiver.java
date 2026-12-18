package app.habits.levelup;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/** Shows a scheduled quote / habit reminder in the phone's notification panel. */
public class NudgeReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent == null) return;
        String title = intent.getStringExtra("title");
        String body = intent.getStringExtra("body");
        HabitsNativeCore.postNudge(context, intent.getIntExtra("id", 1), title != null ? title : "", body != null ? body : "");
    }
}
