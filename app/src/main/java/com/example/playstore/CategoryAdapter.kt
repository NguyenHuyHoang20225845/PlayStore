package com.example.playstore

// CategoryAdapter.kt
// AppAdapter.kt

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.LinearLayoutManager
// import com.yourpackage.R // Tự động thêm khi sử dụng R.drawable.xxx
// import com.yourpackage.AppItem // Đảm bảo AppItem được định nghĩa

// ... phần còn lại của code ...
class CategoryAdapter(private val categoryList: List<CategoryItem>) :
    RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    inner class CategoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.tv_category_title)
        val horizontalRv: RecyclerView = itemView.findViewById(R.id.rv_horizontal_apps)

        fun bind(category: CategoryItem) {
            // Xử lý tiêu đề (có thể thêm chữ "Sponsored" nếu category.isSponsored là true)
            title.text = category.title

            // THIẾT LẬP RECYCLERVIEW CON (HORIZONTAL)
            horizontalRv.apply {
                layoutManager = LinearLayoutManager(itemView.context,
                    LinearLayoutManager.HORIZONTAL,
                    false)
                adapter = AppAdapter(category.apps)
                isNestedScrollingEnabled = false // Quan trọng cho hiệu suất
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.list_item_category, parent, false)
        return CategoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        holder.bind(categoryList[position])
    }

    override fun getItemCount(): Int = categoryList.size
}