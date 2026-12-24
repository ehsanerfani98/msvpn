package com.v2ray.ang.feature.dnsScanner;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

/**
 * Placeholder for the closed-source segmented ring view used by the DNS scanner UI.
 * Draws a simple ring with evenly spaced segments so the layout can be compiled.
 */
public class SegmentedRingView extends View {

    private final Paint ringPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint segmentPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private int segmentCount = 8;

    public SegmentedRingView(Context context) {
        super(context);
        init();
    }

    public SegmentedRingView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public SegmentedRingView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        ringPaint.setStyle(Paint.Style.STROKE);
        ringPaint.setStrokeWidth(12f);
        ringPaint.setColor(0x33808080);
        segmentPaint.setStyle(Paint.Style.STROKE);
        segmentPaint.setStrokeWidth(12f);
        segmentPaint.setColor(0xFF009966);
    }

    public void setSegmentCount(int count) {
        segmentCount = Math.max(1, count);
        invalidate();
    }

    public void setProgress(float progress) {
        segmentCount = Math.max(1, Math.round(progress * 64f));
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float cx = getWidth() / 2f;
        float cy = getHeight() / 2f;
        float radius = Math.min(cx, cy) - 12f;
        canvas.drawCircle(cx, cy, radius, ringPaint);
        if (segmentCount <= 0) return;
        float sweep = 360f / segmentCount;
        for (int i = 0; i < segmentCount; i++) {
            float start = (float) Math.toRadians(i * sweep) - 90f;
            canvas.drawArc(cx - radius, cy - radius, cx + radius, cy + radius,
                    (float) Math.toDegrees(start), sweep - 4f, false, segmentPaint);
        }
    }
}
