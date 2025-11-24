package com.example.playstore

// AppAdapter.kt
// AppAdapter.kt

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
// import com.yourpackage.R // Tự động thêm khi sử dụng R.drawable.xxx
// import com.yourpackage.AppItem // Đảm bảo AppItem được định nghĩa

// ... phần còn lại của code ...
class AppAdapter(private val appList: List<AppItem>) :
    RecyclerView.Adapter<AppAdapter.AppViewHolder>() {

    inner class AppViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val icon: ImageView = itemView.findViewById(R.id.iv_app_icon)
        val title: TextView = itemView.findViewById(R.id.tv_app_title)
        val info: TextView = itemView.findViewById(R.id.tv_app_info)

        fun bind(app: AppItem) {
            // Thiết lập icon (cần dùng Glide/Picasso hoặc cách khác nếu là URL, ở đây dùng Drawable ID)
            icon.setImageResource(app.iconResId)
            title.text = app.title
            info.text = "${app.rating} ★ | ${app.size}"
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AppViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.list_item_app, parent, false)
        return AppViewHolder(view)
    }

    override fun onBindViewHolder(holder: AppViewHolder, position: Int) {
        holder.bind(appList[position])
    }

    override fun getItemCount(): Int = appList.size
}