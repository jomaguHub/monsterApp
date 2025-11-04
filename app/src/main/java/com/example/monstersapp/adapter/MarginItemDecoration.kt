package com.example.monstersapp.adapter

import android.graphics.Rect
import android.view.View
import androidx.recyclerview.widget.RecyclerView

class MarginItemDecoration(private val spaceSize: Int) : RecyclerView.ItemDecoration() {
    override fun getItemOffsets(
        outRect: Rect, view: View,
        parent: RecyclerView,
        state: RecyclerView.State
    ) {
        with(outRect) {
            left = if (parent.getChildAdapterPosition(view) == 0) {
                0
            } else {
                spaceSize
            }

            right = if (parent.getChildAdapterPosition(view) == parent.adapter?.itemCount?.minus(1)) {
                0
            } else {
                spaceSize
            }
        }
    }
}