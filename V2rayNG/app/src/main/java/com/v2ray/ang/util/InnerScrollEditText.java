package com.v2ray.ang.util;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;

import androidx.appcompat.widget.AppCompatEditText;

/**
 * Placeholder for the closed-source edit text that keeps scrolling
 * events inside itself while placed in a scrollable container.
 */
public class InnerScrollEditText extends AppCompatEditText {

    public InnerScrollEditText(Context context) {
        super(context);
    }

    public InnerScrollEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public InnerScrollEditText(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.onTouchEvent(event);
    }
}
