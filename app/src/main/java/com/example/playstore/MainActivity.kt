package com.example.playstore

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.LinearLayoutManager
// import com.yourpackage.R // Tự động thêm khi sử dụng R.drawable.xxx
// import com.yourpackage.AppItem // Đảm bảo AppItem được định nghĩa

// MainActivity.kt
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val mainRecyclerView: RecyclerView = findViewById(R.id.rv_main_categories)

        // 1. Chuẩn bị dữ liệu mẫu (Sử dụng placeholder icons, bạn cần thay thế bằng R.drawable.xxx)
        val suggestedApps = listOf(
            // Giả sử R.drawable.ic_app_mech, R.drawable.ic_app_mu, ... là các icon bạn đã thêm
            AppItem(R.drawable.ic_app_mech, "Mech Assemble: Zombie Swarm", "Action", 4.8, "624 MB"),
            AppItem(R.drawable.ic_app_mu, "MU: Hồng Hoả Đao", "Role Playing", 4.8, "339 MB"),
            AppItem(R.drawable.ic_app_war, "War Inc: Rising", "Strategy", 4.9, "231 MB"),
            AppItem(R.drawable.ic_app_extra, "Extra Game Title", "Arcade", 4.5, "150 MB")
        )

        val recommendedApps = listOf(
            AppItem(R.drawable.ic_app_suno, "Suno - AI Music &", "Music", 4.7, "45 MB"),
            AppItem(R.drawable.ic_app_claude, "Claude by", "Tools", 4.2, "12 MB"),
            AppItem(R.drawable.ic_app_drama, "DramaBox -", "Entertainment", 4.9, "80 MB"),
            AppItem(R.drawable.ic_app_another, "Another App Title", "Productivity", 4.0, "30 MB")
        )

        // 2. Tạo danh sách các danh mục chính
        val mainCategoryList = listOf(
            CategoryItem("Sponsored • Suggested for you", true, suggestedApps),
            CategoryItem("Recommended for you", false, recommendedApps)
        )

        // 3. Thiết lập RecyclerView chính
        mainRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity, LinearLayoutManager.VERTICAL, false)
            adapter = CategoryAdapter(mainCategoryList)
        }
    }
}