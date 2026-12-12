package com.fish.autoclicker;
import android.accessibilityservice.*;
import android.graphics.Path;
import android.os.*;
import android.view.accessibility.AccessibilityEvent;
import java.util.Random;
public class AutoClickService extends AccessibilityService {
    Handler h = new Handler(Looper.getMainLooper()); Random r = new Random();
    @Override public void onServiceConnected() {
        h.postDelayed(new Runnable() { public void run() { loop(); } }, 1000);
    }
    void loop() {
        Path p = new Path(); p.moveTo(540 + r.nextInt(60) - 30, 1600 + r.nextInt(60) - 30);
        GestureDescription.Builder b = new GestureDescription.Builder();
        b.addStroke(new GestureDescription.StrokeDescription(p, 0, 2500));
        dispatchGesture(b.build(), null, null);
        h.postDelayed(new Runnable() { public void run() { loop(); } }, 3000);
    }
    @Override public void onAccessibilityEvent(AccessibilityE
cat > app/src/main/res/xml/accessibility_service_config.xml << 'EOF'
<?xml version="1.0" encoding="utf-8"?>
<accessibility-service xmlns:android="http://schemas.android.com/apk/res/android"
    android:accessibilityEventTypes="typeAllMask"
    android:accessibilityFeedbackType="feedbackGeneric"
    android:accessibilityFlags="flagDefault"
    android:canPerformGestures="true"
    android:description="自动刷怪助手" />
