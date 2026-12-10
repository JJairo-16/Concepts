package com.example.concepts;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/** Turns a touch gesture on a single view into a local drag or a click. */
final class DragStartTouchListener implements View.OnTouchListener {
    private final int touchSlop;
    private final Object localState;
    private float downX;
    private float downY;
    private boolean dragging;

    /**
     * Creates a gesture listener with the view's system touch threshold.
     *
     * @param view source view to which this instance will be attached
     * @param localState payload delivered to the activity's drop listener
     */
    DragStartTouchListener(View view, Object localState) {
        touchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        this.localState = localState;
    }

    /** Consumes the gesture and dispatches a click on release if no drag started. */
    @Override
    public boolean onTouch(View view, MotionEvent event) {
        switch (event.getActionMasked()) {
            case MotionEvent.ACTION_DOWN:
                downX = event.getX();
                downY = event.getY();
                dragging = false;
                break;
            case MotionEvent.ACTION_MOVE:
                // Retry a rejected drag start, but only allow one successful start per gesture.
                if (!dragging && Math.hypot(event.getX() - downX, event.getY() - downY)
                        > touchSlop) {
                    dragging = view.startDragAndDrop(
                            null, new View.DragShadowBuilder(view), localState, 0);
                }
                break;
            case MotionEvent.ACTION_UP:
                if (!dragging) {
                    view.performClick();
                }
                break;
            default:
                break;
        }
        return true;
    }
}
