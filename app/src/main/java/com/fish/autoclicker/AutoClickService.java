package com.fish.autoclicker;
import android.accessibilityservice.*;
import android.graphics.Path;
import android.os.*;
import android.view.accessibility.AccessibilityEvent;
import java.util.Random;
public class AutoClickService extends AccessibilityService {
    Handler h = new Handler(Looper.getMainLooper()); Random r = new Random();
    @Override public void onServiceConnected() { loop(); }
    void loop() {
        Path p = new Path(); p.moveTo(540 + r.nextInt(60) - 30, 1600 + r.nextInt(60) - 30);
        GestureDescription.Builder b = new GestureDescription.Builder();
        b.addStroke(new GestureDescription.StrokeDescription(p, 0, 2500));
        dispatchGesture(b.build(), null, null);
        h.postDelayed(new Runnable() { public void run() { loop(); } }, 3000);
    }
    @Override public void onAccessibilityEvent(AccessibilityEvent e) {}
    @Override public void onInterrupt() {}
}
